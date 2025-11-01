package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* loaded from: classes7.dex */
public abstract class GHA {
    public static C113785Vk[] A00 = AbstractC22357AkI.A1b("dma_msplit_events", new long[]{1, 0, 2, 3, 4}, 2171);

    public static void A00(PrivacyContext privacyContext, Long l, String str) {
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 5, new Object[]{numA11, lA0Z, (byte) 1, "event", numA11, lA0Z, (byte) 0, "msplit_fallback", numA11, lA0Z, (byte) 1, str, ECG.A0m(), lA0Z, (byte) 0, l, numA11, lA0Z, (byte) 0, null}, A00);
    }
}
