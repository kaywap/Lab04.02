/**
 * Quarter class overrides abstract Coin
 * @version 03.26.2026
 * @author Kayla Cao
 */
public class Quarter extends Coin {
    /**
     * @return 0.25
     */
    @Override
    public double getValue() {
        return 0.25;
    }

    /**
     * @return "quarter"
     */
    @Override
    public String getName() {
        return "quarter";
    }
}
