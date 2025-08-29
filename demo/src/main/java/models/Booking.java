package models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;


@Getter
@Setter
public class Booking extends  BaseModel{
    private int amount;
    private List<Payment> payments;
    private User bookedBy;
    private Show show;
    private List<ShowSeat> showSeats;
    private Date bookingDate;
    private BookingStatus bookingStatus;
}
