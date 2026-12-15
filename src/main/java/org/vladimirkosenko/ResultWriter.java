import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Map;

public class ResultWriter {

    public void write(Path file, Map<String, BigDecimal> summary) throws IOException {
        var lines = new ArrayList<String>();

        for (var entry : summary.entrySet()) {
            var value = entry.getValue().setScale(2, RoundingMode.HALF_UP);
            lines.add(entry.getKey() + " - " + value);
        }

        Files.write(file, lines, StandardCharsets.UTF_8);
      
    }
}
