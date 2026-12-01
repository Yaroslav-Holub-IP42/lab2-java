import java.time.LocalDate;
import java.util.Scanner;
import java.util.function.Predicate;

// Завдання 2.2: журнал куратора
public class Main {
    private static final Scanner in =
            new Scanner(System.in, System.getProperty("stdout.encoding", "UTF-8"));
    private static final Journal journal = new Journal();

    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println("Журнал куратора");
            System.out.println("1 - Додати запис");
            System.out.println("2 - Показати всі записи");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");

            switch (readLine()) {
                case "1" -> addEntry();
                case "2" -> System.out.println(journal.asText());
                case "0" -> {
                    System.out.println("До побачення!");
                    return;
                }
                default -> System.out.println("Невірний вибір, введіть 1, 2 або 0.");
            }
        }
    }

    // Запис створюється, лише коли всі поля правильні
    private static void addEntry() {
        String lastName = readField("Прізвище", Validator::isName,
                "з великої літери, щонайменше 2 літери");
        String firstName = readField("Ім'я", Validator::isName,
                "з великої літери, щонайменше 2 літери");
        String birthDate = readField("Дата народження", Validator::isBirthDate,
                "дд.мм.рррр, вік від " + Validator.MIN_AGE + " до " + Validator.MAX_AGE + " років");
        String phone = readField("Телефон", Validator::isPhone,
                "+380XXXXXXXXX або 0XXXXXXXXX");
        String street = readField("Вулиця", Validator::isStreet,
                "назва без \"вул.\", щонайменше 2 символи");
        String house = readField("Будинок", Validator::isHouse,
                "наприклад 12, 12А або 12/3");
        String apartment = readField("Квартира", Validator::isApartment,
                "число від 1 до 9999, Enter - якщо немає");

        journal.add(new JournalEntry(lastName, firstName,
                LocalDate.parse(birthDate, JournalEntry.DATE_FORMAT),
                Validator.normalizePhone(phone), street, house,
                apartment.isEmpty() ? null : Integer.valueOf(apartment)));
        System.out.println("Запис додано.");
    }

    // Повторює тільки неправильне поле, попередні зберігаються
    private static String readField(String title, Predicate<String> isValid, String format) {
        while (true) {
            System.out.print(title + " (" + format + "): ");
            String value = readLine();
            if (isValid.test(value)) {
                return value;
            }
            System.out.println("Неправильний формат, спробуйте ще раз.");
        }
    }

    // Кінець введення завершує програму; незавершений запис не зберігається
    private static String readLine() {
        if (!in.hasNextLine()) {
            System.out.println();
            System.out.println("Введення завершено, програму закрито.");
            System.exit(0);
        }
        return in.nextLine().trim();
    }
}
