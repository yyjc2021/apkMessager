package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.JmF */
/* loaded from: classes8.dex */
public final class C41710JmF {
    public final C273418w A00;
    public final PrivacyContext A01;

    public C41710JmF() {
        PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
        PrivacyContext privacyContext = C3FN.A00;
        C24750yX.A0C(privacyContext);
        this.A01 = privacyContext;
        this.A00 = C273318u.A00(69530);
    }

    public static final long A00(CKJ ckj) {
        int iOrdinal = ckj.ordinal();
        if (iOrdinal == 4) {
            return 1L;
        }
        if (iOrdinal == 3) {
            return 3L;
        }
        if (iOrdinal == 2) {
            return 13L;
        }
        if (iOrdinal != 0) {
            return iOrdinal != 5 ? -1L : 5L;
        }
        return 0L;
    }

    public void A01() {
        PrivacyContext privacyContext = this.A01;
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 2, new Object[]{numA11, lA0Z, (byte) 1, "save_sticker", 22, lA0Z, (byte) 0, null}, JJC.A00);
    }

    public void A02() {
        PrivacyContext privacyContext = this.A01;
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 2, new Object[]{numA11, lA0Z, (byte) 1, "unsave_sticker", 22, lA0Z, (byte) 0, null}, JJD.A00);
    }
}
