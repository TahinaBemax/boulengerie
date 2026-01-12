package mg.itu.rh.services;

import org.springframework.beans.factory.annotation.Value;

public class MinTotalVente {
    @Value("${commission.min}")
    private static double min;

    public static double getMin() {
        return min;
    }
}
