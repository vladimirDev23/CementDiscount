import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderProcessor {
  

    private final DiscountPolicy policy;
    private final BigDecimal pricePerKg;

    public OrderProcessor(DiscountPolicy policy, BigDecimal pricePerKg) {
        this.policy = policy;
        this.pricePerKg = pricePerKg;
    }

    public Map<String, BigDecimal> process(List<Order> orders) {
        var sorted = new ArrayList<>(orders);
        sorted.sort(Comparator.comparing(Order::getTime));

        var summary = new LinkedHashMap<String, BigDecimal>();

        for (var i = 0; i < sorted.size(); i++) {
            var order = sorted.get(i);
            var discount = policy.discountFor(i);
            var multiplier = BigDecimal.ONE.subtract(discount);

            var cost = order.getKg()
                    .multiply(pricePerKg)
                    .multiply(multiplier);

            summary.merge(order.getCompany(), cost, BigDecimal::add);
        }

        return summary;
    }
}
