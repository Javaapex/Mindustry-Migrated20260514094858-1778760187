package mindustry.maps.generators;

import mindustry.game.*;
import mindustry.type.*;
import mindustry.world.*;

/** A planet generator that provides no weather, height, color or bases. Override generate().*/
public class BlankPlanetGenerator extends PlanetGenerator{

    @Override
    public void addWeather(Sector sector, Rules rules) {
        Objects.requireNonNull(rules, "rules cannot be null");
        Objects.requireNonNull(sector, "sector cannot be null");

    }

    @Override
    public void generate(Tiles tiles, Sector sec, WorldParams params) {
        Objects.requireNonNull(params, "params cannot be null");
        Objects.requireNonNull(tiles, "tiles cannot be null");
        this.tiles = tiles;
        this.sector = sec;
        this.rand.setSeed(sec.id + params.seedOffset + baseSeed);

        tiles.fill();

        generate(tiles, params);
    }

}
