package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC178448aC {
    public static final int A00(C181488gO c181488gO) {
        Message message = c181488gO.A03;
        if (message.A04() != C2A9.A0A) {
            return 0;
        }
        C5QL c5ql = message.A08().A02;
        if (c5ql == C5QL.P2P_PAYMENT_RISK_FAILURE) {
            return 2;
        }
        if (c5ql == C5QL.HTTP_4XX_ERROR) {
            return 1;
        }
        return c5ql.shouldNotBeRetried ? 3 : 4;
    }

    public static final boolean A01(C181488gO c181488gO) {
        return (A00(c181488gO) == 0 || A00(c181488gO) == 2) ? false : true;
    }
}
