package p000X;

import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mg9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47321Mg9 {
    public static PaymentsLoggingSessionData A00(C7BY c7by, ImmutableMap immutableMap) {
        NDK ndk;
        if (c7by == null) {
            PaymentsFlowName paymentsFlowName = PaymentsFlowName.P2P_SEND_OR_REQUEST;
            ndk = new NDK();
            ndk.A00 = paymentsFlowName;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            PaymentsFlowName paymentsFlowName2 = c7by.A00 == LBI.RECEIVE ? PaymentsFlowName.P2P_RECEIVE : PaymentsFlowName.P2P_SEND_OR_REQUEST;
            ndk = new NDK();
            ndk.A00 = paymentsFlowName2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ndk.A02 = c7by.A04;
        }
        ndk.A01 = immutableMap;
        return new PaymentsLoggingSessionData(ndk);
    }
}
