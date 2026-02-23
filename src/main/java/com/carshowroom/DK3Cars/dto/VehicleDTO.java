package com.carshowroom.DK3Cars.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDTO {

    private Long id;
    private String name;
    private String brand;
    private String price;
    private String image;
    private Double mileage;
    private Double power;
    private Double torque;
    private Double rating;
    private List<String> features;
}
