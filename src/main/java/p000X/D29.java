package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* loaded from: classes6.dex */
public abstract class D29 {
    public static C113785Vk[] A00 = AbstractC22357AkI.A1b("msgr_privacy_experience_events", new long[]{1, 0, 5, 2, 3, 4}, 2170);

    public static void A00(PrivacyContext privacyContext, String str, String str2, String str3) {
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 6, new Object[]{numA11, lA0Z, (byte) 1, str, numA11, lA0Z, (byte) 1, str2, 21, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 1, str3, 22, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null}, A00);
    }
}
