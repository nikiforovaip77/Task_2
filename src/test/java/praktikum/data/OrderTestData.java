package praktikum.data;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class OrderTestData {

    // Валидные хеши ингредиентов из документации
    public static final String VALID_BUN_HASH = "61c0c5a71d1f82001bdaaa6c";        // Краторная булка
    public static final String VALID_INGREDIENT_HASH = "61c0c5a71d1f82001bdaaa6f"; // Мясо

    public static List<String> getValidIngredients() {
        return Arrays.asList(VALID_BUN_HASH, VALID_INGREDIENT_HASH);
    }

    public static List<String> getEmptyIngredients() {
        return Collections.emptyList();
    }

    public static List<String> getInvalidIngredients() {
        return Arrays.asList("invalid_hash_123", "invalid_hash_456");
    }
}