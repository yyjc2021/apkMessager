package com.facebook.account.simplerecovery.flashcall.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class FlashCallCliFilterDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FlashCallCliFilterDeserializer() {
        this.A00 = FlashCallCliFilter.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (FlashCallCliFilterDeserializer.class) {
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
                if (iHashCode != -166083721) {
                    if (iHashCode == 463630805 && str.equals("encrypted_phone_number")) {
                        fbJsonFieldA0B = C18Q.A0A(FlashCallCliFilter.class, "mEncryptedPhoneNumber");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("cli_filter")) {
                        fbJsonFieldA0B = C18Q.A0A(FlashCallCliFilter.class, "mCliFilter");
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
