package com.directi.training.dip.exercise;

import java.io.IOException;

public class DatabaseWriter implements Writer{
    private MyDatabase _database;

    public DatabaseWriter(MyDatabase database) {
        _database = database;
    }

    @Override
    public void write(String data) throws IOException {
        _database.write(data);
    }
}
