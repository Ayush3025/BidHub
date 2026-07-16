package com.bidhub.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bidhub.dto.PlaceBidRequest;
import com.bidhub.entity.Bid;
import com.bidhub.service.BidService;

@RestController
@RequestMapping("/api/bid")
public class BidController {

    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }

    @PostMapping("/place")
    public String placeBid(
            @RequestBody PlaceBidRequest request) {
    	
        return bidService.placeBid(request);
    }

    @GetMapping("/history/{auctionId}")
    public List<Bid> getBidHistory(
            @PathVariable Long auctionId) {

        return bidService.getBidHistory(auctionId);
    }    
}