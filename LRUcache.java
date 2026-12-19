import java.util.HashMap;

public class LRUcache<K,V> {

    private final int capacity;
    private HashMap<K,V> map;
    private DoublyLinkedList<K,V> list;

    public LRUcache(int capacity){
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.list = new DoublyLinkedList<>();
    }

    public synchronized V get(K key){
        if(!map.containsKey(key)){
            return null;
        }

        Node<K,V> node = (Node<K, V>) map.get(key);
        list.addFirst(node);
        return node.value;

    }

    public synchronized void put(K key, V value){

        if(map.containsKey(key)){
            // if already exists
            Node<K,V> node = (Node<K, V>) map.get(key);
            node.value = value;
            list.moveToFront(node);
        }else{
            //check if full
            if(map.size() == capacity){
                Node<K,V> lru = list.removeLast();
                if(lru != null){
                    map.remove(lru.key);
                }
            }

            Node<K,V> newnode = new Node<>(key,value);
            list.addFirst(newnode);
            map.put(key, (V) newnode);

        }

    }

}
