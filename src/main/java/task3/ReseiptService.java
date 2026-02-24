package task3;

import java.io.IOException;

public class ReseiptService {

    public void generate(String filePath, String content) {

        try (ReceiptWritter writer = new ReceiptWritter(filePath)) {

            writer.writeLine("RECEIPT");
            writer.writeLine(content);
            writer.writeLine("===============");

        } catch (IOException e) {
            throw new ReceiptGenerationExeption("Failed to generate receipt", e);
        }
    }
}