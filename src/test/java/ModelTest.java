import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import itmo.st.lab1.task3.state.CharacterState;
import itmo.st.lab1.task3.state.MoodState;
import itmo.st.lab1.task3.state.PlanetState;
import itmo.st.lab1.task3.state.ThingState;
import itmo.st.lab1.task3.things.Planet;
import itmo.st.lab1.task3.things.items.furniture.ArmChair;
import itmo.st.lab1.task3.exception.CanNotSkreamOnSelfException;
import itmo.st.lab1.task3.living.Character;;

public class ModelTest {

    @Test
    public void givenArmChair_whenStrongCharacterSits_thenCheckStates() {
        Character character = new Character("John", CharacterState.STANDING, MoodState.OK, 10);
        ArmChair armChair = new ArmChair("armchair", 5);

        armChair.sitDown(character);

        assertEquals(MoodState.ANGRY, character.getMood());
        assertEquals(ThingState.BROKEN, armChair.getState());
        assertEquals(CharacterState.STANDING, character.getState());
        assertEquals(null, armChair.getOccupiedBy());
    }

    @Test
    public void givenArmChair_whenWeakCharacterSits_thenCheckStates() {
        Character character = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        ArmChair armChair = new ArmChair("armchair", 5);

        armChair.sitDown(character);

        assertEquals(MoodState.OK, character.getMood());
        assertEquals(ThingState.INTACT, armChair.getState());
        assertEquals(CharacterState.SITTING, character.getState());
        assertEquals(character, armChair.getOccupiedBy());
    }

    @Test
    public void givenArmChair_whenOccupied_thenCheckMood() {
        Character character1 = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        Character character2 = new Character("Ivan", CharacterState.STANDING, MoodState.OK, 1);
        ArmChair armChair = new ArmChair("armchair", 5);

        armChair.sitDown(character1);
        armChair.sitDown(character2);

        assertEquals(MoodState.ANGRY, character2.getMood());
        assertEquals(MoodState.OK, character1.getMood());
        assertEquals(ThingState.INTACT, armChair.getState());
        assertEquals(character1, armChair.getOccupiedBy());
    }

    @Test
    public void givenArmChair_whenCharacterGetsUp_thenCheckStates() {
        Character character = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        ArmChair armChair = new ArmChair("armchair", 5);

        armChair.sitDown(character);
        armChair.getUp(character);

        assertEquals(MoodState.OK, character.getMood());
        assertEquals(ThingState.INTACT, armChair.getState());
        assertEquals(CharacterState.STANDING, character.getState());
        assertEquals(null, armChair.getOccupiedBy());
    }

    @Test
    public void givenArmChair_whenWrongCharacterGetsUp_thenCheckStates() {
        Character character1 = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        Character character2 = new Character("Ivan", CharacterState.STANDING, MoodState.OK, 1);
        ArmChair armChair = new ArmChair("armchair", 5);

        armChair.sitDown(character1);
        armChair.getUp(character2);

        assertEquals(CharacterState.SITTING, character1.getState());
        assertEquals(CharacterState.STANDING, character2.getState());
        assertEquals(character1, armChair.getOccupiedBy());
    }

    @Test
    public void givenPopulatedPlanet_whenCharacterDestroy_thenCheckStates() {
        Character character = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        Planet planet = new Planet("mars", true, PlanetState.INTACT);

        character.destroy(planet);

        assertEquals(MoodState.ANGRY, character.getMood());
        assertEquals(PlanetState.DESTROYED, planet.getState());
    }

    @Test
    public void givenUnpopulatedPlanet_whenCharacterDestroy_thenCheckStates() {
        Character character = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        Planet planet = new Planet("mars", false, PlanetState.INTACT);

        character.destroy(planet);

        assertEquals(MoodState.OK, character.getMood());
        assertEquals(PlanetState.DESTROYED, planet.getState());
    }

    @Test
    public void givenCharacter_whenSkreamOnOtherCharcter_thenCheckStates() {
        Character character1 = new Character("John", CharacterState.STANDING, MoodState.OK, 1);
        Character character2 = new Character("Ivan", CharacterState.STANDING, MoodState.OK, 1);

        try {
            character1.skream(character2);
        } catch (CanNotSkreamOnSelfException e) {
            // nthg
        }

        assertEquals(MoodState.ANGRY, character2.getMood());
        assertEquals(MoodState.OK, character1.getMood());
    }

    @Test
    public void givenCharacter_whenSkreamOnSelf_thenthrowException() {
        Character character1 = new Character("John", CharacterState.STANDING, MoodState.OK, 1);

        assertThrows(CanNotSkreamOnSelfException.class, () -> {
            character1.skream(character1);
        });
    }
}