package me.roundaround.axolotlbuckets.forge;

import me.roundaround.axolotlbuckets.client.AxolotlBucketsClient;
import me.roundaround.trove.forge.TroveForge;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.RegisterEvent;

@Mod("axolotlbuckets")
public final class AxolotlBucketsForgeMod {
  public AxolotlBucketsForgeMod(FMLJavaModLoadingContext context) {
    TroveForge.bootstrap(context);

    // ClientRegistries doesn't exist on the dedicated server.
    if (FMLEnvironment.dist.isClient()) {
      RegisterEvent.getBus(context.getModBusGroup()).addListener(event -> event.register(
          ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE,
          helper -> AxolotlBucketsClient.registerItemModelProperties(helper::register)
      ));
    }

    FMLClientSetupEvent.getBus(context.getModBusGroup())
        .addListener(event -> AxolotlBucketsClient.initClient());
  }
}
