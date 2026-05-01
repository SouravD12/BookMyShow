package org.example.bookmyshow.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends Base{
    private String number;
    @ManyToOne
    private SeatType seatType;
    private int rowVal;
    private int colVal;
}
