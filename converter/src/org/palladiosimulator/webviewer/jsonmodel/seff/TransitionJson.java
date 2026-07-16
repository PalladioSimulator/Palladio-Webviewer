package org.palladiosimulator.webviewer.jsonmodel.seff;

import org.palladiosimulator.webviewer.jsonmodel.JsonObject;

import java.util.List;

public class TransitionJson extends JsonObject {
    public String name;
    public List<ActionJson> actions;

    protected TransitionJson(String id, String type, String name, List<ActionJson> actions) {
        super(id, type);
        this.name = name;
        this.actions = actions;
    }

}
