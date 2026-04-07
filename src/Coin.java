/**
 * Abstract declaration of a Coin object, will be extended by Penny, Nickel, Dime, etc.
 */
public abstract class Coin implements Comparable<Coin> {
    /**
     * @return .01, .05, ..., .5, 1.0 based on implementing class object's value
     */
    public abstract double getValue();

    /**
     * @return "penny", "nickel", ..., "half dollar", "dollar"
     */
    public abstract String getName();

    /**
     * define in the class: pennies, dimes...
     * @return plural version of name
     */
    public String getPluralName() {
        return (!getName().equals("penny")) ? getName() + "s" : "pennies";
    }


    public int compareTo(Coin o) {
        return Double.compare(getValue(), o.getValue());
    }

}
