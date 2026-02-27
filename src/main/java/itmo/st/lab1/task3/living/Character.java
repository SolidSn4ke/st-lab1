package itmo.st.lab1.task3.living;

import itmo.st.lab1.task3.actions.CanDestroy;
import itmo.st.lab1.task3.actions.Skreamable;
import itmo.st.lab1.task3.exception.CanNotSkreamOnSelfException;
import itmo.st.lab1.task3.state.CharacterState;
import itmo.st.lab1.task3.state.MoodState;
import itmo.st.lab1.task3.state.PlanetState;
import itmo.st.lab1.task3.things.Planet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Character extends Alive implements CanDestroy<Planet>, Skreamable<Character> {
    String name;
    CharacterState state;
    MoodState mood;
    Integer strength;

    @Override
    public void destroy(Planet thing) {
        thing.setState(PlanetState.DESTROYED);
        if (thing.isPopulated())
            this.mood = MoodState.ANGRY;
        else
            this.mood = MoodState.OK;
    }

    @Override
    public void skream(Character target) throws CanNotSkreamOnSelfException {
        if (this.equals(target)) {
            throw new CanNotSkreamOnSelfException(String.format("%s tried to scream on themself", this.name));
        }

        this.mood = MoodState.OK;
        target.mood = MoodState.ANGRY;
    }

}
