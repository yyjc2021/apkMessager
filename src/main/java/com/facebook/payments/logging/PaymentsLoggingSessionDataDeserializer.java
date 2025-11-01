package com.facebook.payments.logging;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PaymentsLoggingSessionDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PaymentsLoggingSessionDataDeserializer() {
        this.A00 = PaymentsLoggingSessionData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PaymentsLoggingSessionDataDeserializer.class) {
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
                    case -1234340758:
                        if (str.equals("payments_flow_name")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(PaymentsLoggingSessionData.class, "paymentsFlowName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -896505829:
                        if (str.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsLoggingSessionData.class, Property.SYMBOL_Z_ORDER_SOURCE);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 665130072:
                        if (str.equals("external_session_id")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsLoggingSessionData.class, "externalSessionId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1661853540:
                        if (str.equals("session_id")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsLoggingSessionData.class, "sessionId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1985161049:
                        if (str.equals("logging_extra_data")) {
                            fbJsonFieldA0B = C18Q.A0A(PaymentsLoggingSessionData.class, "loggingExtraData");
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
