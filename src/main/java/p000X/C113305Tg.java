package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* renamed from: X.5Tg */
/* loaded from: classes4.dex */
public final class C113305Tg {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    public static final String[] A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        long j;
        int iA0U = C24750yX.A0U(fbUserSession, threadKey);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!threadKey.A12()) {
            j = (threadKey.A11() && C18N.A1X(interfaceC90164IoA08, 36314927742657630L)) ? 36877877694235476L : 36877877694038867L;
            return new String[iA0U];
        }
        String strBGD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).BGD(j);
        if (strBGD != null && !AbstractC18130li.A0Q(strBGD)) {
            String strA0Y = AbstractC18140lj.A0Y(strBGD, "\"", "");
            if (!AbstractC18130li.A0Q(strA0Y)) {
                return AbstractC93764aE.A1M(strA0Y, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, iA0U);
            }
        }
        return new String[iA0U];
    }
}
