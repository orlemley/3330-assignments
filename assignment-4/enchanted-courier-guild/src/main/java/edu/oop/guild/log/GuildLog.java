package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class GuildLog {
    private static final GuildLog guildLog = new GuildLog();

    private final ArrayList<String> entries = new ArrayList<>();

    private GuildLog() {
    }

    public static GuildLog getInstance() {
        return guildLog;
    }

    public void record(String string) {
        Objects.requireNonNull(string);
        entries.add(string);
    }

    public List<String> entries() {
        return List.copyOf(entries);
    }

    public int size() {
        return entries.size();
    }

    public void clear() {
        entries.clear();
    }
}
