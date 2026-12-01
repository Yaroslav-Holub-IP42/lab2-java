import java.util.ArrayList;

// Модель: журнал куратора
public class Journal {
    private final ArrayList<JournalEntry> entries = new ArrayList<>();

    public void add(JournalEntry entry) {
        entries.add(entry);
    }

    // Усі записи з номерами
    public String asText() {
        if (entries.isEmpty()) {
            return "Журнал порожній.";
        }
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < entries.size(); i++) {
            if (i > 0) {
                text.append('\n');
            }
            text.append(i + 1).append(". ").append(entries.get(i));
        }
        return text.toString();
    }
}
