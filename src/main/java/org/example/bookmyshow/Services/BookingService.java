package org.example.bookmyshow.Services;

import lombok.Data;
import lombok.Setter;
import org.example.bookmyshow.Exceptions.SeatBookedException;
import org.example.bookmyshow.Exceptions.ShowNotFoundException;
import org.example.bookmyshow.Exceptions.UserNotFoundException;
import org.example.bookmyshow.Models.*;
import org.example.bookmyshow.Respositories.BookingRepository;
import org.example.bookmyshow.Respositories.ShowRepository;
import org.example.bookmyshow.Respositories.ShowSeatRepository;
import org.example.bookmyshow.Respositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private BookingRepository bookingRepository;
    private ShowRepository showRepository;
    private ShowSeatRepository showSeatRepository;
    private UserRepository userRepository;
    private PriceCalculatorService priceCalculatorService;


    @Autowired
    public BookingService(BookingRepository bookingRepository,
                          ShowRepository showRepository,
                          ShowSeatRepository showSeatRepository,
                          UserRepository userRepository,
                          PriceCalculatorService priceCalculatorService) {
        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.userRepository = userRepository;
        this.priceCalculatorService = priceCalculatorService;

    }

    @Transactional (isolation = Isolation.SERIALIZABLE)
    public Booking bookMovie(Long userId, List<Long> seatIds,Long showId) throws UserNotFoundException,
            ShowNotFoundException, SeatBookedException {
        //Get user id

        Optional<User> userOptional = userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new UserNotFoundException("User not found");
        }
        User bookedByUser = userOptional.get();

        //Get show id

        Optional<Show> showOptional = showRepository.findById(showId);
        if(showOptional.isEmpty()){
            throw new ShowNotFoundException("Show not found");
        }
        Show bookedShow = showOptional.get();

        //----Take the lock here------
        //Get show seat with that show id

        List<ShowSeat>showSeatList = showSeatRepository.findAllById(seatIds);

        //Check if all seats are available

        for(ShowSeat showSeat : showSeatList){
            if(!(showSeat.getShowSeatStatus().equals(ShowSeatStatus.Available)
                ||(showSeat.getShowSeatStatus().equals(ShowSeatStatus.Booked)
                && Duration.between(showSeat.getLockedAt().toInstant(),new Date().toInstant()).toMinutes() > 15))){

                //If no, throw error
                throw new SeatBookedException("Seat Booked");
            }
        }

        //If yes, Mark the status of show seat as locked
        List<ShowSeat> savedShowSeat = new ArrayList<>();
        for(ShowSeat showSeat : showSeatList){
            showSeat.setShowSeatStatus(ShowSeatStatus.Blocked);

            //Save updated show seats to DB
            savedShowSeat.add(showSeatRepository.save(showSeat));
        }

        //---End the lock here--------
        // Creeate corresponding booking object

        Booking booking = new Booking();
        booking.setBookingStatus(BookingStatus.IN_PROGRESS);
        booking.setShowSeats(savedShowSeat);
        booking.setUser(bookedByUser);
        booking.setBookingTime(new Date());
        booking.setShow(bookedShow);
        booking.setAmount(priceCalculatorService.calculatePrice(savedShowSeat,bookedShow));

        //Return the created booking object
        return bookingRepository.save(booking);
    }
}
