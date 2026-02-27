package itmo.st.lab1.task3.things;

import itmo.st.lab1.task3.state.PlanetState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Planet extends Thing {
    private String name;
    private boolean isPopulated;
    private PlanetState state;

}
