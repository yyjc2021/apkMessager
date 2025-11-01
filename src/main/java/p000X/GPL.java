package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GPL {
    public static C113785Vk[] A00 = AbstractC22357AkI.A1b("mwb_ts_education_intervention_interaction", new long[]{9, 11, 10, 2, 6, 0, 8, 12, 1, 7, 4, 3, 5}, 1922);

    public static void A00(PrivacyContext privacyContext, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str, String str2, String str3, String str4, String str5, Map map) {
        Object[] objArr = new Object[52];
        Integer numA0m = ECG.A0m();
        Long lA0Z = C18O.A0Z();
        Integer numA11 = AbstractC165607oQ.A11();
        boolean zA1X = C18O.A1X(new Object[]{numA0m, lA0Z, (byte) 0, l, numA11, lA0Z, (byte) 0, str, numA0m, lA0Z, (byte) 0, l2, numA11, lA0Z, (byte) 0, str2, numA0m, lA0Z, (byte) 0, l3, numA11, lA0Z, (byte) 1, str3, numA0m, lA0Z, (byte) 0}, objArr);
        ECH.A1Y(new Object[]{l4, 21, lA0Z, (byte) 0, map, numA0m, lA0Z, (byte) 0, l5, numA0m, lA0Z, (byte) 0, l6, numA11, lA0Z, (byte) 0, str4, numA11, lA0Z, (byte) 0, str5, numA0m, lA0Z, (byte) 0, l7}, zA1X ? 1 : 0, objArr);
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, zA1X ? 1 : 0, zA1X, 13, objArr, A00);
    }
}
