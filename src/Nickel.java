/**
 * Nickel class overrides abstract Coin
 * @version 03.26.2026
 * @author Kayla Cao
 */
public class Nickel extends  Coin {
    /**
     * @return 0.05
     */
    @Override
    public double getValue() {
        return 0.05;
    }

    /**
     * @return "nickel"
     */
    @Override
    public String getName() {
        return "nickel";
    }
}
