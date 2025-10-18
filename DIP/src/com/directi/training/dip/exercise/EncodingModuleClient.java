package com.directi.training.dip.exercise;

import java.io.IOException;

public class EncodingModuleClient
{
    public static void main(String[] args) throws IOException {
        // File-based encoding
        EncodingModule fileEncoder = new EncodingModule(
                new FileReader("DIP/src/com/directi/training/dip/exercise/beforeEncryption.txt"),
                new FileWriter("DIP/src/com/directi/training/dip/exercise/afterEncryption.txt")
        );
        fileEncoder.encode();

        // Network to database encoding
        MyDatabase database = new MyDatabase();
        EncodingModule networkEncoder = new EncodingModule(
                new NetworkReader("http://myfirstappwith.appspot.com/index.html"),
                new DatabaseWriter(database)
        );
        networkEncoder.encode();
    }
}
