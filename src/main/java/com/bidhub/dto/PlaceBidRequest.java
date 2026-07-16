package com.bidhub.dto;

import lombok.Data;

@Data
public class PlaceBidRequest {

    private Long auctionId;
    private Long bidderId;
    private Double amount;
}