/**
 * PlaylistException.java
 * 
 * The PlaylistException class defines a custom exception type used within 
 * the playlist management system. It is thrown in cases where an operation 
 * on the playlist fails, such as attempting to insert a duplicate song or 
 * remove a non-existent one.
 * 
 * Author: Omar Elfekky  
 * Date: July 13th 2025
 */

 public class PlaylistException extends Exception {
    
    //passes custom error message to the parent Exception class
    public PlaylistException(String message) {
        super(message);
    }
}