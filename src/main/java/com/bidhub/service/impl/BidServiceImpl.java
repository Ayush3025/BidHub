package com.bidhub.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bidhub.dto.PlaceBidRequest;
import com.bidhub.entity.Auction;
import com.bidhub.entity.Bid;
import com.bidhub.entity.User;
import com.bidhub.repository.AuctionRepository;
import com.bidhub.repository.BidRepository;
import com.bidhub.repository.UserRepository;
import com.bidhub.service.BidService;

@Service
public class BidServiceImpl implements BidService {

    private final BidRepository bidRepository;
    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;

    public BidServiceImpl(
            BidRepository bidRepository,
            AuctionRepository auctionRepository,
            UserRepository userRepository) {

        this.bidRepository = bidRepository;
        this.auctionRepository = auctionRepository;
        this.userRepository = userRepository;
    }

    @Override
    public String placeBid(PlaceBidRequest request) {

        Auction auction = auctionRepository
                .findById(request.getAuctionId())
                .orElse(null);

        if (auction == null) {
            return "Auction Not Found";
        }

        User bidder = userRepository
                .findById(request.getBidderId())
                .orElse(null);

        if (bidder == null) {
            return "Bidder Not Found";
        }

        if (request.getAmount() <= auction.getCurrentPrice()) {
            return "Bid Amount Must Be Greater Than Current Price";
        }
        
        if("CLOSED".equals(auction.getStatus())) {
            return "Auction Already Closed";
        }

        Bid bid = new Bid();

        bid.setAmount(request.getAmount());
        bid.setBidTime(LocalDateTime.now());
        bid.setAuction(auction);
        bid.setBidder(bidder);

        bidRepository.save(bid);

        auction.setCurrentPrice(request.getAmount());

        auctionRepository.save(auction);

        return "Bid Placed Successfully";
    }

    @Override
    public List<Bid> getBidHistory(Long auctionId) {

        return bidRepository.findByAuctionId(auctionId);
    }
    
    @Override
    public Bid getHighestBid(Long auctionId) {

        return bidRepository
                .findTopByAuctionIdOrderByAmountDesc(auctionId)
                .orElse(null);
    }
}