package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Set;

/* renamed from: X.5y1 */
/* loaded from: classes4.dex */
public final class C5y1 {
    public Set A00;
    public final Context A01 = FbInjector.A00();
    public final C86203zr A03 = (C86203zr) C272118f.A01(68736);
    public final C273418w A02 = C273518x.A00(68117);

    public static final boolean A00(C5y1 c5y1, EnumC83273tb enumC83273tb) {
        if (enumC83273tb != null) {
            Set setA0x = c5y1.A00;
            if (setA0x == null) {
                C273418w.A0G(c5y1.A02);
                setA0x = AbstractC12100Xa.A0x(C18O.A0w(C18O.A0k(C1CO.A03(), 72904183632429404L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
                c5y1.A00 = setA0x;
            }
            if (setA0x == null || !setA0x.contains(enumC83273tb.stringValue)) {
                return true;
            }
        }
        return false;
    }
}
