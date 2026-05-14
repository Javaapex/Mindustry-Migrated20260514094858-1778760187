package mindustry.world.draw;

import arc.graphics.g2d.*;
import arc.util.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.world.*;

public class DrawDefault extends DrawBlock{

    @Override
    public void draw(Building build) {
        Objects.requireNonNull(build, "build cannot be null");
        Draw.rect(build.block.region, build.x, build.y, build.drawrot());
    }

    @Override
    public void drawPlan(Block block, BuildPlan plan, Eachable<BuildPlan> list) {
        Objects.requireNonNull(list, "list cannot be null");
        Objects.requireNonNull(plan, "plan cannot be null");
        Objects.requireNonNull(block, "block cannot be null");
        block.drawDefaultPlanRegion(plan, list);
    }

    @Override
    public TextureRegion[] icons(Block block){
        return new TextureRegion[]{block.region};
    }
}
