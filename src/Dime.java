/**
 * Dime class overrides abstract Coin
 * @version 03.26.2026
 * @author Kayla Cao
 */
public class Dime extends Coin {
    /**
     * @return 0.1
     */
    @Override
    public double getValue() {
        return 0.1;
    }

    /**
     * @return "dime"
     */
    @Override
    public String getName() {
        return "dime";
    }
}
