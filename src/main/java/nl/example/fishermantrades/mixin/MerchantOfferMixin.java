package nl.example.fishermantrades.mixin;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import nl.example.fishermantrades.OneEmeraldOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(MerchantOffer.class)
public abstract class MerchantOfferMixin implements OneEmeraldOffer {

    @Shadow @Mutable private ItemCost baseCostA;
    @Shadow @Mutable private float priceMultiplier;
    @Shadow @Mutable private int specialPriceDiff;
    @Shadow @Mutable private int demand;

    @Override
    public void fishermantrades$makeOneEmerald() {
        if (this.baseCostA.item().value() == Items.EMERALD) {
            if (this.baseCostA.count() != 1) {
                this.baseCostA = new ItemCost(Items.EMERALD, 1);
            }
            // No demand surcharge, no reputation discount or surcharge.
            this.priceMultiplier = 0.0F;
            this.demand = 0;
            this.specialPriceDiff = 0;
        }
    }
}
