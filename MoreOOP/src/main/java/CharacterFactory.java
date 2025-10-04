import java.util.ArrayList;
import java.util.Random;

import chars.Character;
import chars.Elf;
import chars.Hobbit;
import chars.King;
import chars.Knight;

public class CharacterFactory {
    private static final Random random = new Random();

    public Character createCharacter() {
        ArrayList<Character> characters = new ArrayList<>();
        characters.add(new Elf());
        characters.add(new Hobbit());
        characters.add(new King());
        characters.add(new Knight());
        
        int randomIndex = random.nextInt(characters.size());
        return characters.get(randomIndex);
    }
}