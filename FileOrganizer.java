import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

public class FileOrganizer {

   private static final Map<String, String> EXTENSION_MAP = new HashMap<>();

    static {
        EXTENSION_MAP.put("jpg", "Images");
        EXTENSION_MAP.put("jpeg", "Images");
        EXTENSION_MAP.put("png", "Images");
        EXTENSION_MAP.put("pdf", "Documents");
        EXTENSION_MAP.put("docx", "Documents");
        EXTENSION_MAP.put("txt", "Documents");
        EXTENSION_MAP.put("zip", "Archives");
        EXTENSION_MAP.put("rar", "Archives");
        EXTENSION_MAP.put("mp4", "Video");
    }

    public static void main(String[] args) {
        Path directory = Paths.get(System.getProperty("user.home"), "Downloads");

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory)) {
            for (Path file : stream) {
                if (!Files.isDirectory(file)) {
                    sortFile(file);
                }
            }
            System.out.println("Сортировка завершена");
        } catch (IOException e) {
            System.err.println("Ошибка при чтении папки: " + e.getMessage());
        }
    }

    private static void sortFile(Path file) throws IOException {
        String fileName = file.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex > 0) {
            String extension = fileName.substring(dotIndex + 1).toLowerCase();
            String folderName = EXTENSION_MAP.getOrDefault(extension, "Others");

            Path targetDir = file.getParent().resolve(folderName);

            if (Files.notExists(targetDir)) {
                Files.createDirectory(targetDir);
            }

            Files.move(file, targetDir.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Перемещен: " + fileName + " -> " + folderName);
        }
    }
}