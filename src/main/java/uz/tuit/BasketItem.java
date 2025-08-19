package uz.tuit;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BasketItem {

    private Integer id;

    private String name;

    private double price;

    private int quantity;

}
