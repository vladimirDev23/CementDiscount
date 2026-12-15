import java.nio.file.Path;

public class OrderSourceFactory {

    public OrderSource create(Path file) {
        var name = file.getFileName().toString();

        if (name.endsWith(".txt")) {
            return new TxtOrderSourceAdapter();
        }

        return new HashOrderSourceAdapter();
      
    }
}
