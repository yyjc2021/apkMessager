package com.facebook.payments.picker.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class PickerScreenAnalyticsParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PickerScreenAnalyticsParamsDeserializer() {
        this.A00 = PickerScreenAnalyticsParams.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PickerScreenAnalyticsParamsDeserializer.class) {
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
                if (iHashCode == -1234173781) {
                    if (str.equals("payments_flow_step")) {
                        fbJsonFieldA0B = C18Q.A0A(PickerScreenAnalyticsParams.class, "paymentsFlowStep");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != -1059891784) {
                    if (iHashCode == 658759269 && str.equals("payments_logging_session_data")) {
                        fbJsonFieldA0B = C18Q.A0A(PickerScreenAnalyticsParams.class, "paymentsLoggingSessionData");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("trigger")) {
                        fbJsonFieldA0B = C18Q.A0A(PickerScreenAnalyticsParams.class, "trigger");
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
