package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.9zw */
/* loaded from: classes5.dex */
public abstract class AbstractC210459zw {
    public static C113785Vk[] A00 = {new C113785Vk("ls_marketplace_impression", new long[]{2, 3, 4}, 1, 1850)};

    public static void A00(PrivacyContext privacyContext, String str, String str2, long j) {
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 3, new Object[]{numA11, lA0Z, (byte) 0, str, 0, lA0Z, (byte) 0, Long.valueOf(j), numA11, lA0Z, (byte) 0, str2}, A00);
    }
}
