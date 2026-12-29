package com.demo.showbooker.dto;

import com.demo.showbooker.enums.SeatType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatRequest {

    private String seatNumber;
    private String row;
    private Integer col;
    private SeatType seatType;
    private Long screenId;
}
