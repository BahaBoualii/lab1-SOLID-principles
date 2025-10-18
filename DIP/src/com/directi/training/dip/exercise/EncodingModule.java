package com.directi.training.dip.exercise;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Base64;

public class EncodingModule
{
    private Reader _reader;
    private Writer _writer;

    public EncodingModule(Reader reader, Writer writer) {
        _reader = reader;
        _writer = writer;
    }

    public void encode() throws IOException {
        String data = _reader.read();
        String encodedData = Base64.getEncoder().encodeToString(data.getBytes());
        _writer.write(encodedData);
    }
}

