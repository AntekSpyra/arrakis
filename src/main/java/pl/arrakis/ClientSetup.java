package pl.arrakis;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RavagerRenderer;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Arrakis.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(Arrakis.SANDWORM.get(), BigRenderer::new);
    }

    private static class BigRenderer extends RavagerRenderer {
        BigRenderer(EntityRendererProvider.Context context) {
            super(context);
            this.shadowRadius = 3.0f;
        }

        @Override
        protected void scale(Ravager entity, PoseStack pose, float partialTick) {
            pose.scale(2.5f, 2.5f, 2.5f);
        }
    }
}
