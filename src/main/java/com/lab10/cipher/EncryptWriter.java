package com.lab10.cipher;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

// шифрує символи під час запису: код символу + код ключа
public class EncryptWriter extends FilterWriter {

    private char key;

    public EncryptWriter(Writer out, char key) {
        super(out);
        this.key = key;
    }

    public static char encrypt(char c, char key) {
        return (char) (c + key);
    }

    @Override
    public void write(int c) throws IOException {
        super.write(encrypt((char) c, key));
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        for (int i = off; i < off + len; i++) {
            write(cbuf[i]);
        }
    }

    @Override
    public void write(String str, int off, int len) throws IOException {
        for (int i = off; i < off + len; i++) {
            write(str.charAt(i));
        }
    }
}
