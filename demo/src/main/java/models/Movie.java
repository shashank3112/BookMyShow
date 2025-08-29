package models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Movie extends  BaseModel{
    private String title;
    private String director;
    private String Genre;
    private String year;
    private List<String> actors;
    private double duration;
    private Date release_date;
    List<Language> languages;
    private double rating;
}
