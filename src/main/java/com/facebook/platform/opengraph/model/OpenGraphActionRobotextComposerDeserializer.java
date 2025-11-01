package com.facebook.platform.opengraph.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;
import p000X.ECK;

/* loaded from: classes7.dex */
public class OpenGraphActionRobotextComposerDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public OpenGraphActionRobotextComposerDeserializer() {
        this.A00 = OpenGraphActionRobotextComposer.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (OpenGraphActionRobotextComposerDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode != -1724546052) {
                    if (iHashCode == 507151996 && str.equals("description_tags")) {
                        fbJsonFieldA0B = ECK.A0K(OpenGraphActionRobotextComposer.class, "setDescriptionTags", new Class[]{Map.class});
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("description")) {
                        fbJsonFieldA0B = ECK.A0K(OpenGraphActionRobotextComposer.class, "setDescription", new Class[]{String.class});
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
