import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        var factory = new OrderSourceFactory();

        var files = List.of(
                Path.of("discount_day.txt"),
                Path.of("discount_day")
        );

        var allOrders = new ArrayList<Order>();
        for (var file : files) {
            var source = factory.create(file);
            allOrders.addAll(source.readOrders(file));
        }

        var policy = new DiscountPolicy(
                new BigDecimal("0.50"),
                new BigDecimal("0.05"));
        var pricePerKg = new BigDecimal("10");

        var processor = new OrderProcessor(policy, pricePerKg);
        var summary = processor.process(allOrders);

        new ResultWriter().write(Path.of("result.txt"), summary);
    }
}
