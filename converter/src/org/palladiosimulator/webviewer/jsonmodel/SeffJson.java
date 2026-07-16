package org.palladiosimulator.webviewer.jsonmodel;

import java.util.List;
import org.palladiosimulator.webviewer.jsonmodel.seff.ActionJson;

public class SeffJson extends JsonObject {
    public String signature;
    public List<ActionJson> actions;

    public SeffJson(String id, String signature, List<ActionJson> actions) {
        super(id, "Seff");
        this.signature = signature;
        this.actions = actions;
    }

}
