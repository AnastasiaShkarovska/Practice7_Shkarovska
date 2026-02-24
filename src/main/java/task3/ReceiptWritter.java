package task3;
import java.io.IOException;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class ReceiptWritter implements AutoCloseable {

    private final BufferedWriter writer;

    public ReceiptWritter(String filePath) throws IOException {
        this.writer = new BufferedWriter(new FileWriter(filePath));
        System.out.println("ReceiptWriter opened");
    }

    public void writeLine(String text) throws IOException {
        writer.write(text);
        writer.newLine();
    }

    @Override
    public void close() throws IOException {
        System.out.println("ReceiptWriter closed");
        writer.close();
    }
}