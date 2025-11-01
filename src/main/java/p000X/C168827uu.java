package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.7uu */
/* loaded from: classes5.dex */
public final class C168827uu {
    public final PrivacyContext A00;

    public C168827uu() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "210592065166328");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A00 = privacyContextNewPrivacyContextNative;
    }

    public static final void A00(C168827uu c168827uu, String str, String str2, long j, long j2, long j3, boolean z) {
        PrivacyContext privacyContext = c168827uu.A00;
        Long lA0g = str != null ? AbstractC18180ln.A0g(str) : null;
        Long lValueOf = Long.valueOf(j);
        long j4 = z ? 0L : 1L;
        Object[] objArr = new Object[28];
        Long lA0Z = C18O.A0Z();
        boolean zA1X = C18O.A1X(new Object[]{22, lA0Z, (byte) 0, null, 0, lA0Z, (byte) 1, Long.valueOf(j2), 3, lA0Z, (byte) 0, str2, 0, lA0Z, (byte) 1, Long.valueOf(j3), 22, lA0Z, (byte) 0, lA0g, 22, lA0Z, (byte) 0, lValueOf, 0, lA0Z, (byte) 1}, objArr);
        System.arraycopy(C18N.A1a(j4), zA1X ? 1 : 0, objArr, 27, 1);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, zA1X ? 1 : 0, zA1X, 7, objArr, AbstractC204779nf.A00);
    }
}
