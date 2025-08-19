package uz.tuit;

import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

@Setter
@Getter
@ToString
public class Basket {

    private Map<Integer, BasketItem> items = new HashMap<>();

    public void addItem(BasketItem item) {


        if (item.getId() == null) {
            throw  new IllegalArgumentException("item id is null");
        }

        if (item.getQuantity()==0){
            throw  new IllegalArgumentException("item quantity is 0");
        }

        items.put(item.getId(), item);
    }

    public void removeItem(Integer id) {
        if (!items.containsKey(id)) {
            throw  new IllegalArgumentException("item id not found");
        }
        items.remove(id);

    }


    public Map<Integer, BasketItem> getItems() {
        return items;
    }
}
