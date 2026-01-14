import java.util.LinkedList;

public class HashTable<K, V> {
    public int capacity;
    public LinkedList<Entry<K, V>>[] buckets;
    public int size;

    @SuppressWarnings("unchecked")
    public HashTable(int initialCapacity) {
        this.capacity = initialCapacity;
        this.buckets = new LinkedList[capacity];
        this.size = 0;
    }

    // Función Hash simple
    public int getHash(K key) {
        int hash = key.hashCode();
        return Math.abs(hash) % capacity;
    }

    public void put(K key, V value) {
        int index = getHash(key);

        if (buckets[index] == null) {
            buckets[index] = new LinkedList<>();
        }

        // Verificar si la clave ya existe y actualizar
        for (Entry<K, V> entry : buckets[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        // Insertar nuevo si no existe
        buckets[index].add(new Entry<>(key, value));
        size++;
    }

    public V get(K key) {
        int index = getHash(key);

        if (buckets[index] != null) {
            for (Entry<K, V> entry : buckets[index]) {
                if (entry.key.equals(key)) {
                    return entry.value;
                }
            }
        }
        return null;
    }

    public int size() {
        return size;
    }
}