import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

// Модель: запис у журналі куратора
// apartment == null, якщо квартири немає (приватний будинок)
public record JournalEntry(String lastName, String firstName, LocalDate birthDate,
                           String phone, String street, String house, Integer apartment) {

    // STRICT відхиляє неіснуючі дати, наприклад 31.02
    public static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    @Override
    public String toString() {
        return lastName + " " + firstName
                + "\n   Дата народження: " + birthDate.format(DATE_FORMAT)
                + "\n   Телефон: " + phone
                + "\n   Адреса: вул. " + street + ", буд. " + house
                + (apartment != null ? ", кв. " + apartment : "");
    }
}
