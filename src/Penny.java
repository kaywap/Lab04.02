/**
 * Penny class overrides abstract Coin
 * @version 03.26.2026
 * @author Kayla Cao
 */
public class Penny extends Coin {
    /**
     * @return .01
     */
    @Override
    public double getValue() {
        return 0.01;
    }

    /**
     * @return "penny"
     */
    @Override
    public String getName() {
        return "penny";
    }
}
