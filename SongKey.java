/**
 * SongKey.java
 *
 * The SongKey class represents a unique identifier for a song, consisting of its title 
 * and artist. It supports comparison and equality checks, enabling it to be used as a 
 * key in data structures such as binary search trees and hash tables. All comparisons 
 * are case-insensitive, as the title and artist are stored in lowercase.
 *
 * Author: Omar Elfekky
 * Date: July 14th 2025
 */

 public class SongKey implements Comparable<SongKey> {
    private final String title;
    private final String artist;

    //constructs a SongKey using lowercase versions of the title and artist to make comparisons case-insensitive
    public SongKey(String title, String artist) {
        this.title = title.toLowerCase();
        this.artist = artist.toLowerCase();
    }

    //returns the song title
    public String getTitle() {
        return title;
    }

    //returns the song artist
    public String getArtist() {
        return artist;
    }

    //compares two SongKey objects: first by title, then by artist if titles are equal
    public int compareTo(SongKey other) {
        int titleCompare = this.title.compareTo(other.title);
        if (titleCompare != 0) return titleCompare;
        return this.artist.compareTo(other.artist);
    }

    //checks if the same song exists
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof SongKey)) return false;
        SongKey other = (SongKey) obj;
        return title.equals(other.title) && artist.equals(other.artist);
    }

    //generates a hash code based on title and artist
    public int hashCode() {
        return title.hashCode() * 31 + artist.hashCode();
    }
}
