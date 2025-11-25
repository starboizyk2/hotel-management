package com.example.demo.service;

import com.example.demo.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ServiceService {
    @Autowired
    private ServiceRepository serviceRepository;

    public List<com.example.demo.entity.Service> getAllServices() {
        return serviceRepository.findAll();
    }

    public Optional<com.example.demo.entity.Service> getServiceById(String id) {
        return serviceRepository.findById(id);
    }

    public com.example.demo.entity.Service saveService(com.example.demo.entity.Service service) {
        // Kiểm tra trùng tên dịch vụ khi tạo mới hoặc cập nhật
        if (service.getId() == null || service.getId().isEmpty()) {
            // Tạo mới - kiểm tra tên dịch vụ đã tồn tại chưa
            List<com.example.demo.entity.Service> existingServices = serviceRepository.findAll().stream()
                .filter(s -> s.getName().equalsIgnoreCase(service.getName()))
                .collect(Collectors.toList());
            
            if (!existingServices.isEmpty()) {
                throw new IllegalArgumentException("Dịch vụ " + service.getName() + " đã tồn tại!");
            }
        } else {
            // Cập nhật - kiểm tra tên dịch vụ trùng với dịch vụ khác
            List<com.example.demo.entity.Service> existingServices = serviceRepository.findAll().stream()
                .filter(s -> s.getName().equalsIgnoreCase(service.getName()) 
                         && !s.getId().equals(service.getId()))
                .collect(Collectors.toList());
            
            if (!existingServices.isEmpty()) {
                throw new IllegalArgumentException("Tên dịch vụ " + service.getName() + " đã được sử dụng cho dịch vụ khác!");
            }
        }
        
        // Kiểm tra giá hợp lệ
        if (service.getPrice() == null || service.getPrice().doubleValue() < 0) {
            throw new IllegalArgumentException("Giá dịch vụ phải lớn hơn hoặc bằng 0!");
        }
        
        return serviceRepository.save(service);
    }

    public void deleteService(String id) {
        serviceRepository.deleteById(id);
    }
    
    public List<com.example.demo.entity.Service> searchServices(String keyword) {
        return serviceRepository.findAll().stream()
            .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                        (s.getDescription() != null && s.getDescription().toLowerCase().contains(keyword.toLowerCase())))
            .collect(Collectors.toList());
    }
}
