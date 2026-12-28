package com.demo.showbooker.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TheatreRequest {
    private String name;
    private String address;
    private Long cityId;
}
