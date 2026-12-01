/**
 * this program creates a menu of every possible hot dog
 * combination using seven different toppings.
 *
 * @author Wyatt Hanley
 */
public class HotDog {

    /**
     * prints every possible hot dog combination and its price.
     *
     * @return the total number of combinations
     */
    public long printMenu() {

        // store the names of all seven toppings.
        String[] toppings = {
            "Ketchup",
            "Mustard",
            "Chopped Onions",
            "Tomato Wedge",
            "Sweet Relish",
            "Sport Peppers",
            "Sauerkraut"
        };

        // store the price of each topping in cents.
        int[] prices = {15, 17, 20, 25, 30, 35, 45};

        // set the starting price of a dog in a bun to 99 cents.
        int basePrice = 99;

        // start the combination counter at zero.
        long count = 0;

        // loop through all 128 possible topping combinations.
        for (int i = 0; i < 128; i++) {

            // start each hot dog with its base price.
            int totalPrice = basePrice;

            // start the menu description.
            String description = "Dog in Bun";

            // check each topping to see if it is included.
            for (int j = 0; j < toppings.length; j++) {

                // check whether this topping is selected.
                if ((i & (1 << j)) != 0) {

                    // add the selected topping's price.
                    totalPrice += prices[j];

                    // add the topping's name to the description.
                    description += (description.equals("Dog in Bun")
                        ? " with " : ", ") + toppings[j];
                }
            }

            // print the combination number, description, and price.
            System.out.printf("%3d %-80s $%d.%02d%n",
                count, description, totalPrice / 100, totalPrice % 100);

            // increase the combination counter.
            count++;
        }

        // return the total number of combinations.
        return count;
    }

    /**
     * starts the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // create a HotDog object.
        HotDog obj = new HotDog();

        // print the menu and save the number of combinations.
        long count = obj.printMenu();

        // check that all 128 combinations were printed.
        assert count == 128;
    }
}