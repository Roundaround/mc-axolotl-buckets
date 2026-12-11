package me.roundaround.axolotlbuckets.neoforge;

import me.roundaround.axolotlbuckets.client.AxolotlBucketsClient;
import me.roundaround.trove.neoforge.TroveNeoForge;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod("axolotlbuckets")
public final class AxolotlBucketsNeoForgeMod {
  public AxolotlBucketsNeoForgeMod(IEventBus modBus, ModContainer container) {
    TroveNeoForge.bootstrap(modBus, container);

    // ClientRegistries doesn't exist on the dedicated server.
    if (FMLEnvironment.getDist() == Dist.CLIENT) {
      modBus.addListener(RegisterEvent.class, event -> event.register(
          ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE,
          helper -> AxolotlBucketsClient.registerItemModelProperties(helper::register)
      ));
    }

    modBus.addListener(FMLClientSetupEvent.class, event -> AxolotlBucketsClient.initClient());
  }
}
