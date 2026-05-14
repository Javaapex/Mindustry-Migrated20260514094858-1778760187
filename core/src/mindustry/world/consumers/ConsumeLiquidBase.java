package mindustry.world.consumers;

import mindustry.type.*;
import mindustry.world.*;

public abstract class ConsumeLiquidBase extends Consume{
    /** amount used per frame */
    public float amount;

    public ConsumeLiquidBase(float amount){
        this.amount = amount;
    }

    public ConsumeLiquidBase(){}

    @Override
    public void apply(Block block) {
        Objects.requireNonNull(block, "block cannot be null");
        block.hasLiquids = true;
    }

    public abstract boolean consumes(Liquid liquid);
}
