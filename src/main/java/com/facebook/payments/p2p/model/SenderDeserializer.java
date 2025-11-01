package com.facebook.payments.p2p.model;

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
public class SenderDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SenderDeserializer() {
        this.A00 = Sender.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SenderDeserializer.class) {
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
                if (iHashCode == -401406676) {
                    if (str.equals("is_messenger_user")) {
                        fbJsonFieldA0B = C18Q.A0A(Sender.class, "mIsMessengerUser");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode == 3355) {
                    if (AbstractC44810L6p.A1V(str)) {
                        fbJsonFieldA0B = C18Q.A0A(Sender.class, "mId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 3373707) {
                    if (iHashCode == 1825628877 && str.equals("thumbnail_res")) {
                        fbJsonFieldA0B = C18Q.A0A(Sender.class, "mThumbnailResId");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("name")) {
                        fbJsonFieldA0B = C18Q.A0A(Sender.class, "mName");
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
