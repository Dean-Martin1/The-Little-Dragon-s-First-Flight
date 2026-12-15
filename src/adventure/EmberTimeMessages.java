package adventure;

import java.time.LocalTime;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Displays messages from Ember's adventure based on the time of day
 * and the user's language.
 */
public class EmberTimeMessages
	{

    /**
     * Runs the application using the computer's current time
     * and default locale.
     *
     * @param args command-line arguments; not used
     */
    public static void main(String[] args) {

        LocalTime currentTime = LocalTime.now();
        Locale userLocale = Locale.getDefault();

        testMessage(currentTime, userLocale);
    }

    /**
     * Selects an English or Spanish adventure message for a given time.
     * Time periods are evaluated using hours and minutes.
     *
     * @param currentTime the time to check
     * @param locale the user's language and regional settings
     * @return the message for the specified time and language
     */
    public static String getMessage(LocalTime currentTime, Locale locale) {

        Locale messageLocale;

        if ("es".equals(locale.getLanguage())) {
            messageLocale = Locale.forLanguageTag("es");
        } else {
            messageLocale = Locale.ENGLISH;
        }

        ResourceBundle messages = ResourceBundle.getBundle(
                "adventure.EmberMessages", messageLocale);

        int minutes = currentTime.getHour() * 60
                + currentTime.getMinute();

        if (minutes <= 360) {
            // Early Morning 00:00 through 06:00
            return messages.getString("earlyMorning");

        } else if (minutes < 720) {
            // Morning 06:01 through 11:59
            return messages.getString("morning");

        } else if (minutes < 780) {
            // Noon 12:00 through 12:59
            return messages.getString("noon");

        } else if (minutes < 1260) {
            // Afternoon 13:00 through 20:59
            return messages.getString("afternoon");

        } else {
            // Evening 21:00 through 23:59
            return messages.getString("evening");
        }
    }

    /**
     * Prints a message using a supplied time and locale.
     * These two parameters allow testing without changing
     * the computer's clock or language settings.
     *
     * @param currentTime the time being tested
     * @param locale the locale being tested
     */
    public static void testMessage(LocalTime currentTime, Locale locale) {

        String message = getMessage(currentTime, locale);

        System.out.println(
                currentTime + " [" + locale.toLanguageTag() + "] "
                + message
        );
    }
}