package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.66D */
/* loaded from: classes4.dex */
public abstract class C66D {
    public static C113785Vk[] A00 = {new C113785Vk("messenger_armadillo_md_security_alerts", new long[]{2, 0, 1}, 1, 1686)};

    public static void A00(PrivacyContext privacyContext, Long l, String str, long j) {
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 3, new Object[]{22, lA0Z, (byte) 0, l, 0, lA0Z, (byte) 1, Long.valueOf(j), 3, lA0Z, (byte) 1, str}, A00);
    }
}
