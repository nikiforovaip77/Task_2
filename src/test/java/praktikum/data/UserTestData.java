package praktikum.data;

import org.apache.commons.lang3.RandomStringUtils;

public class UserTestData {

    public static User getRandomUser() {
        return new User(
                RandomStringUtils.randomAlphabetic(8) + "@test.com",
                RandomStringUtils.randomAlphabetic(8),
                RandomStringUtils.randomAlphabetic(8));
    }

    public static User getUserWithoutEmail() {
        return new User(
                null,
                RandomStringUtils.randomAlphabetic(8),
                RandomStringUtils.randomAlphabetic(8));
    }

    public static User getUserWithoutPassword() {
        return new User(
                RandomStringUtils.randomAlphabetic(8) + "@test.com",
                null,
                RandomStringUtils.randomAlphabetic(8));
    }

    public static User getUserWithoutName() {
        return new User(
                RandomStringUtils.randomAlphabetic(8) + "@test.com",
                RandomStringUtils.randomAlphabetic(8),
                null);
    }
}