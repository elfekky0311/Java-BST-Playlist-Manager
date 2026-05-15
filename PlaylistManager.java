/**
 * PlaylistManager.java
 *
 * The PlaylistManager class acts as the main driver for managing a playlist of songs. 
 * It reads an initial list of songs from a file, then allows either interactive or 
 * automated (test) command input to manage the playlist. Users can add, play, delete, 
 * and list songs, as well as view the first and last songs in the playlist. This class 
 * works alongside SongPlaylist, SongKey, and SongRecord to perform all playlist operations.
 * 
 * Author: Omar Elfekky
 * Date: July 14th 2025
 */

 public class PlaylistManager {
    //flag to determine if program is running in test mode
    private static boolean testMode = false;

    public static void main(java.lang.String[] args) {
        //check if a song file argument is provided
        if (args.length < 1) {
            java.lang.System.err.println("Usage: java PlaylistManager <songfile> [test]");
            return;
        }

        //enable test mode if "test" is passed as second argument
        if (args.length > 1 && args[1].equals("test")) {
            testMode = true;
        }

        SongPlaylist playlist = new SongPlaylist();

        //load initial songs from the file inputted
        loadInitialSongs(playlist, args[0]);

        //start the appropriate mode based on testMode flag
        if (testMode) {
            runTestMode(playlist);
        } 
        else {
            runInteractiveMode(playlist);
        }
    }

    //handles inputted commands from the console in interactive mode
    private static void runInteractiveMode(SongPlaylist playlist) {
        java.util.Scanner scanner = new java.util.Scanner(java.lang.System.in);
        while (true) {
            java.lang.System.out.print("Enter next command: ");
            java.lang.String command = scanner.nextLine().trim();

            //exit commands
            if (command.equalsIgnoreCase("exit") || 
                command.equalsIgnoreCase("quit") || 
                command.equalsIgnoreCase("finish")) 
                {
                break;
            }

            //process commands entered
            processCommand(playlist, command);
        }
        scanner.close();
    }

    //handles input for test mode
    private static void runTestMode(SongPlaylist playlist) {
        java.util.Scanner scanner = new java.util.Scanner(java.lang.System.in);
        while (scanner.hasNextLine()) {
            java.lang.String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("exit") || 
                command.equalsIgnoreCase("quit") || 
                command.equalsIgnoreCase("finish")) {
                break;
            }

            processCommand(playlist, command);
        }
        scanner.close();
    }

    //loads songs from a file and adds them to the playlist
    private static void loadInitialSongs(SongPlaylist playlist, java.lang.String filename) {
        try (java.util.Scanner fileScanner = new java.util.Scanner(new java.io.File(filename))) {
            while (fileScanner.hasNextLine()) {
                java.lang.String title = fileScanner.nextLine().trim();
                if (!fileScanner.hasNextLine()) break;
                java.lang.String artist = fileScanner.nextLine().trim();

                SongKey key = new SongKey(title, artist);
                SongRecord record = new SongRecord(key, null);

                //attempt to add the song, watch out for duplicates!!!
                try {
                    playlist.put(record);
                } 
                catch (PlaylistException e) {
                    if (!testMode) {
                        java.lang.System.out.println("duplicate song " + title + " by " + artist);
                    }
                }
            }
        } 
        catch (java.io.FileNotFoundException e) {
            java.lang.System.err.println("Error: Input file not found");
            if (testMode) java.lang.System.exit(1);
        }
    }

    //determines which of the following command handlers to call
    private static void processCommand(SongPlaylist playlist, java.lang.String command) {
        try {
            if (command.startsWith("play ")) {
                handlePlayCommand(playlist, command.substring(5));
            } 
            else if (command.startsWith("add ")) {
                handleAddCommand(playlist, command.substring(4));
            } 
            else if (command.startsWith("delete ")) {
                handleDeleteCommand(playlist, command.substring(7));
            } 
            else if (command.startsWith("list ")) {
                handleListCommand(playlist, command.substring(5));
            } 
            else if (command.equals("first")) {
                handleFirstCommand(playlist);
            } 
            else if (command.equals("last")) {
                handleLastCommand(playlist);
            } 
            else if (!command.isEmpty()) {
                java.lang.System.out.println("Invalid command.");
            }
        } 
        catch (java.lang.Exception e) {
            if (!testMode) {
                java.lang.System.out.println("Error processing command: " + e.getMessage());
            }
        }
    }

    //handles the "play" command, retrieves and displays song or nearby alternatives
    private static void handlePlayCommand(SongPlaylist playlist, java.lang.String input) {
        java.lang.String[] parts = input.split(" by ", 2);
        if (parts.length != 2) {
            java.lang.System.out.println("Invalid command format for play.");
            return;
        }

        java.lang.String title = parts[0].trim();
        java.lang.String artist = parts[1].trim();
        SongKey key = new SongKey(title, artist);
        SongRecord record = playlist.get(key);

        if (record != null) {
            java.lang.System.out.println("Now playing: " + record.getKey().getTitle() + 
                             " by " + record.getKey().getArtist());
        } 
        else {
            java.lang.System.out.println("The song " + key.getTitle() + " by " + 
                              key.getArtist() + " is not in the playlist.");
            
            //display predecessor and successor for context
            SongRecord pred = playlist.predecessor(key);
            SongRecord succ = playlist.successor(key);
            
            java.lang.System.out.println("Preceding song: " + 
                (pred != null ? pred.getKey().getTitle() + " by " + 
                pred.getKey().getArtist() : ""));
            java.lang.System.out.println("Following song: " + 
                (succ != null ? succ.getKey().getTitle() + " by " + 
                succ.getKey().getArtist() : ""));
        }
    }

    //handles the "add" command to insert a new song into the playlist
    private static void handleAddCommand(SongPlaylist playlist, String input) {
        String[] parts = input.split(" by ", 2);
        if (parts.length != 2) {
            System.out.println("Invalid command format for add.");
            return;
        }

        String title = parts[0].trim();
        String artist = parts[1].trim();
        SongKey key = new SongKey(title, artist);
        SongRecord record = new SongRecord(key, null);

        try {
            playlist.put(record);
            System.out.println("added " + title + " by " + artist);
        } 
        catch (PlaylistException e) {
            System.out.println(title + " by " + artist + " already in the playlist");
        }
    }

    //handles the "delete" command to remove a song
    private static void handleDeleteCommand(SongPlaylist playlist, java.lang.String input) {
        java.lang.String[] parts = input.split(" by ", 2);
        if (parts.length != 2) {
            java.lang.System.out.println("Invalid command format for delete.");
            return;
        }

        java.lang.String title = parts[0].trim();
        java.lang.String artist = parts[1].trim();
        SongKey key = new SongKey(title, artist);

        try {
            playlist.remove(key);
            java.lang.System.out.println("removed " + title + " by " + artist);
        } 
        catch (PlaylistException e) {
            java.lang.System.out.println("No song with the title \"" + title + 
                             "\" by \"" + artist + "\" exists in the playlist.");
        }
    }

    //handles the "list" command to display all songs starting with a given prefix
    private static void handleListCommand(SongPlaylist playlist, java.lang.String prefix) {
        prefix = prefix.toLowerCase();
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        int count = 0;
        
        SongRecord current = playlist.first();
        while (current != null) {
            java.lang.String title = current.getKey().getTitle();
            if (title.startsWith(prefix)) {
                if (count > 0) result.append(", ");
                result.append(title).append(" by ").append(current.getKey().getArtist());
                count++;
            }
            current = playlist.successor(current.getKey());
        }

        if (count == 0) {
            java.lang.System.out.println("No songs in the playlist start with prefix " + prefix);
        } 
        else {
            java.lang.System.out.println(count);
            java.lang.System.out.println(result.toString());
        }
    }

    //displays the first song in the playlist
    private static void handleFirstCommand(SongPlaylist playlist) {
        SongRecord record = playlist.first();
        if (record == null) {
            java.lang.System.out.println("The playlist is empty.");
        } 
        else 
        {
            java.lang.System.out.println(record.getKey().getTitle() + " by " + 
                             record.getKey().getArtist());
        }
    }

    //displays the last song in the playlist
    private static void handleLastCommand(SongPlaylist playlist) {
        SongRecord record = playlist.last();
        if (record == null) {
            java.lang.System.out.println("The playlist is empty.");
        } 
        else {
            java.lang.System.out.println(record.getKey().getTitle() + " by " + 
                             record.getKey().getArtist());
        }
    }
}
