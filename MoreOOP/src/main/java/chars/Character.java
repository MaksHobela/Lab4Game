package chars;

import kickstrat.KickStrategy;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Character {
    private int power;
    private int hp;
    private KickStrategy strategy;

    public Character() {
    }

    public Character(int power, int hp, KickStrategy strategy) {
        this.power = power;
        this.hp = hp;
        this.strategy = strategy;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public KickStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(KickStrategy strategy) {
        this.strategy = strategy;
    }

    public abstract void kick(Character target);

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                " {power=" + power +
                ", hp=" + hp + "}";
    }
}