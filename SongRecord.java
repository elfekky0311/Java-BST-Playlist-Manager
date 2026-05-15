/**
* SongRecord.java
*
* The SongRecord class represents a single song entry in the playlist system. 
* Each record consists of a SongKey and optional associated data
* such as file path, metadata, or null. This class supports equality
* and hashing based solely on the song key, making it compatible with
* data structures like hash tables and binary search trees.
* 
* Author: Omar Elfekky
* Date: July 14th 2025
*/

//source code is decompiled from a .class file
public class SongRecord {
    //unique key composed of title and artist
  private final SongKey key;  
  //optional data associated with song
  private final String data;

  //constructs a SongRecord with the given key and data
  public SongRecord(SongKey key, String data) {
    //key cannot be null
     if (key == null) {
        throw new IllegalArgumentException("SongKey cannot be null");
     } 
     else {
        this.key = key;
        this.data = data;
     }
  }

  //returns the SongKey for this record
  public SongKey getKey() {
     return this.key;
  }

  //returns the associated data
  public String getData() {
     return this.data;
  }

  //two SongRecords are equal if their keys are equal
  public boolean equals(Object obj) {
     if (this == obj) {
        return true;
     } 
     else if (!(obj instanceof SongRecord)) {
        return false;
     } 
     else {
        SongRecord other = (SongRecord) obj;
        return this.key.equals(other.key);
     }
  }

  //hash code is derived from the SongKey only
  public int hashCode() {
     return this.key.hashCode();
  }
}