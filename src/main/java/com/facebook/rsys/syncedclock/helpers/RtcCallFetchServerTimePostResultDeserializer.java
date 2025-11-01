package com.facebook.rsys.syncedclock.helpers;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class RtcCallFetchServerTimePostResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public RtcCallFetchServerTimePostResultDeserializer() {
        this.A00 = RtcCallFetchServerTimePostResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (RtcCallFetchServerTimePostResultDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                int iHashCode = str.hashCode();
                if (iHashCode == -726291800) {
                    if (str.equals("request_time_ms")) {
                        fbJsonFieldA0A = C18Q.A0A(RtcCallFetchServerTimePostResult.class, "requestTimeMs");
                        A00.put(str, fbJsonFieldA0A);
                    }
                    return null;
                }
                if (iHashCode == 1123200996) {
                    if (str.equals("client_time_ms")) {
                        fbJsonFieldA0A = C18Q.A0A(RtcCallFetchServerTimePostResult.class, "clientTimeMs");
                        A00.put(str, fbJsonFieldA0A);
                    }
                    return null;
                }
                if (iHashCode == 1149956956 && str.equals("server_time_ms")) {
                    fbJsonFieldA0A = C18Q.A0A(RtcCallFetchServerTimePostResult.class, "serverTimeMs");
                    A00.put(str, fbJsonFieldA0A);
                }
                return null;
                return fbJsonFieldA0A;
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
