package com.lab10.cipher;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;

// розшифровує символи під час читання: код символу - код ключа
public class DecryptReader extends FilterReader {

    private char key;

    public DecryptReader(Reader in, char key) {
        super(in);
        this.key = key;
    }

    public static char decrypt(char c, char key) {
        return (char) (c - key);
    }

    @Override
    public int read() throws IOException {
        int c = super.read();
        if (c == -1) {
            return -1;
        }
        return decrypt((char) c, key);
    }

    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        int n = super.read(cbuf, off, len);
        for (int i = off; i < off + n; i++) {
            cbuf[i] = decrypt(cbuf[i], key);
        }
        return n;
    }
}
