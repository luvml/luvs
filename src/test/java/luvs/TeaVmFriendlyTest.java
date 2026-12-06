package luvs;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;
import java.util.*;
import org.junit.jupiter.api.Test;

/**
 * luvs runs in TeaVM browser code too. Under TeaVM 0.17, Collectors reaches Class.getEnumConstants (an EnumSet), whose array
 * creation crashes the build when nothing reaches Array.newInstance; String.format adds about 200 KB (java.util.Formatter),
 * and split, matches and replaceAll bring the regex engine. The main sources use none of them.
 */
class TeaVmFriendlyTest {
    static final List<String> HEAVY = List.of("Collectors.", "String.format(", ".formatted(", ".split(", ".matches(", ".replaceAll(", ".replaceFirst(", "Pattern.");

    @Test
    void mainSourcesAvoidWhatTeaVmCannotAffordOrBuild() throws Exception {
        var found = new ArrayList<String>();
        try (var files = Files.walk(Path.of("src/main/java"))) {
            for (var file : files.filter(f -> f.toString().endsWith(".java")).toList()) {
                var lines = Files.readAllLines(file);
                for (var i = 0; i < lines.size(); i++) {
                    var code = lines.get(i).trim();
                    if (code.startsWith("*") || code.startsWith("/*") || code.startsWith("//")) continue;
                    for (var heavy : HEAVY) if (code.contains(heavy)) found.add(file.getFileName() + ":" + (i + 1) + " " + heavy);
                }
            }
        }
        assertEquals(List.of(), found);
    }
}
