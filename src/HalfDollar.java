/**
 * HalfDollar class overrides abstract Coin
 * @version 03.26.2026
 * @author Kayla Cao
 */
public class HalfDollar extends Coin{
    /**
     * @return 0.5
     */
    @Override
    public double getValue() {
        return 0.5;
    }

    /**
     * @return "half dollar"
     */
    @Override
    public String getName() {
        return "half dollar";
    }
}
