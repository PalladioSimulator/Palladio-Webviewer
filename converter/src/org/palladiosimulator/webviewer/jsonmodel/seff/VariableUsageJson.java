package org.palladiosimulator.webviewer.jsonmodel.seff;

import org.palladiosimulator.webviewer.jsonmodel.JsonObject;

public class VariableUsageJson extends JsonObject {
    public String referenceName;
    public VariableUsageJson(String id, String referenceName) {
        super(id, "VariableUsage");
        this.referenceName = referenceName;
    }
}
