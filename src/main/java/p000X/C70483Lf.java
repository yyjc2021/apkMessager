package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.3Lf */
/* loaded from: classes2.dex */
public final class C70483Lf {
    public static String A00(C59202lr c59202lr) {
        StringBuilder sbA0k;
        String str;
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        C59202lr.A00(fbUserSessionA06, c59202lr);
        int i = c59202lr.A0D;
        if (i == 1) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("GSM_");
            sbA0k.append(c59202lr.A03());
            sbA0k.append("_");
            sbA0k.append(c59202lr.A05());
            sbA0k.append("_");
            C59202lr.A00(fbUserSessionA06, c59202lr);
            sbA0k.append(c59202lr.A0G);
            sbA0k.append("_");
            C59202lr.A00(fbUserSessionA06, c59202lr);
            str = c59202lr.A0F;
        } else {
            if (i != 2) {
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CDMA_");
            sbA0k.append(c59202lr.A04());
            sbA0k.append("_");
            C59202lr.A00(fbUserSessionA06, c59202lr);
            sbA0k.append(c59202lr.A0H);
            sbA0k.append("_");
            C59202lr.A00(fbUserSessionA06, c59202lr);
            str = c59202lr.A0E;
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }

    public static synchronized void A01(QuickPerformanceLogger quickPerformanceLogger, String str, String str2) {
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(11862020);
            quickPerformanceLogger.markerAnnotate(11862020, str, str2);
            quickPerformanceLogger.markerEnd(11862020, (short) 2);
        }
    }
}
