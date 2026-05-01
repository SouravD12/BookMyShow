package org.example.bookmyshow.Services;

import org.example.bookmyshow.Models.Show;
import org.example.bookmyshow.Models.ShowSeat;
import org.example.bookmyshow.Models.ShowSeatType;
import org.example.bookmyshow.Respositories.ShowSeatTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceCalculatorService {

    private ShowSeatTypeRepository showSeatTypeRepository;

    @Autowired
    public PriceCalculatorService(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }
    public int calculatePrice(List<ShowSeat> seats, Show bookingFor){

        //Get show seat type of the show
        int amount = 0;
        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShow(bookingFor);
        for(ShowSeat showSeat: seats){
            for(ShowSeatType showSeatType: showSeatTypes){
                if(showSeat.getSeat().getSeatType().equals(showSeatType.getSeatType())){
                    amount+= showSeatType.getPrice();
                    break;
                }
            }
        }
        //Get seat type for all seats
        //add amount of all
        return amount;
    }
}
