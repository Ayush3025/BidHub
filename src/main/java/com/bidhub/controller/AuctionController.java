package com.bidhub.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bidhub.dto.AuctionRequest;
import com.bidhub.dto.AuctionUpdateRequest;
import com.bidhub.entity.Auction;
import com.bidhub.entity.User;
import com.bidhub.service.AuctionService;

@RestController
@RequestMapping("/api/auction")
public class AuctionController {

    private final AuctionService auctionService;

    public AuctionController(
            AuctionService auctionService) {

        this.auctionService = auctionService;
    }

    @PostMapping("/create")
    public String createAuction(
            @RequestBody AuctionRequest request) {

        return auctionService.createAuction(request);
    }
    
    @GetMapping("/all")
    public List<Auction> getAllAuctions() {
        return auctionService.getAllAuctions();
    }
    
    @GetMapping("/{id}")
    public Auction getAuctionById(
            @PathVariable Long id) {

        return auctionService.getAuctionById(id);
    }
    
    @PutMapping("/update/{id}")
    public String updateAuction(
            @PathVariable Long id,
            @RequestBody AuctionUpdateRequest request) {

        return auctionService.updateAuction(id, request);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteAuction(
            @PathVariable Long id) {

        return auctionService.deleteAuction(id);
    }
    
    @PutMapping("/end/{id}")
    public String endAuction(
            @PathVariable Long id) {

        return auctionService.endAuction(id);
    }
    
    @GetMapping("/winner/{id}")
    public User getWinner(
            @PathVariable Long id) {

        return auctionService.getWinner(id);
    }
}