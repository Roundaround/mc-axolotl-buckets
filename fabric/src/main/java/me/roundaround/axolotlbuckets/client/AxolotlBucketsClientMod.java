package me.roundaround.axolotlbuckets.client;

import me.roundaround.allay.api.Entrypoint;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

@Entrypoint(Entrypoint.CLIENT)
public class AxolotlBucketsClientMod implements ClientModInitializer {
  @Override
  public void onInitializeClient() {
    AxolotlBucketsClient.registerItemModelProperties((id, codec) ->
        Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, id, codec));
    AxolotlBucketsClient.initClient();
  }
}
