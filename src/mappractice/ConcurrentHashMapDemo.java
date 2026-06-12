package mappractice;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String,Integer> map = new ConcurrentHashMap<>();

        //Java 7 --> segment based locking --> 16 segments --> smaller hashmaps
        //independent locking of 16 smaller hashmaps
        //Only the segment being written to or read from is locked
        //write : lock

        //Java 8 --> No segmentation
        // --> Compare-And-Swap approach --> no locking except resizing or collision(lock on bucket not on map)
        //example -->
        //Thread A last sa --> x=42
        //Thread A work -- > x to 50
        //if x is still 42, then change it to 50 else dont change and retry

        // put --> index --> check index is empty --> then put
        //update --> last saw --> same  --> update / retry

        //resizing - double , load factor - 0.75f, capacity * 0.75 >
        // then size of internal array will be doubled (in hashmap)
        //But in ConcurrentHashMap incremental resizing
        //size full add 1 bucket
        //locking in resizing and collision

        //read  - no locking
        //write - compare and swap

        //It is a concurrent version of HashMap , not sorted.

    }
}
