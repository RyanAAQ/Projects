package dsa.map;

public class Map {
    private int[] keys = new int[10];
    private int[] values = new int[10];
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void put(int key, int value) {
        int index = findIndex(key);
        if (index >= 0) {
            values[index] = value;
            return;
        }
        if (size == keys.length) {
            resize();
        }
        keys[size] = key;
        values[size] = value;
        size++;
    }

    public int get(int key) {
        int index = findIndex(key);
        if (index < 0) {
            throw new IllegalArgumentException("Key was not found");
        }
        return values[index];
    }

    public boolean containsKey(int key) {
        return findIndex(key) >= 0;
    }

    public boolean remove(int key) {
        int index = findIndex(key);
        if (index < 0) {
            return false;
        }
        for (int count = index; count < size - 1; count++) {
            keys[count] = keys[count + 1];
            values[count] = values[count + 1];
        }
        size--;
        return true;
    }

    public void clear() {
        size = 0;
    }

    private int findIndex(int key) {
        for (int index = 0; index < size; index++) {
            if (keys[index] == key) {
                return index;
            }
        }
        return -1;
    }

    private void resize() {
        int[] newKeys = new int[keys.length * 2];
        int[] newValues = new int[values.length * 2];
        for (int index = 0; index < size; index++) {
            newKeys[index] = keys[index];
            newValues[index] = values[index];
        }
        keys = newKeys;
        values = newValues;
    }
}
