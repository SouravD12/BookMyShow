package org.example.bookmyshow.Controller;

import org.example.bookmyshow.DTO.BookMovieRequestDto;
import org.example.bookmyshow.DTO.BookMovieResponseDto;
import org.example.bookmyshow.DTO.ResponseStatus;
import org.example.bookmyshow.Models.Booking;
import org.example.bookmyshow.Services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class BookingController {

    private BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    public BookMovieResponseDto bookMovie(BookMovieRequestDto request) {
        BookMovieResponseDto response = new BookMovieResponseDto();
        Booking booking;

        try{
            booking = bookingService.bookMovie(
                    request.getUserId(),
                    request.getShowSeatIds(),
                    request.getShowId()
            );

            response.setResponseStatus(ResponseStatus.Success);
            response.setBookingId(booking.getId());
            response.setAmount(booking.getAmount());
        }catch (Exception e){
            response.setResponseStatus(ResponseStatus.Failure);
        }

        return response;
    }
}
