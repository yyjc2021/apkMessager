package com.facebook.interstitial.api;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.ipc.model.NuxStep;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes11.dex */
public class InterstitialNUXFetchResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public InterstitialNUXFetchResultDeserializer() {
        this.A00 = InterstitialNUXFetchResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (InterstitialNUXFetchResultDeserializer.class) {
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
                if (iHashCode != 109761319) {
                    if (iHashCode == 747380345 && str.equals("extra_data")) {
                        fbJsonFieldA0B = C18Q.A0A(InterstitialNUXFetchResult.class, "extraData");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("steps")) {
                        fbJsonFieldA0B = AbstractC44814L6t.A0E(InterstitialNUXFetchResult.class.getDeclaredField("steps"), NuxStep.class);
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
