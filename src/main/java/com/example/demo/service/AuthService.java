package com.example.demo.service;

import com.example.demo.entity.Guest;
import com.example.demo.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
	@Autowired
	private GuestRepository guestRepository;

	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	public Guest register(String email, String password, String fullName, String phone) {
		// Kiểm tra email đã tồn tại chưa
		if (guestRepository.findByEmail(email).isPresent()) {
			throw new IllegalArgumentException("Email đã được sử dụng!");
		}

		// Tạo guest (đồng thời là tài khoản đăng nhập)
		Guest guest = new Guest();
		guest.setEmail(email);
		guest.setPassword(passwordEncoder.encode(password));
		guest.setFullName(fullName);
		guest.setPhone(phone);
		guest.setAddress(null);
		// role và isActive mặc định ở DB nếu cần bổ sung vào entity có thể set tại đây

		return guestRepository.save(guest);
	}

	public Optional<Guest> login(String email, String password) {
		Optional<Guest> guestOpt = guestRepository.findByEmail(email);
		
		if (guestOpt.isPresent()) {
			Guest guest = guestOpt.get();
			// Kiểm tra password
			if (guest.getPassword() != null && passwordEncoder.matches(password, guest.getPassword())) {
				// Kiểm tra account có active không (nếu có cột isActive trong entity)
				return Optional.of(guest);
			} else {
				throw new IllegalArgumentException("Email hoặc mật khẩu không đúng!");
			}
		} else {
			throw new IllegalArgumentException("Email hoặc mật khẩu không đúng!");
		}
	}

	public Optional<Guest> getGuestByEmail(String email) {
		return guestRepository.findByEmail(email);
	}
}

