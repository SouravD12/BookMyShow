package org.example.bookmyshow.Models;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Screen extends Base{
     private String name;

     @OneToMany
     private List<Seat>seats;

     @Enumerated(EnumType.ORDINAL)
     @ElementCollection
     private List<Features> features;


}
