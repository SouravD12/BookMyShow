package org.example.bookmyshow.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Booking extends Base {

    @Enumerated(EnumType.ORDINAL)
    private BookingStatus bookingStatus;
    @ManyToMany
    private List<ShowSeat> showSeats;
    @ManyToOne
    private User user;
    private Date bookingTime;
    //Show is added because it will makes the Joins easier

    @ManyToOne
    private Show show;
    private int amount;

    @OneToMany
    private List<Payment> payments;

}
