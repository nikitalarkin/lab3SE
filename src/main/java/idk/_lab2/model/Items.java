package idk._lab2.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Items {
    private Long id;
    private String name;
    private String description;
    private double price;
}
