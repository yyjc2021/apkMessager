package com.facebook.ipc.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class FacebookProfileDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FacebookProfileDeserializer() {
        this.A00 = FacebookProfile.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FacebookProfileDeserializer.class) {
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
                if (iHashCode == 3355) {
                    if (AbstractC44810L6p.A1V(str)) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookProfile.class, "mId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode == 3373707) {
                    if (str.equals("name")) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookProfile.class, "mDisplayName");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3575610) {
                    if (iHashCode == 1214494066 && str.equals("pic_square")) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookProfile.class, "mImageUrl");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("type")) {
                        fbJsonFieldA0B = C18Q.A0A(FacebookProfile.class, "mTypeString");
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
