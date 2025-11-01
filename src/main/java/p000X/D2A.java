package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* loaded from: classes6.dex */
public abstract class D2A {
    public static C113785Vk[] A00 = AbstractC22357AkI.A1b("mwb_safe_browsing_warning_events", new long[]{3, 2, 1, 0}, 1716);

    public static void A00(PrivacyContext privacyContext, String str, long j) {
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 4, new Object[]{numA11, lA0Z, (byte) 0, str, numA11, lA0Z, (byte) 1, "", 0, lA0Z, (byte) 1, Long.valueOf(j), numA11, lA0Z, (byte) 0, "-1"}, A00);
    }
}
