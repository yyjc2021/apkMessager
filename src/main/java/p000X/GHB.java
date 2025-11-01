package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class GHB {
    public static C113785Vk[] A00 = AbstractC22357AkI.A1b("message_sends_client", new long[]{0, 1, 27, 26, 2, 31, 23, 3, 35, 25, 4, 30, 24, 6, 7, 8, 28, 9, 18, 19, 29, 10, 11, 12, 36, 13, 21, 34, 14, 15, 16, 33, 17, 20, 22, 32}, 1412);

    public static void A00(PrivacyContext privacyContext, Boolean bool, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, String str, String str2, List list, long j, long j2, long j3) {
        Object[] objArr = new Object[144];
        Long lA0Z = C18O.A0Z();
        Integer numA11 = AbstractC165607oQ.A11();
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        Integer numA0m = ECG.A0m();
        System.arraycopy(new Object[]{8, lA0Z, (byte) 0, list, 0, lA0Z, (byte) 1, lValueOf, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, 0, lA0Z, (byte) 1, lValueOf2, numA11, lA0Z, (byte) 0, null, 5, lA0Z, (byte) 0}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{null, numA0m, lA0Z, (byte) 0, l, 24, lA0Z, (byte) 0, null, 9, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, numA11, lA0Z}, 0, objArr, 27, 27);
        System.arraycopy(new Object[]{(byte) 0, null, numA11, lA0Z, (byte) 0, null, numA0m, lA0Z, (byte) 0, l2, numA0m, lA0Z, (byte) 0, null, 24, lA0Z, (byte) 0, bool, 5, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, str, numA11}, 0, objArr, 54, 27);
        System.arraycopy(new Object[]{lA0Z, (byte) 0, null, 0, lA0Z, (byte) 1, Long.valueOf(j3), numA0m, lA0Z, (byte) 0, l3, numA0m, lA0Z, (byte) 0, l4, numA0m, lA0Z, (byte) 0, l5, numA0m, lA0Z, (byte) 0, l6, numA11, lA0Z, (byte) 0, null}, 0, objArr, 81, 27);
        System.arraycopy(new Object[]{numA0m, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, str2, 5, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, null, numA0m, lA0Z, (byte) 0, l7, numA11, lA0Z, (byte) 0}, 0, objArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new Object[]{null, numA0m, lA0Z, (byte) 0, l8, numA0m, lA0Z, (byte) 0, null}, 0, objArr, 135, 9);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 36, objArr, A00);
    }
}
