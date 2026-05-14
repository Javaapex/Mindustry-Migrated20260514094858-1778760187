package mindustry.ui.dialogs;

import arc.util.*;

public class FullTextDialog extends BaseDialog{

    public FullTextDialog(){
        super("");
        shouldPause = true;
        addCloseButton();
    }

    public void show(String titleText, String text) {
        Objects.requireNonNull(text, "text cannot be null");
        Objects.requireNonNull(titleText, "titleText cannot be null");
        title.setText(titleText);
        cont.clear();
        cont.add(text).grow().wrap().labelAlign(Align.center);

        super.show();
    }

}
