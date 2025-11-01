package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes7.dex */
public final class GBu {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final Integer A00(FbUserSession fbUserSession, Integer num) {
        String str;
        C24750yX.A0I(num, fbUserSession);
        if (!C18N.A1X(C1CO.A03(), 72343278082664227L)) {
            return null;
        }
        int iA03 = AbstractC08010Dg.A01.A03();
        C0M4 c0m4 = this.A00.A00;
        C18N.A0W(c0m4).markerStart(225459654, iA03);
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        switch (num.intValue()) {
            case 0:
                str = "delete";
                break;
            case 1:
                str = "archive";
                break;
            case 2:
                str = "pin";
                break;
            default:
                str = "unpin";
                break;
        }
        quickPerformanceLoggerA0W.markerAnnotate(225459654, iA03, "action", str);
        return Integer.valueOf(iA03);
    }

    public final void A01(FbUserSession fbUserSession, Integer num, boolean z) {
        C24750yX.A0G(fbUserSession, 2);
        if (num == null || !C18N.A1X(C1CO.A03(), 72343278082664227L)) {
            return;
        }
        C273418w.A0C(this.A00).markerEnd(225459654, num.intValue(), z ? (short) 2 : (short) 3);
    }
}
