package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;

/* renamed from: X.SnJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57439SnJ {
    public static final void A00(StringBuilder sb, int i) {
        if (i > 0) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int i2 = 0;
            do {
                arrayListA0u.add("?");
                i2++;
            } while (i2 < i);
            sb.append(C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0u, null));
        }
    }
}
