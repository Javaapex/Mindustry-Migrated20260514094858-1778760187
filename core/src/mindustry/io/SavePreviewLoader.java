package mindustry.io;

import arc.*;
import arc.assets.*;
import arc.assets.loaders.*;
import arc.files.*;

public class SavePreviewLoader extends TextureLoader{

    public SavePreviewLoader(){
        super(Core.files::absolute);
    }

    @Override
    public void loadAsync(AssetManager manager, String fileName, Fi file, TextureParameter parameter) {
        Objects.requireNonNull(parameter, "parameter cannot be null");
        Objects.requireNonNull(fileName, "fileName cannot be null");
        Objects.requireNonNull(manager, "manager cannot be null");
        try{
            super.loadAsync(manager, fileName, file.sibling(file.nameWithoutExtension()), parameter);
        }catch(Exception e){
            e.printStackTrace();
            file.sibling(file.nameWithoutExtension()).delete();
        }
    }
}
