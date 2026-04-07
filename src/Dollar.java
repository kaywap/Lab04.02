/**
 * Dollar class overrides abstract Coin
 * @version 03.26.2026
 * @author Kayla Cao
 */
public class Dollar extends Coin{
    /**
     * @return 1.0
     */
    @Override
    public double getValue() {
        return 1.;
    }

    /**
     * @return "dollar"
     */
    @Override
    public String getName() {
        return "dollar";
    }
}
