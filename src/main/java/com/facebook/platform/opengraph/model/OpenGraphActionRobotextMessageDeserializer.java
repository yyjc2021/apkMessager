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
public class OpenGraphActionRobotextMessageDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public OpenGraphActionRobotextMessageDeserializer() {
        this.A00 = OpenGraphActionRobotextMessage.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (OpenGraphActionRobotextMessageDeserializer.class) {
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
                if (iHashCode != -542699657) {
                    if (iHashCode == 971763681 && str.equals("robotext_tags")) {
                        fbJsonFieldA0B = ECK.A0K(OpenGraphActionRobotextMessage.class, "setRobotextTags", new Class[]{Map.class});
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("robotext")) {
                        fbJsonFieldA0B = ECK.A0K(OpenGraphActionRobotextMessage.class, "setRobotext", new Class[]{String.class});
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
