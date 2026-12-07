package adventure;

import java.time.LocalTime;
import java.util.Locale;

/**
 * Tests Ember's adventure messages in English and Spanish
 * for different times of the day.
 */
public class EmberTimeMessagesTest {

    /**
     * Runs the tests for all five time periods in both languages.
     *
     * @param args command-line arguments; not used
     */
    public static void main(String[] args) {

        Locale english = Locale.ENGLISH;
        Locale spanish = Locale.forLanguageTag("es");

        System.out.println("English Messages");

        EmberTimeMessages.testMessage(LocalTime.of(3, 0), english);
        EmberTimeMessages.testMessage(LocalTime.of(8, 0), english);
        EmberTimeMessages.testMessage(LocalTime.of(12, 30), english);
        EmberTimeMessages.testMessage(LocalTime.of(15, 0), english);
        EmberTimeMessages.testMessage(LocalTime.of(22, 0), english);

        System.out.println("\nSpanish Messages");

        EmberTimeMessages.testMessage(LocalTime.of(3, 0), spanish);
        EmberTimeMessages.testMessage(LocalTime.of(8, 0), spanish);
        EmberTimeMessages.testMessage(LocalTime.of(12, 30), spanish);
        EmberTimeMessages.testMessage(LocalTime.of(15, 0), spanish);
        EmberTimeMessages.testMessage(LocalTime.of(22, 0), spanish);
    }
}