package com.facebook.platform.opengraph.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22355AkG;
import p000X.AnonymousClass001;
import p000X.C18O;

@AutoGenJsonDeserializer
@JsonDeserialize(using = OpenGraphActionRobotextMessageDeserializer.class)
/* loaded from: classes7.dex */
public final class OpenGraphActionRobotextMessage extends OpenGraphActionRobotext {
    public OpenGraphActionRobotextMessage() {
        super(null, AnonymousClass001.A0t());
    }

    @Override // com.facebook.platform.opengraph.model.OpenGraphActionRobotext
    @JsonProperty("robotext")
    public void setRobotext(String str) {
    }

    @JsonProperty("robotext_tags")
    public final void setRobotextTags(Map<String, ? extends List<OpenGraphActionRobotext.Span>> map) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(map, 0);
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            arrayListA0v.add(((List) itA0u.next()).get(0));
        }
        this.A01 = arrayListA0v;
    }
}
