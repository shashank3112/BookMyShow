package models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Show extends BaseModel{
    private Movie movie;
    private Date startTime;
    private Theatre theatre;
    private Screen screen;
    private List<ShowSeat> showSeats;
    private int duration;
    private List<ShowSeatType> showSeatTypes;
}
