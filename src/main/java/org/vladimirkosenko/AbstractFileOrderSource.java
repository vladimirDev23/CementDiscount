import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public abstract class AbstractFileOrderSource implements OrderSource {

    protected abstract String[] splitLine(String line);

    @Override
    public List<Order> readOrders(Path file) throws IOException {
        var result = new ArrayList<Order>();
        var lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        for (var line : lines) {
            if (line.isBlank()) {
                continue;
            }

            var parts = splitLine(line);
            if (parts.length != 3) {
                throw new IOException("Bad line: " + line);
            }

            var time = LocalDateTime.parse(parts[0].trim());
            var company = parts[1].trim();
            var kg = new BigDecimal(parts[2].trim());

            result.add(new Order(time, company, kg));
        }

        return result;
    }
}
