import java.util.*;

// hashmap implementation using Array of Linked List
public class HashMap_2 {
    static class HashMap<K,V> {
        class Node {
            K key;
            V value;
            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }
        int n; // no. of nodes
        int N; // bucket or array size
        LinkedList<Node> buckets[];

        HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[4];
            for (int i=0; i < 4; i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }
        public int hashFunction(K key) {
            int bi = key.hashCode();
            return Math.abs(bi) % N; // 0 to N-1
        }
        public int searchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            for (int i=0; i < ll.size(); i++) {
                if (ll.get(i).key == key) {
                    return i;
                }
            }
            return -1;
        }
        public void rehash() {
            LinkedList<Node> oldBuckets[] = buckets;
            buckets = new LinkedList[N*2];
            for (int i=0; i < N*2; i++) {
                buckets[i] = new LinkedList<>();
            }

            for (int i=0; i < oldBuckets.length; i++) {
                LinkedList<Node> ll = oldBuckets[i];
                for (int j=0; j < ll.size(); j++) {
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }

        public void put(K key, V value) {
            // TC is O(lambda) or O(1) in average case
            // and in worst case it is O(n)
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            if (di == -1) {
                buckets[bi].add(new Node(key, value));
                n++;
            } else {
                Node node = buckets[bi].get(di);
                node.value = value;
            }
            double lambda = (double)(n/N);
            if (lambda > 2.0) {
                rehash();
            }
        }

        public V get(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            if (di == -1) {
                return null;
            } else {
                Node node = buckets[bi].get(di);
                return node.value;
            }
        }

        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            if (di == -1) {
                return false;
            } else {
                return true;
            }
        }

        public V remove(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            if (di == -1) {
                return null;
            } else {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();
            for (int i=0; i < buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];
                for (int j=0; j < ll.size(); j++) {
                    Node node = ll.get(j);
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty() {
            return n == 0;
        }
    }
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 150);
        map.put("China", 170);
        map.put("US", 90);

        ArrayList<String> keys = map.keySet();
        for (int i=0; i < keys.size(); i++) {
            System.out.println(keys.get(i)+" "+map.get(keys.get(i)));
        }
        map.remove("US");
        System.out.println(map.containsKey("US"));
    }
}
