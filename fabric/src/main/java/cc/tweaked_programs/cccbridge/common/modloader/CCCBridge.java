package cc.tweaked_programs.cccbridge.common.modloader;

import cc.tweaked_programs.cccbridge.common.CCCRegistries;
import cc.tweaked_programs.cccbridge.common.create.display.SourceBlockDisplaySource;
import cc.tweaked_programs.cccbridge.common.create.display.TargetBlockDisplayTarget;
import cc.tweaked_programs.cccbridge.common.minecraft.blockEntity.PeripheralBlockEntity;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.api.behaviour.display.DisplayTarget;
import dan200.computercraft.api.peripheral.PeripheralLookup;
import net.fabricmc.api.ModInitializer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CCCBridge implements ModInitializer {
    public static final String MOD_ID = "cccbridge";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // Minecraft stuff
        CCCRegistries.register();

        // Create stuff
        DisplaySource.BY_BLOCK_ENTITY.register(
            (BlockEntityType<? extends BlockEntity>) CCCRegistries.SOURCE_BLOCK_ENTITY.get(),
            java.util.List.of(new SourceBlockDisplaySource())
        );

        DisplayTarget.BY_BLOCK_ENTITY.register(
            (BlockEntityType<? extends BlockEntity>) CCCRegistries.TARGET_BLOCK_ENTITY.get(),
            new TargetBlockDisplayTarget()
        );

        // ComputerCraft stuff
        PeripheralLookup.get().registerFallback((world, pos, state, blockEntity, direction) -> {
            if (blockEntity instanceof PeripheralBlockEntity peripheralBlockEntity)
                return peripheralBlockEntity.getPeripheral(direction);
            return null;
        });
    }
}