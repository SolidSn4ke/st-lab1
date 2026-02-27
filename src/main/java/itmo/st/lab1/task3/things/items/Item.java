package itmo.st.lab1.task3.things.items;

import itmo.st.lab1.task3.state.ThingState;
import itmo.st.lab1.task3.things.Thing;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Item extends Thing {
    private String name;
    private Integer sturdiness;
    private ThingState state;

}
