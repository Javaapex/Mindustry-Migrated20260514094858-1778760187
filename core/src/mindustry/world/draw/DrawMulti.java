package mindustry.world.draw;

import arc.graphics.g2d.*;
import arc.struct.*;
import arc.util.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.world.*;

/** combined several DrawBlocks into one */
public class DrawMulti extends DrawBlock{
    public DrawBlock[] drawers = {};

    public DrawMulti(){
    }

    public DrawMulti(DrawBlock... drawers){
        this.drawers = drawers;
    }

    public DrawMulti(Seq<DrawBlock> drawers){
        this.drawers = drawers.toArray(DrawBlock.class);
    }

    @Override
    public void getRegionsToOutline(Block block, Seq<TextureRegion> out) {
        Objects.requireNonNull(out, "out cannot be null");
        Objects.requireNonNull(block, "block cannot be null");
        for(var draw : drawers){
            draw.getRegionsToOutline(block, out);
        }
    }

    @Override
    public void draw(Building build) {
        Objects.requireNonNull(build, "build cannot be null");
        for(var draw : drawers){
            draw.draw(build);
        }
    }

    @Override
    public void drawPlan(Block block, BuildPlan plan, Eachable<BuildPlan> list) {
        Objects.requireNonNull(list, "list cannot be null");
        Objects.requireNonNull(plan, "plan cannot be null");
        for(var draw : drawers){
            draw.drawPlan(block, plan, list);
        }
    }

    @Override
    public void drawLight(Building build){
        for(var draw : drawers){
            draw.drawLight(build);
        }
    }

    @Override
    public void load(Block block){
        for(var draw : drawers){
            draw.load(block);
        }
    }

    @Override
    public TextureRegion[] icons(Block block){
        var result = new Seq<TextureRegion>();
        for(var draw : drawers){
            result.addAll(draw.icons(block));
        }
        return result.toArray(TextureRegion.class);
    }
}
