class MyArrayList<T> {
    private Object[] list = new Object[10];
    private int size = 0;

    public void add(T item) {
        list[size] = item;
        size++;
    }

    public T get(int index) {
        return (T) list[index];
    }

    public void remove(int index) {
        for (int i = index; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        size--;
    }

    public void addAll(java.util.List<T> items) {
        for (T item : items) {
            add(item);
        }
    }
}