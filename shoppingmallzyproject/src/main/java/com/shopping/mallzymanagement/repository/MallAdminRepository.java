package com.shopping.mallzymanagement.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopping.mallzymanagement.entity.MallAdmin;

@Repository
public interface MallAdminRepository extends JpaRepository<MallAdmin, Long> {
}

