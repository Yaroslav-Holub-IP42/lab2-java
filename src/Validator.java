import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// Перевірка формату полів
public class Validator {
    public static final int MIN_AGE = 14;
    public static final int MAX_AGE = 100;

    // Велика перша літера; дозволені апостроф і дефіс усередині
    private static final String NAME = "\\p{Lu}\\p{Ll}*(['’ʼ-]\\p{L}\\p{Ll}*)*";
    // +380XXXXXXXXX, 380XXXXXXXXX або 0XXXXXXXXX
    private static final String PHONE = "(\\+?380|0)\\d{9}";
    // Назва вулиці може починатися з числа: "8 Березня"
    private static final String STREET = "[\\p{L}\\d][\\p{L}\\d .'’ʼ-]+";
    // Префікс "вул." / "вулиця" вводити не треба: він додається при виводі
    private static final String STREET_PREFIX = "(?iu)(вул\\.?|вулиця)(\\s.*|\\..*)?";
    // 12, 12А, 12/3
    private static final String HOUSE = "[1-9]\\d{0,3}\\p{L}?(/[1-9]\\d{0,3})?";
    private static final String APARTMENT = "[1-9]\\d{0,3}";

    public static boolean isName(String text) {
        return text.length() >= 2 && text.matches(NAME);
    }

    // Вік студента від MIN_AGE до MAX_AGE років
    public static boolean isBirthDate(String text) {
        try {
            LocalDate date = LocalDate.parse(text, JournalEntry.DATE_FORMAT);
            LocalDate today = LocalDate.now();
            return !date.isAfter(today.minusYears(MIN_AGE))
                    && date.isAfter(today.minusYears(MAX_AGE + 1));
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isPhone(String text) {
        return text.matches(PHONE);
    }

    // Зводить номер до вигляду +380XXXXXXXXX
    public static String normalizePhone(String text) {
        return "+380" + text.substring(text.length() - 9);
    }

    // У назві має бути хоча б одна літера і не має бути префікса "вул."
    public static boolean isStreet(String text) {
        return text.matches(STREET) && text.matches(".*\\p{L}.*")
                && !text.matches(STREET_PREFIX);
    }

    public static boolean isHouse(String text) {
        return text.matches(HOUSE);
    }

    // Порожнє значення означає, що квартири немає
    public static boolean isApartment(String text) {
        return text.isEmpty() || text.matches(APARTMENT);
    }
}
