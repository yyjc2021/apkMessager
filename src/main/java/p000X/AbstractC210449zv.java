package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.9zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210449zv {
    public static C113785Vk[] A00 = {new C113785Vk("ls_marketplace_click", new long[]{2, 6, 4}, 1, 193)};

    public static void A00(PrivacyContext privacyContext, String str, String str2, long j) {
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 3, new Object[]{numA11, lA0Z, (byte) 0, str, 0, lA0Z, (byte) 0, Long.valueOf(j), numA11, lA0Z, (byte) 0, str2}, A00);
    }
}
