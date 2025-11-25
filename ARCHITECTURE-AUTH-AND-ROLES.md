# Authentication and Roles – Current vs Target Design

## TL;DR
- Keep `users` as the single source of truth for identities (login accounts).
- Remove `guests` table (it is redundant if you don’t capture extra profile beyond `users`).
- Keep optional `staff` table only if you need extra staff-only attributes (e.g., position, payroll info). Otherwise, staff can just be `users.role = 'STAFF'`.
- Update foreign keys: replace `reservations.guest_id -> users.id`.

---

## Current State (after latest changes)
- `users`: holds login accounts (email, password, fullName, phone, role, is_active).
- `guests`: holds public customers (duplicated identity fields; now linked via `user_id`).
- `staff`: holds staff profiles (linked via `user_id`).
- App login/register writes to `users` (BCrypt password), sessions store a trimmed `User`.

### Problems
- `guests` duplicates identity info already in `users` → redundancy and more joins.
- Many tables reference `guests.id` (not `users.id`) → unnecessary coupling to a redundant table.

---

## Target Design (simplified)
- Single identity table: `users`.
- Remove `guests` entirely.
- Keep `staff` only if you need staff-only attributes; else model staff via `users.role`.
- All references to a guest in business tables should reference `users(id)`.

### Resulting references
- `reservations.user_id` → FK to `users(id)` (replaces `guest_id`).
- Any other place expecting a guest/customer should use `users(id)` where `users.role IN ('GUEST','USER')`.

---

## Database Migration Plan

1) Add new columns where needed (if data exists):
```sql
-- Reservations: add user_id and backfill from guest_id via guests.user_id (if applicable)
ALTER TABLE reservations ADD COLUMN IF NOT EXISTS user_id VARCHAR(36);

-- Backfill (only if you still have guests with user_id mapped)
UPDATE reservations r
SET user_id = g.user_id
FROM guests g
WHERE r.guest_id = g.id AND r.user_id IS NULL;

-- Enforce NOT NULL if business requires it (after backfill validation)
-- ALTER TABLE reservations ALTER COLUMN user_id SET NOT NULL;

-- Point FK to users
ALTER TABLE reservations DROP CONSTRAINT IF EXISTS reservations_guest_id_fkey;
ALTER TABLE reservations ADD CONSTRAINT reservations_user_id_fkey
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE;
```

2) Drop old columns/tables after validation:
```sql
-- Remove obsolete column
ALTER TABLE reservations DROP COLUMN IF EXISTS guest_id;

-- Drop guests table if no longer used
DROP TABLE IF EXISTS guests;
```

3) Optional – Staff simplification (if you decide to drop `staff` table later):
- If `staff` only stores `full_name`, `email`, `position` that you can store in `users` or a JSON column, you can:
  - Move `position` to `users` (nullable) or a small `user_profiles` table.
  - Set `users.role = 'STAFF'`.
  - Drop `staff` table.
- If `staff` needs additional HR data, keep `staff (user_id FK)`.

---

## Application Changes Checklist

1) Entities/Repositories
- Remove `Guest` entity and any Repository/Service/Controller dependent on it.
- Update `Reservation` entity: replace `guest` relation by `user` relation.
  - Before: `@ManyToOne @JoinColumn(name = "guest_id", ...) Guest guest;`
  - After:  `@ManyToOne @JoinColumn(name = "user_id",  ...) User  user;`
- Replace all usages of `guestId` parameters with `userId`.

2) Services
- Remove `GuestService` (migrate any logic to `UserService` if needed).
- Where filtering by guest/customer is needed, filter by `users.id` and/or `users.role`.

3) Controllers/View
- Remove guest-specific routes and views.
- In search/list UIs or filters, refer to `User` for customers.

4) Seed/Data
- Update any seed or CSV import to write customers into `users` directly.

5) Security/Session
- No change needed; session already stores `User`.

---

## FAQ

- Q: "Why keep `staff` if we have `users`?"
  - A: Keep `staff` only if you need staff-only fields that don’t belong in `users`. Otherwise, use `users.role = 'STAFF'` and drop `staff`.

- Q: "If a visitor only browses, do they need to be in DB?"
  - A: No. Only create a `users` row when they register/login or perform an action that requires an account (e.g., booking).

---

## Rollback Plan
- Keep a DB backup before migration.
- If issues occur, restore backup and revert app code to using `guests`.

---

## Next Steps (Implementation Order)
1) Apply SQL migration (add `user_id`, backfill, FK switch).
2) Update Reservation entity and code refs.
3) Remove `Guest` code (entity/repo/service/controller, templates).
4) Remove `guests` table.
5) Decide on `staff`: keep or merge into `users`.
