public class StripedLRUcache<K,V>{

    private final LRUcache<K,V> shards[];

    public StripedLRUcache(int shardCount,int shardCap){
        shards = new LRUcache[shardCount];
        for(int i=0;i<shardCount;i++){
            shards[i] = new LRUcache<>(shardCap);
        }
    }

    public LRUcache<K,V> shardFor(K key){
        int idx = (key.hashCode()) % shards.length;
        return shards[idx];
    }

    public V get(K key){
        return shardFor(key).get(key);
    }

    public void put(K key,V value){
         shardFor(key).put(key,value);
    }






}