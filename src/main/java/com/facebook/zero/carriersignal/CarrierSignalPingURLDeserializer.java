package com.facebook.zero.carriersignal;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class CarrierSignalPingURLDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CarrierSignalPingURLDeserializer() {
        this.A00 = CarrierSignalPingURL.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CarrierSignalPingURLDeserializer.class) {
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
                if (iHashCode == -546109589) {
                    String strA00 = AbstractC93724aA.A00(327);
                    if (str.equals(strA00)) {
                        fbJsonFieldA0B = C18Q.A0A(CarrierSignalPingURL.class, strA00);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 106079) {
                    if (iHashCode == 116079 && str.equals("url")) {
                        fbJsonFieldA0B = C18Q.A0A(CarrierSignalPingURL.class, "url");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("key")) {
                        fbJsonFieldA0B = C18Q.A0A(CarrierSignalPingURL.class, "key");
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
