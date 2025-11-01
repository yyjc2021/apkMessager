package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.3JB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JB {
    public final PrivacyContext A00;

    public C3JB() {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A00 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    public final void A00(long j, String str, long j2) {
        PrivacyContext privacyContext = this.A00;
        Long lValueOf = Long.valueOf(j);
        Object[] objArr = new Object[28];
        Long lA0Z = C18O.A0Z();
        boolean zA1X = C18O.A1X(new Object[]{0, lA0Z, (byte) 1, Long.valueOf(j2), 3, lA0Z, (byte) 0, str, 9, lA0Z, (byte) 0, null, 22, lA0Z, (byte) 0, -18L, 3, lA0Z, (byte) 0, null, 22, lA0Z, (byte) 0, 6L, 22, lA0Z, (byte) 0}, objArr);
        System.arraycopy(new Object[]{lValueOf}, zA1X ? 1 : 0, objArr, 27, 1);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, zA1X ? 1 : 0, zA1X, 7, objArr, C3FY.A00);
    }
}
