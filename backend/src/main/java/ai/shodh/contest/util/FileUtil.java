package ai.shodh.contest.util;


import java.io.IOException;
import java.nio.file.*;


public class FileUtil {
public static boolean compareCaseWise(String actual, String expected) {
String[] a = actual.split("\\R===CASE===\\R");
String[] e = expected.split("\\R===CASE===\\R");
if (a.length != e.length) return false;
for (int i = 0; i < a.length; i++) {
if (!a[i].trim().equals(e[i].trim())) return false;
}
return true;
}


public static void deleteRecursive(Path path) {
try {
Files.walk(path)
.sorted((p1, p2) -> p2.getNameCount() - p1.getNameCount())
.forEach(p -> {
try { Files.deleteIfExists(p); } catch (IOException ignored) {}
});
} catch (IOException ignored) {}
}
}
