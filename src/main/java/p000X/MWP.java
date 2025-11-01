package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes9.dex */
public final class MWP {
    public FbUserSession A00;

    public boolean A00(String str) {
        String strA0v;
        if (str.isEmpty() || (strA0v = C18N.A0v(C1CO.A08(), 36873621383872678L)) == null || strA0v.isEmpty()) {
            return false;
        }
        String[] strArrSplit = strA0v.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        for (String str2 : strArrSplit) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
