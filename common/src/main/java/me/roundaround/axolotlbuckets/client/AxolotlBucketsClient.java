package me.roundaround.axolotlbuckets.client;

import com.mojang.serialization.MapCodec;
import me.roundaround.axolotlbuckets.client.render.item.property.BabyProperty;
import me.roundaround.axolotlbuckets.generated.Constants;
import me.roundaround.trove.resource.BuiltinResourcePack;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.function.BiConsumer;

public final class AxolotlBucketsClient {
  public static final String RESOURCE_PACK_ID = "axolotl-buckets-small";

  private AxolotlBucketsClient() {}

  public static void registerItemModelProperties(
      BiConsumer<Identifier, MapCodec<? extends ConditionalItemModelProperty>> registrar
  ) {
    registrar.accept(BabyProperty.ID, BabyProperty.MAP_CODEC);
  }

  public static void initClient() {
    BuiltinResourcePack.register(
        Constants.MOD_ID,
        RESOURCE_PACK_ID,
        Component.translatable("axolotlbuckets.resource.smaller"));
  }
}
