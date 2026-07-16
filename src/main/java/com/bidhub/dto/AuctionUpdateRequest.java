package com.bidhub.dto;

import lombok.Data;

@Data
public class AuctionUpdateRequest {

    private String title;
    private String description;
    private Double basePrice;
}