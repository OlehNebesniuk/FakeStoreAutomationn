package utils;

import java.util.concurrent.ThreadLocalRandom;

import static constants.Constants.ProductData.MAX_PRODUCT_INDEX;
import static constants.Constants.ProductData.MIN_PRODUCT_INDEX;

public class RandomUtils {

    public static int getRandomInt (int min, int max) {
       return ThreadLocalRandom.current().nextInt(min, max + 1);

    }
    public static int getIndex () {
        int index = RandomUtils.getRandomInt(MIN_PRODUCT_INDEX, MAX_PRODUCT_INDEX);
        return index;
    }

}
