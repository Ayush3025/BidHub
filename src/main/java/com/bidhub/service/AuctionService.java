package com.bidhub.service;

import java.util.List;

import com.bidhub.dto.AuctionRequest;
import com.bidhub.dto.AuctionUpdateRequest;
import com.bidhub.entity.Auction;
import com.bidhub.entity.User;

public interface AuctionService {

    String createAuction(AuctionRequest request);
    List<Auction> getAllAuctions();
    Auction getAuctionById(Long id);
    String updateAuction(
            Long auctionId,
            AuctionUpdateRequest request);
    String deleteAuction(Long auctionId);
    String endAuction(Long auctionId);
    User getWinner(Long auctionId);
}