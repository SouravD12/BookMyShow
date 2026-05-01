package org.example.bookmyshow.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ShowSeatType extends Base {

    @ManyToOne
    private Show show;

    @ManyToOne
    private SeatType seatType;
    private int price;
}
