import java.math.BigDecimal;


public class DiscountPolicy {

  
  private final BigDecimal startDiscount;
  
    private final BigDecimal step;
  

    public DiscountPolicy(BigDecimal startDiscount, BigDecimal step) {
      
        this.startDiscount = startDiscount;
      
        this.step = step;
      
    
    }

    public BigDecimal discountFor(int index) {
      
        var discount = startDiscount.subtract(
          
                step.multiply(BigDecimal.valueOf(index)));
      

        if (discount.signum() < 0) {
          
            return BigDecimal.ZERO;
          
        
        }

        return discount;
      
    }
}
