package com.facebook.payments.paymentmethods.cardform;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class CardFormAnalyticsParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CardFormAnalyticsParamsDeserializer() {
        this.A00 = CardFormAnalyticsParams.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CardFormAnalyticsParamsDeserializer.class) {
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
                if (iHashCode != -1234173781) {
                    if (iHashCode == 658759269 && str.equals("payments_logging_session_data")) {
                        fbJsonFieldA0B = C18Q.A0A(CardFormAnalyticsParams.class, "paymentsLoggingSessionData");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("payments_flow_step")) {
                        fbJsonFieldA0B = C18Q.A0A(CardFormAnalyticsParams.class, "paymentsFlowStep");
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
