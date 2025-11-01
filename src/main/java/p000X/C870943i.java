package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;

/* renamed from: X.43i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C870943i {
    public final C0SN A00;

    @NeverInline
    public C870943i() {
        String[] strArrSplit = C1CO.A06().BGD(18859759742550320L).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        C0SN c0sn = new C0SN(strArrSplit.length);
        Collections.addAll(c0sn, strArrSplit);
        this.A00 = c0sn;
    }
}
