package luvs;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import org.junit.jupiter.api.Test;

/**
 * The generated parts of P and V are what TablesGenerator makes from the lists. After editing a list:
 * mvn test -Dtest=GeneratedTablesTest -Dluvs.regenerate=true, then mvn test again (the generator reads the compiled V).
 */
class GeneratedTablesTest {
    @Test
    void generatedFilesMatchTheirLists() throws Exception {
        var regenerate = Boolean.getBoolean("luvs.regenerate");
        for (var file : TablesGenerator.generate().entrySet()) {
            var path = TablesGenerator.SOURCES.resolve(file.getKey() + ".java");
            if (regenerate) Files.writeString(path, file.getValue());
            else assertEquals(file.getValue(), Files.readString(path).replace("\r\n", "\n"),
                path + " differs from its list: run mvn test -Dtest=GeneratedTablesTest -Dluvs.regenerate=true");
        }
    }
}
