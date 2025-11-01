package com.facebook.payments.p2p.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class PaymentTransactionEdgeNodeDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PaymentTransactionEdgeNodeDeserializer() {
        this.A00 = PaymentTransactionEdgeNode.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PaymentTransactionEdgeNodeDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                if (str.hashCode() == 3386882 && str.equals("node")) {
                    fbJsonFieldA0B = C18Q.A0A(PaymentTransactionEdgeNode.class, "mPaymentTransaction");
                    A00.put(str, fbJsonFieldA0B);
                } else {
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
