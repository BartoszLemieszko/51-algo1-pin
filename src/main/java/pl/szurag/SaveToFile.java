package pl.szurag;

public class SaveToFile {
    public static void saveToFile(String code) {
        String fileName = "code.txt";
        try (java.io.FileWriter writer = new java.io.FileWriter(fileName)) {
            writer.write(code);
            System.out.println("Code saved to " + fileName);
        } catch (java.io.IOException e) {
            System.out.println("An error occurred while saving the code to file.");
        }
    }
}
