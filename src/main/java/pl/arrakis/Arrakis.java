package pl.arrakis;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Arrakis.ID)
public class Arrakis {
    public static final String ID = "arrakis";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, ID);
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);

    public static final RegistryObject<Item> SPICE = ITEMS.register("spice", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MELANGE = ITEMS.register("melange", () -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(3).saturationMod(0.6f).alwaysEat()
                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 1), 1.0f)
                    .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0), 1.0f)
                    .build())));

    public static final RegistryObject<Block> THUMPER = BLOCKS.register("thumper",
            () -> new ThumperBlock(BlockBehaviour.Properties.of().strength(1.5f)));

    public static final RegistryObject<Item> THUMPER_ITEM = ITEMS.register("thumper",
            () -> new BlockItem(THUMPER.get(), new Item.Properties()));

    public static final RegistryObject<EntityType<Sandworm>> SANDWORM = ENTITIES.register("sandworm",
            () -> EntityType.Builder.<Sandworm>of(Sandworm::new, MobCategory.MONSTER)
                    .sized(4.5f, 5.0f)
                    .clientTrackingRange(10)
                    .build("sandworm"));

    public Arrakis() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ENTITIES.register(bus);
        bus.addListener(this::attributes);
        bus.addListener(this::creativeTab);
        MinecraftForge.EVENT_BUS.addListener(this::onBreak);
    }

    private void attributes(EntityAttributeCreationEvent event) {
        event.put(SANDWORM.get(), Ravager.createAttributes()
                .add(Attributes.MAX_HEALTH, 300.0)
                .add(Attributes.ATTACK_DAMAGE, 20.0)
                .build());
    }

    private void creativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(SPICE);
            event.accept(MELANGE);
            event.accept(THUMPER_ITEM);
        }
    }

    private void onBreak(BlockEvent.BreakEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level) || event.getPlayer().isCreative()) return;
        BlockPos pos = event.getPos();
        if (event.getState().is(Blocks.SAND) && level.getBiome(pos).is(Biomes.DESERT)
                && level.random.nextFloat() < 0.08f) {
            Block.popResource(level, pos, new ItemStack(SPICE.get()));
        }
    }
}
