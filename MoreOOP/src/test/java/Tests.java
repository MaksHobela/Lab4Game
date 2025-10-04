import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import chars.Character;
import chars.Hobbit;
import chars.Elf;
import chars.King;
import chars.Knight;

class CharacterTest {
    
    @Test
    void testHobbit() {
        Character hobbit = new Hobbit();
        
        assertEquals(0, hobbit.getPower());
        assertEquals(3, hobbit.getHp());
        assertTrue(hobbit.isAlive());
    }
    
    @Test
    void testElf() {
        Character elf = new Elf();
        
        assertEquals(10, elf.getPower());
        assertEquals(10, elf.getHp());
        assertTrue(elf.isAlive());
    }
    
    @Test
    void testKing() {
        Character king = new King();
        
        assertTrue(king.getPower() >= 5 && king.getPower() <= 15);
        assertTrue(king.getHp() >= 5 && king.getHp() <= 15);
        assertTrue(king.isAlive());
    }
    
    @Test
    void testKnight() {
        Character knight = new Knight();
        
        assertTrue(knight.getPower() >= 2 && knight.getPower() <= 12);
        assertTrue(knight.getHp() >= 2 && knight.getHp() <= 12);
        assertTrue(knight.isAlive());
    }
    
    @Test
    void testElfKicks() {
        Character elf = new Elf();
        Character king = new King();
        king.setPower(15);
        
        elf.kick(king);
        
        assertEquals(14, king.getPower());
    }
    
    @Test
    void testCharacterDies() {
        Character hobbit = new Hobbit();
        hobbit.setHp(0);
        
        assertFalse(hobbit.isAlive());
    }
    
    @Test
    void testSetPower() {
        Character elf = new Elf();
        elf.setPower(20);
        
        assertEquals(20, elf.getPower());
    }
    
    @Test
    void testSetHp() {
        Character elf = new Elf();
        elf.setHp(5);
        
        assertEquals(5, elf.getHp());
        assertTrue(elf.isAlive());
    }
    
    @Test
    void testVaildCharacter() {
        CharacterFactory factory = new CharacterFactory();
        Character character = factory.createCharacter();
        
        assertTrue(character instanceof Hobbit || 
                   character instanceof Elf || 
                   character instanceof King || 
                   character instanceof Knight);
    }
    
    @Test
    void testNobleKicks() {
        Character king = new King();
        Character target = new Elf();
        int initialHp = target.getHp();
        
        king.kick(target);
        
        assertTrue(target.getHp() < initialHp);
    }
    
    @Test
    void testGameManagerFight() {
        Character elf = new Elf();
        Character hobbit = new Hobbit();
        GameManager game = new GameManager();
        
        game.fight(elf, hobbit);
        
        assertFalse(elf.isAlive() && hobbit.isAlive());
    }
}