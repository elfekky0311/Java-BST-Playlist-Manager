public interface SongPlaylistADT {
    public SongRecord get(SongKey k);
    public void put(SongRecord r) throws PlaylistException;
    public void remove(SongKey k) throws PlaylistException;
    public SongRecord successor(SongKey k);
    public SongRecord predecessor(SongKey k);
    public SongRecord first();
    public SongRecord last();
}
