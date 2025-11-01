package p000X;

import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NDK {
    public PaymentsFlowName A00;
    public ImmutableMap A01;
    public String A02;

    public NDK(PaymentsFlowName paymentsFlowName) {
        this.A00 = paymentsFlowName;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static PaymentsLoggingSessionData A00(PaymentsFlowName paymentsFlowName) {
        return new PaymentsLoggingSessionData(new NDK(paymentsFlowName));
    }
}
