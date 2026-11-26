package nl.example.fishermantrades.mixin;

import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.trading.MerchantOffer;
import nl.example.fishermantrades.OneEmeraldOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Villager.class)
public abstract class VillagerMixin {

    /**
     * The villager recalculates its prices every time a player opens the trade screen.
     * After that, fishermen get all their emerald prices set to exactly 1 emerald.
     * Other professions are not touched.
     */
    @Inject(method = "updateSpecialPrices", at = @At("TAIL"))
    private void fishermantrades$cheapFisherman(Player player, CallbackInfo ci) {
        Villager self = (Villager) (Object) this;
        String profession = self.getVillagerData().profession().getRegisteredName();
        if (!"minecraft:fisherman".equals(profession)) {
            return;
        }
        for (MerchantOffer offer : self.getOffers()) {
            ((OneEmeraldOffer) offer).fishermantrades$makeOneEmerald();
        }
    }
}
