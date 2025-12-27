package util;

import java.util.ArrayList;
import java.util.List;

// GENERIC CLASS EXAMPLE (Collections + Generics)
public class Repository<T> {
    // Uses a Collection (ArrayList) to store items
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void remove(T item) {
        items.remove(item);
    }

    public List<T> getAll() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}