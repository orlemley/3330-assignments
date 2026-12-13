package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import java.util.Objects;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 10;
    private static final int RATE_PER_KG = 1;
    private static final int RATE_PER_LEAGUE = 2;
    private static final int FRAGILE_SURCHARGE = 5;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request);
        int fragileFee = request.isFragile() ? FRAGILE_SURCHARGE : 0;
        return BASE_FEE
                + request.getWeightKg() * RATE_PER_KG
                + request.getDistanceLeagues() * RATE_PER_LEAGUE
                + fragileFee;
    }
}
