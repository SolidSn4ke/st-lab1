package itmo.st.lab1.task3.things.items.furniture;

import itmo.st.lab1.task3.actions.Sitable;
import itmo.st.lab1.task3.living.Character;
import itmo.st.lab1.task3.state.CharacterState;
import itmo.st.lab1.task3.state.MoodState;
import itmo.st.lab1.task3.state.ThingState;
import itmo.st.lab1.task3.things.items.Item;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ArmChair extends Item implements Sitable {

    Character occupiedBy;

    public ArmChair(String name, Integer sturdiness) {
        super.setName(name);
        super.setSturdiness(sturdiness);
        super.setState(ThingState.INTACT);
    }

    @Override
    public void sitDown(Character character) {
        if (occupiedBy == null) {
            occupiedBy = character;
            character.setState(CharacterState.SITTING);

            if (super.getSturdiness() < character.getStrength()) {
                super.setState(ThingState.BROKEN);
                character.setMood(MoodState.ANGRY);
                character.setState(CharacterState.STANDING);
                occupiedBy = null;
            } else {
                character.setMood(MoodState.OK);
            }
        } else {
            character.setMood(MoodState.ANGRY);
        }
    }

    @Override
    public void getUp(Character character) {
        if (occupiedBy.equals(character)) {
            character.setState(CharacterState.STANDING);
            occupiedBy = null;
        }
    }

}
