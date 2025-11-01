package com.facebook.user.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class InstagramUserDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public InstagramUserDeserializer() {
        this.A00 = InstagramUser.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (InstagramUserDeserializer.class) {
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
                if (iHashCode == -1673916902) {
                    if (str.equals("profilePictureUrl")) {
                        fbJsonFieldA0B = C18Q.A0A(InstagramUser.class, "profilePictureUrl");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -1103293288) {
                    if (iHashCode == -266666762 && str.equals("userName")) {
                        fbJsonFieldA0B = C18Q.A0A(InstagramUser.class, "userName");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("instagramUserId")) {
                        fbJsonFieldA0B = C18Q.A0A(InstagramUser.class, "instagramUserId");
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
