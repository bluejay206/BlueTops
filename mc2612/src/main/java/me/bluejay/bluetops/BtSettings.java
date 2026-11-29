package me.bluejay.bluetops;

/**
 * Runtime settings for BlueTops. Held in memory; not persisted yet.
 */
public final class BtSettings {
    /** When true, the V key also adds a BlueTops node at the player. Off by default
     *  so LevelHeaded shot saves do not pollute the point list. */
    private static boolean addNodeOnShot = false;

    private BtSettings() {}

    public static boolean addNodeOnShot() { return addNodeOnShot; }

    public static void setAddNodeOnShot(boolean value) { addNodeOnShot = value; }

    public static void toggleAddNodeOnShot() { addNodeOnShot = !addNodeOnShot; }
}
