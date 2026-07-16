package com.bidhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bidhub.entity.Auction;

public interface AuctionRepository
        extends JpaRepository<Auction, Long> {

}