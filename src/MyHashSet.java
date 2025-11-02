class MyHashSet<T> {
    private Object[] table = new Object[10];
    private int count = 0;

    public void add(T item) {
        if (!has(item)) {
            table[count] = item;
            count++;
        }
    }

    public void remove(T item) {
        for (int i = 0; i < count; i++) {
            if (table[i].equals(item)) {
                table[i] = table[count - 1];
                table[count - 1] = null;
                count--;
                break;
            }
        }
    }

    private boolean has(T item) {
        for (int i = 0; i < count; i++) {
            if (table[i].equals(item)) {
                return true;
            }
        }
        return false;
    }
}