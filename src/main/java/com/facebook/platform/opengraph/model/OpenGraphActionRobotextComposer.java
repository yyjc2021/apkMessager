package com.facebook.platform.opengraph.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22355AkG;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;

@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public final class OpenGraphActionRobotextComposer extends OpenGraphActionRobotext {
    public OpenGraphActionRobotextComposer() {
        super(null, AnonymousClass001.A0t());
    }

    @JsonProperty("description")
    public final void setDescription(String str) {
        C24750yX.A0G(str, 0);
        setRobotext(str);
    }

    @JsonProperty("description_tags")
    public final void setDescriptionTags(Map<String, ? extends List<OpenGraphActionRobotext.Span>> map) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(map, 0);
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            arrayListA0v.add(((List) itA0u.next()).get(0));
        }
        this.A01 = arrayListA0v;
    }
}
