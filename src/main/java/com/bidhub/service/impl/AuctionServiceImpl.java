package com.bidhub.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bidhub.dto.AuctionRequest;
import com.bidhub.dto.AuctionUpdateRequest;
import com.bidhub.entity.Auction;
import com.bidhub.entity.Bid;
import com.bidhub.entity.User;
import com.bidhub.repository.AuctionRepository;
import com.bidhub.repository.BidRepository;
import com.bidhub.repository.UserRepository;
import com.bidhub.service.AuctionService;

@Service
public class AuctionServiceImpl implements AuctionService {

    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;
    private final BidRepository bidRepository;

    public AuctionServiceImpl(
            AuctionRepository auctionRepository,
            UserRepository userRepository,
    		BidRepository bidRepository){

        this.auctionRepository = auctionRepository;
        this.userRepository = userRepository;
        this.bidRepository = bidRepository;
    }
    

    @Override
    public String createAuction(AuctionRequest request) {

        User seller =
                userRepository.findById(request.getSellerId())
                        .orElse(null);

        if(seller == null) {
            return "Seller Not Found";
        }

        Auction auction = new Auction();

        auction.setTitle(request.getTitle());
        auction.setDescription(request.getDescription());
        auction.setImageUrl(request.getImageUrl());
        auction.setBasePrice(request.getBasePrice());
        auction.setCurrentPrice(request.getBasePrice());
        auction.setStartTime(request.getStartTime());
        auction.setEndTime(request.getEndTime());
        auction.setStatus("ACTIVE");
        auction.setSeller(seller);

        auctionRepository.save(auction);

        return "Auction Created Successfully";
    }
    
    @Override
    public List<Auction> getAllAuctions() {
        return auctionRepository.findAll();
    }
    
    @Override
    public Auction getAuctionById(Long id) {

        return auctionRepository.findById(id)
                .orElse(null);
    }
    
    @Override
    public String updateAuction(
            Long auctionId,
            AuctionUpdateRequest request) {

        Auction auction =
                auctionRepository.findById(auctionId)
                        .orElse(null);

        if(auction == null) {
            return "Auction Not Found";
        }

        auction.setTitle(request.getTitle());
        auction.setDescription(request.getDescription());
        auction.setBasePrice(request.getBasePrice());

        auctionRepository.save(auction);

        return "Auction Updated Successfully";
    }
    
    @Override
    public String deleteAuction(Long auctionId) {

        Auction auction =
                auctionRepository.findById(auctionId)
                        .orElse(null);

        if(auction == null) {
            return "Auction Not Found";
        }

        auctionRepository.delete(auction);

        return "Auction Deleted Successfully";
    }
    
    @Override
    public String endAuction(Long auctionId) {

        Auction auction =
                auctionRepository.findById(auctionId)
                        .orElse(null);

        if(auction == null) {
            return "Auction Not Found";
        }

        Optional<Bid> highestBid =
                bidRepository
                .findTopByAuctionIdOrderByAmountDesc(
                        auctionId);

        if(highestBid.isPresent()) {

            auction.setWinner(
                    highestBid.get().getBidder());
        }

        auction.setStatus("CLOSED");

        auctionRepository.save(auction);

        return "Auction Closed Successfully";
    }
    @Override
    public User getWinner(Long auctionId) {

        Auction auction =
                auctionRepository.findById(auctionId)
                        .orElse(null);

        if(auction == null) {
            return null;
        }

        return auction.getWinner();
    }
}