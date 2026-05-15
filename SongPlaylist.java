/**
 * SongPlaylist.java
 *
 * The SongPlaylist class implements a BST to manage a collection 
 * of SongRecord objects using their SongKey as the sorting key. It provides methods 
 * for adding, removing, and retrieving songs, as well as finding successors, 
 * predecessors, and the first and last songs in sorted order. This class adheres to 
 * the SongPlaylistADT interface and forms the core data structure behind the playlist.
 * 
 * Author: Omar Elfekky
 * Date: July 14th 2025
 */

 public class SongPlaylist implements SongPlaylistADT {
    //root node of the BST
    private Node root;

    //inner class representing a node in the BST
    private class Node {
        //the song stored at this node
        SongRecord record;
        //the left and right child nodes
        Node left, right; 

        Node(SongRecord record) {
            this.record = record;
        }
    }

    //retrieves a song record by its key
    public SongRecord get(SongKey k) {
        return get(root, k);
    }

    //recursive helper for get
    private SongRecord get(Node x, SongKey k) {
        //base case not found
        if (x == null) return null;
        int cmp = k.compareTo(x.record.getKey());
        if (cmp < 0) return get(x.left, k);
        else if (cmp > 0) return get(x.right, k);
        //found the song
        else return x.record;
    }

    //inserts a new SongRecord into playlist
    public void put(SongRecord r) throws PlaylistException {
        root = put(root, r);
    }

    //recursive helper for put
    private Node put(Node x, SongRecord r) throws PlaylistException {
        //found insertion point
        if (x == null) return new Node(r);
        int cmp = r.getKey().compareTo(x.record.getKey());
        if (cmp < 0) x.left = put(x.left, r);
        else if (cmp > 0) x.right = put(x.right, r);
        else throw new PlaylistException("Duplicate song");
        return x;
    }

    //removes a SongRecord from the playlist by key
    public void remove(SongKey k) throws PlaylistException {
        root = remove(root, k);
    }

    //recursive helper for remove
    private Node remove(Node x, SongKey k) throws PlaylistException {
        if (x == null) throw new PlaylistException("Key not found");
        int cmp = k.compareTo(x.record.getKey());
        if (cmp < 0) x.left = remove(x.left, k);
        else if (cmp > 0) x.right = remove(x.right, k);
        else {
            //node with only one child or no child
            if (x.right == null) return x.left;
            if (x.left == null) return x.right;

            //node with two children: replace with in-order successor
            Node t = x;
            //get the smallest node in the right subtree
            x = min(t.right);      
            //delete that minimum node
            x.right = deleteMin(t.right); 
            //connect left subtree
            x.left = t.left;         
        }
        return x;
    }

    //finds the node with the minimum key in a subtree
    private Node min(Node x) {
        if (x.left == null) return x;
        return min(x.left);
    }

    //deletes the minimum node in a subtree
    private Node deleteMin(Node x) {
        if (x.left == null) return x.right;
        x.left = deleteMin(x.left);
        return x;
    }

    //finds the next song of a given key
    public SongRecord successor(SongKey k) {
        Node x = root;
        Node succ = null;
        while (x != null) {
            int cmp = k.compareTo(x.record.getKey());
            if (cmp < 0) {
                succ = x;
                x = x.left;
            } 
            else {
                x = x.right;
            }
        }
        return succ != null ? succ.record : null;
    }

    //finds the previous song of a given key
    public SongRecord predecessor(SongKey k) {
        Node x = root;
        Node pred = null;
        while (x != null) {
            int cmp = k.compareTo(x.record.getKey());
            if (cmp > 0) {
                pred = x;
                x = x.right;
            } 
            else {
                x = x.left;
            }
        }
        return pred != null ? pred.record : null;
    }

    //finds the node with the maximum key in a subtree
    private Node max(Node x) {
        if (x.right == null) return x;
        return max(x.right);
    }

    //returns the first song in the playlist
    public SongRecord first() {
        if (root == null) return null;
        return min(root).record;
    }

    //returns the last song in the playlist
    public SongRecord last() {
        if (root == null) return null;
        return max(root).record;
    }
}
