package com.bidhub.service;

import java.util.List;

import com.bidhub.dto.PlaceBidRequest;
import com.bidhub.entity.Bid;

public interface BidService {

    String placeBid(PlaceBidRequest request);

    List<Bid> getBidHistory(Long auctionId);
    Bid getHighestBid(Long auctionId);
}