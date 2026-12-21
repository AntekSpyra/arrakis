package pl.arrakis;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.level.Level;

/** Wersja 0.1: zachowanie i model po pustoszycielu, za to powiekszone. */
public class Sandworm extends Ravager {
    public Sandworm(EntityType<? extends Ravager> type, Level level) {
        super(type, level);
    }
}
