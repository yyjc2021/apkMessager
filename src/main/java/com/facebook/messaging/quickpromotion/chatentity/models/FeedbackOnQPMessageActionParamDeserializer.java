package com.facebook.messaging.quickpromotion.chatentity.models;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class FeedbackOnQPMessageActionParamDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public FeedbackOnQPMessageActionParamDeserializer() {
        this.A00 = FeedbackOnQPMessageActionParam.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (FeedbackOnQPMessageActionParamDeserializer.class) {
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
                if (iHashCode == 107789115) {
                    if (str.equals("qp_id")) {
                        fbJsonFieldA0A = C18Q.A0A(FeedbackOnQPMessageActionParam.class, "qpId");
                        A00.put(str, fbJsonFieldA0A);
                    }
                    return null;
                }
                if (iHashCode == 1370729227 && str.equals("positive_feedback")) {
                    fbJsonFieldA0A = C18Q.A0A(FeedbackOnQPMessageActionParam.class, "positiveFeedback");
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
