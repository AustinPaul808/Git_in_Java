import java.nio.charset.StandardCharsets;
import java.util.zip.Deflater;
import java.io.ByteArrayOutputStream;
import java.util.zip.Inflater;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
public class ObjectStorage {
    public static byte[] buildObject(String type, byte[] content) {
        String header = type + " " + content.length + "\0";
        byte[] headerBytes = header.getBytes(StandardCharsets.UTF_8);
        byte[] objectBytes = new byte[headerBytes.length + content.length];
        System.arraycopy(headerBytes, 0, objectBytes, 0, headerBytes.length);
        System.arraycopy(content, 0, objectBytes, headerBytes.length, content.length);
        return objectBytes;
    }
    public static byte[] compressObject(byte[] objectBytes) {
        Deflater deflater = new Deflater();
        try{
            deflater.setInput(objectBytes);
            deflater.finish();
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream(objectBytes.length);
            byte[] buffer = new byte[1024];
            while (!deflater.finished()) {
                int count = deflater.deflate(buffer);
                outputStream.write(buffer, 0, count);
            }
            return outputStream.toByteArray();

        } finally {
            deflater.end();
        }
    }
    public static byte[] decompressObject(byte[] compressedBytes) {
        Inflater inflater = new Inflater();
        try{
            inflater.setInput(compressedBytes);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream(compressedBytes.length);
            byte[] buffer = new byte[1024];
            while (!inflater.finished()) {
                int count = inflater.inflate(buffer);
                if (count == 0 && (inflater.needsInput() || inflater.needsDictionary())) {
                     throw new DataFormatException("Incomplete or invalid compressed data");
                }
                outputStream.write(buffer, 0, count);
            }
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to decompress object", e);
        } finally {
            inflater.end();
        }
    }
    public static void storeObject(Path path, String hash, byte[] object) throws IOException {
        Path objectPath = path.resolve(".mygit/objects").resolve(hash.substring(0,2));
        if (!Files.exists(objectPath)) {
            Files.createDirectories(objectPath);
        }
        Path objectFilePath = objectPath.resolve(hash.substring(2));
        if (!Files.exists(objectFilePath)) {
            Files.write(objectFilePath, object);
            
        }
        

    }
    public static byte[] readObject(Path path, String hash)throws IOException {
        Path objectPath = path.resolve(".mygit/objects").resolve(hash.substring(0,2)).resolve(hash.substring(2));
        if (!Files.exists(objectPath)) {
            throw new IOException("Object not found: " + hash);
        }
        byte[] compressedObject = Files.readAllBytes(objectPath);

        return decompressObject(compressedObject);
    }
    public static void main(String[] args) throws IOException {
        String content = "Hello World";
        byte[] object = ObjectStorage.buildObject(
        "blob",
        content.getBytes(StandardCharsets.UTF_8)
        );
    String hash = HashUtils.SHA1(object);
    System.out.println("Object hash: " + hash);
    byte[] compressed = compressObject(object);
    ObjectStorage.storeObject(Path.of("/home/austin2007/Documents/Git_in_Java"), hash, compressed);
    }

}
