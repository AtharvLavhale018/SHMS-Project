package com.example.SHMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SHMS.DTO.BillingItem;

public interface BillingItemRepository extends JpaRepository<BillingItem,Long> {

}
