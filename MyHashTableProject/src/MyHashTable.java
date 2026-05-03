
public class MyHashTable<K, V> {
    private class HashNode<K, V> {
        private K key;
        private V value;
        private HashNode<K, V> next;
        
        public HashNode(K key, V value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public String toString() {
            return "{" + key + " " + value + "}";
        }
    }
    private HashNode<K, V>[] chainArray;
    private int M = 11;
    private int size;

    public MyHashTable() {
        this.chainArray = new HashNode[M];
        this.size = 0;
    }
    public MyHashTable(int M) {
        this.M = M;
        this.chainArray = new HashNode[M];
        this.size = 0;
    }
    

    private int hash(K key) {
        int hashCode = key.hashCode();
        int index = Math.abs(hashCode) % M;
        return index;
    }

    public void put(K key, V value) {
        int bucketIndex = hash(key);
        HashNode<K, V> head = chainArray[bucketIndex];

        HashNode<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        size++;
        HashNode<K, V> newNode = new HashNode<>(key, value);
        newNode.next = head;
        chainArray[bucketIndex] = newNode;
    }

    public V get(K key) {
        int bucketIndex = hash(key);
        HashNode<K, V> head = chainArray[bucketIndex];

        HashNode<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    public V remove(K key) {
        int bucketIndex = hash(key);
        HashNode<K, V> head = chainArray[bucketIndex];

        if (head == null) {
            return null;
        }

        if (head.key.equals(key)) {
            V removedValue = head.value;
            chainArray[bucketIndex] = head.next;
            size--;
            return removedValue;
        }

        HashNode<K, V> prev = head;
        HashNode<K, V> current = head.next;
        
        while (current != null) {
            if (current.key.equals(key)) {
                V removedValue = current.value;
                prev.next = current.next;
                size--;
                return removedValue;
            }
            prev = current;
            current = current.next;
        }

        return null;
    }

    public boolean contains(V value) {
        for (int i = 0; i < M; i++) {
            HashNode<K, V> current = chainArray[i];
            while (current != null) {
                if (current.value.equals(value)) {
                    return true;
                }
                current = current.next;
            }
        }
        return false;
    }

    public K getKey(V value) {
        for (int i = 0; i < M; i++) {
            HashNode<K, V> current = chainArray[i];
            while (current != null) {
                if (current.value.equals(value)) {
                    return current.key;
                }
                current = current.next;
            }
        }
        return null;
    }

    public int size() {
        return size;
    }

    public void printBucketSizes() {
        System.out.println("=== Hash Table Bucket Distribution ===");
        System.out.println("Total buckets (M): " + M);
        System.out.println("Total elements: " + size);
        System.out.println("Load factor: " + String.format("%.2f", (double)size / M));
        System.out.println("\nBucket sizes:");
        
        for (int i = 0; i < M; i++) {
            int bucketSize = 0;
            HashNode<K, V> current = chainArray[i];
            while (current != null) {
                bucketSize++;
                current = current.next;
            }

            StringBuilder bar = new StringBuilder();
            for (int j = 0; j < bucketSize; j++) {
                bar.append("█");
            }
            
            System.out.printf("Bucket %3d: %4d elements %s\n", i, bucketSize, bar);
        }
    }
}
