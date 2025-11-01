package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class LD2 {
    public static final String A00() {
        boolean z;
        int[] iArr = {0, 1};
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        do {
            int i2 = iArr[i];
            if (i2 != 0) {
                z = true;
                if (i2 != 1) {
                    throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                }
            } else {
                z = false;
            }
            List listA0C = AbstractC33121bL.A0C(i2);
            if (z && listA0C != null) {
                sbA0k.append(AbstractC10760Rg.A0b(AbstractC12100Xa.A0b("_", "", "", listA0C, null, -1), i2 != 0 ? "FDS" : "XMDS", '_'));
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            i++;
        } while (i < 2);
        if (sbA0k.length() > 0) {
            sbA0k.deleteCharAt(sbA0k.length() - 1);
        }
        return C24750yX.A03(sbA0k);
    }
}
