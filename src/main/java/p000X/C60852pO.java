package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.IllegalFormatException;

/* renamed from: X.2pO */
/* loaded from: classes2.dex */
public final class C60852pO extends AbstractC65192xK {
    public final boolean A01 = true;
    public final C1P1 A00 = new C1P1(30);

    public static final void A00(C60912pV c60912pV, StringBuilder sb) {
        sb.append("modules: [");
        String str = "";
        for (String str2 : c60912pV.A08) {
            sb.append(str);
            sb.append(str2);
            if (!c60912pV.A09.contains(str2)) {
                sb.append("(*)");
            }
            str = InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1;
        }
        sb.append("]");
    }

    public static final void A01(C60852pO c60852pO, StringBuilder sb) {
        try {
            String string = sb.toString();
            C24750yX.A0C(string);
            if (c60852pO.A01) {
                C18960nH.A0E("ActionQueryTaskListener", string);
            }
            C1P1 c1p1 = c60852pO.A00;
            String str = String.format("%d: %s", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis()), string}, 2));
            C24750yX.A0C(str);
            c1p1.A04(str);
        } catch (IllegalFormatException unused) {
            c60852pO.A00.A04("caught exception when enqueueing");
        }
    }
}
