package p000X;

import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.HashSet;

/* renamed from: X.Mg3 */
/* loaded from: classes9.dex */
public abstract class AbstractC47315Mg3 {
    public static FBPayLoggerData A00(PaymentsLoggingSessionData paymentsLoggingSessionData) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String str = paymentsLoggingSessionData.paymentsFlowName.mValue;
        String str2 = paymentsLoggingSessionData.sessionId;
        HashSet hashSetA0e = AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x);
        return new FBPayLoggerData(paymentsLoggingSessionData.externalSessionId, str, str2, paymentsLoggingSessionData.source, hashSetA0e);
    }
}
