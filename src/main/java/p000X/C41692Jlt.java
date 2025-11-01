package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.zero.cms.ZeroCmsUtil;

/* renamed from: X.Jlt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41692Jlt {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 mLogger;

    public static void A00(View view, C41692Jlt c41692Jlt, String str) {
        AnonymousClass498 anonymousClass498 = (AnonymousClass498) AbstractC272018e.A05(69207);
        C0M4 c0m4 = c41692Jlt.A02;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C0K4 c0k4 = anonymousClass498.A02;
        int iAtr = fbSharedPreferencesA0Q.Atr(C18N.A0T(c0k4), 0);
        if (iAtr < 1) {
            Integer num = C0RG.A00;
            C41915Jre c41915JreA00 = C41915Jre.A00(view.getContext());
            c41915JreA00.A05(num);
            J6U j6u = c41915JreA00.A00;
            j6u.A07 = str;
            j6u.A0A = true;
            j6u.A03 = new K7O(c41692Jlt, 0);
            view.postDelayed(new RunnableC43049KVx(view, c41692Jlt, c41915JreA00.A02(CallerContext.A0B("DialtoneBannerTooltipUtil"))), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            C18O.A1H(C18P.A0V(c0m4), C18N.A0T(c0k4), iAtr);
            A01(c41692Jlt, "autoflex_paid_mode_banner");
        }
    }

    public static void A01(C41692Jlt c41692Jlt, String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c41692Jlt.mLogger), "zero_banner_tooltip_impression");
        C0M4 c0m4 = c41692Jlt.A05;
        String strA04 = C36881iW.A04(c0m4);
        String strA0C = C18N.A0b(c0m4).A0C(AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)));
        if (strA0C == null) {
            strA0C = "";
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC36439HSu.A1K(c62112rgA0A, str, strA04, strA0C);
            c62112rgA0A.A7f("banner_text", "");
            c62112rgA0A.Beo();
        }
    }

    public synchronized void A02(View view, FbUserSession fbUserSession) {
        String str;
        int i;
        JX9 jx9 = (JX9) this.A01.get();
        Integer num = C0RG.A00;
        Integer numA00 = jx9.A00(num);
        if (numA00 != null) {
            ZeroCmsUtil zeroCmsUtilA12 = AbstractC36435HSq.A12(this.A04);
            int iIntValue = numA00.intValue();
            switch (iIntValue) {
                case 1:
                    str = "carrier_notification_near_expiry_text";
                    break;
                case 2:
                    str = "carrier_notification_sim_topup_text";
                    break;
                default:
                    str = "carrier_notification_low_balance_text";
                    break;
            }
            Resources resources = view.getResources();
            switch (iIntValue) {
                case 1:
                    i = 2132019807;
                    break;
                case 2:
                    i = 2132019808;
                    break;
                default:
                    i = 2132019806;
                    break;
            }
            String strA11 = AbstractC36437HSs.A11(resources, fbUserSession, zeroCmsUtilA12, str, i);
            C41915Jre c41915JreA00 = C41915Jre.A00(view.getContext());
            c41915JreA00.A05(num);
            J6U j6u = c41915JreA00.A00;
            j6u.A07 = strA11;
            j6u.A03 = new K7P(fbUserSession, this, numA00);
            c41915JreA00.A02(CallerContext.A0B("DialtoneBannerTooltipUtil")).A01(view);
            A01(this, C3DH.A00(numA00));
        }
    }
}
