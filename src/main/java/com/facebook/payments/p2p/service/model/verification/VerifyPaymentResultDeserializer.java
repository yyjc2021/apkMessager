package com.facebook.payments.p2p.service.model.verification;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class VerifyPaymentResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public VerifyPaymentResultDeserializer() {
        this.A00 = VerifyPaymentResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (VerifyPaymentResultDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1782949233:
                        if (str.equals("fallback_uri")) {
                            fbJsonFieldA0B = C18Q.A0A(VerifyPaymentResult.class, "mFallbackUri");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -907689876:
                        if (str.equals("screen")) {
                            fbJsonFieldA0B = C18Q.A0A(VerifyPaymentResult.class, "mScreen");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -43562083:
                        if (str.equals("screen_data")) {
                            fbJsonFieldA0B = C18Q.A0A(VerifyPaymentResult.class, "mScreenData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 270383511:
                        if (str.equals("fallback_msite")) {
                            fbJsonFieldA0B = C18Q.A0A(VerifyPaymentResult.class, "mFallbackMSite");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
