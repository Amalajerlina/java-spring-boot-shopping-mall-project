package com.shopping.mallzymanagement.service;

 import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shopping.mallzymanagement.entity.MallAdmin;
import com.shopping.mallzymanagement.repository.MallAdminRepository;

@Service
@Transactional
public class MallAdminServiceImpl implements MallAdminService {

    @Autowired
    private MallAdminRepository repository;

    @Override
    public MallAdmin saveAdmin(MallAdmin admin) {
        return repository.save(admin);
    }

    @Override
    public List<MallAdmin> getAllAdmins() {
        return repository.findAll();
    }

    @Override
    public MallAdmin getAdminById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public MallAdmin updateAdmin(Long id, MallAdmin admin) {
        MallAdmin existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setAdminName(admin.getAdminName());
            existing.setEmail(admin.getEmail());
            existing.setPhone(admin.getPhone());
            existing.setPassword(admin.getPassword());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteAdmin(Long id) {
        repository.deleteById(id);
    }
}



