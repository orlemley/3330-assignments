package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import java.util.Objects;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    private static final int BASE_FEE = 15;
    private static final int RATE_PER_KG = 2;
    private static final int RATE_PER_LEAGUE = 3;
    private static final int FOOD_HANDLING_FEE = 3;
    private static final int POTION_HANDLING_FEE = 8;
    private static final int ARTIFACT_HANDLING_FEE = 20;

    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request);
        int handlingFee = switch (request.getPackageType()) {
            case FOOD -> FOOD_HANDLING_FEE;
            case POTION -> POTION_HANDLING_FEE;
            case ARTIFACT -> ARTIFACT_HANDLING_FEE;
        };
        return BASE_FEE
                + request.getWeightKg() * RATE_PER_KG
                + request.getDistanceLeagues() * RATE_PER_LEAGUE
                + handlingFee;
    }
}
