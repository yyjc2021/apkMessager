package com.facebook.quickpromotion.push;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class QuickPromotionRefreshMqttPushHandler_OptionsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public QuickPromotionRefreshMqttPushHandler_OptionsDeserializer() {
        this.A00 = QuickPromotionRefreshMqttPushHandler$Options.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (QuickPromotionRefreshMqttPushHandler_OptionsDeserializer.class) {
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
                if (iHashCode != -511670612) {
                    if (iHashCode == 1571895131 && str.equals("promotion_to_force_on")) {
                        fbJsonFieldA0B = C18Q.A0A(QuickPromotionRefreshMqttPushHandler$Options.class, "promotionToForceOn");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("should_reset_forced_states")) {
                        fbJsonFieldA0B = C18Q.A0A(QuickPromotionRefreshMqttPushHandler$Options.class, "shouldResetForcedStates");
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
