package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ana */
/* loaded from: classes6.dex */
public abstract class AbstractC22555Ana {
    public static C113785Vk[] A00 = AbstractC22357AkI.A1b("messenger_memories_consumer", new long[]{3, 6, 7, 5, 11, 0, 4, 2, 8, 9, 10, 1}, 1918);

    public static void A00(PrivacyContext privacyContext, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, String str, String str2, String str3, String str4, long j, long j2) {
        Object[] objArr = new Object[48];
        Integer numA11 = AbstractC165607oQ.A11();
        Long lA0Z = C18O.A0Z();
        boolean zA1X = C18O.A1X(new Object[]{numA11, lA0Z, (byte) 0, str, numA11, lA0Z, (byte) 0, str2, 22, lA0Z, (byte) 0, l, 0, lA0Z, (byte) 1, Long.valueOf(j), 22, lA0Z, (byte) 0, l2, 0, lA0Z, (byte) 1, Long.valueOf(j2), numA11, lA0Z, (byte) 0}, objArr);
        System.arraycopy(new Object[]{str3, 22, lA0Z, (byte) 0, l3, numA11, lA0Z, (byte) 0, str4, 22, lA0Z, (byte) 0, l4, 22, lA0Z, (byte) 0, l5, 22, lA0Z, (byte) 0, l6}, zA1X ? 1 : 0, objArr, 27, 21);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, zA1X ? 1 : 0, zA1X, 12, objArr, A00);
    }

    public static void A01(PrivacyContext privacyContext, Long l, Long l2, String str, String str2, long j, long j2) {
        A00(privacyContext, null, l, null, l2, 3L, 0L, null, null, str, str2, j, j2);
    }

    @NeverInline
    public static void A02(PrivacyContext privacyContext, Long l, String str, long j, long j2) {
        A00(privacyContext, null, null, null, null, l, C18O.A0Z(), null, null, str, null, j, j2);
    }
}
