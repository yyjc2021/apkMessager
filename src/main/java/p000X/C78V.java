package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* renamed from: X.78V, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C78V {
    public static final C0MK A00;

    static {
        C17700kr c17700kr = C17700kr.A00;
        A00 = new C0MK(c17700kr, c17700kr, 0);
    }

    public static final C0MK A00(String str, String str2) {
        List listA0N;
        List listA0N2;
        return (str == null || (listA0N = AbstractC18130li.A0N(str, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0)) == null || listA0N.isEmpty() || str2 == null || (listA0N2 = AbstractC18130li.A0N(str2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0)) == null || listA0N2.isEmpty()) ? A00 : new C0MK(listA0N, listA0N2, Integer.valueOf(Math.min(listA0N.size(), listA0N2.size())));
    }
}
