package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N1R {
    public final C273418w A00 = C273518x.A00(131299);

    public void A00(FbUserSession fbUserSession, MH9 mh9, String str, String str2, String str3, String str4) {
        C18O.A1N(fbUserSession, 0, str4);
        C1GO c1go = (C1GO) C272118f.A01(65725);
        if (c1go.A0I()) {
            return;
        }
        synchronized (c1go) {
        }
        C0M4 c0m4 = this.A00.A00;
        MXy mXy = ((C50227OHn) c0m4.get()).get();
        C24750yX.A0C(mXy);
        if ((mXy.A01 != null || mXy.A02 != null) && str != null) {
            MXy mXy2 = ((C50227OHn) c0m4.get()).get();
            C24750yX.A0C(mXy2);
            MUI mui = mXy2.A02;
            if (mui == null || str.equals(mui.A02)) {
                return;
            }
            String strA0k = C18O.A0k(C1CO.A08(), 36876271376007909L);
            if (strA0k.length() == 0) {
                return;
            }
            String[] strArrA1M = AbstractC93764aE.A1M(strA0k, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            List listA1H = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1M, strArrA1M.length));
            if (!listA1H.contains(str)) {
                return;
            }
            String str5 = mui.A02;
            if (AbstractC12100Xa.A15(listA1H, str5) && listA1H.indexOf(str) >= listA1H.indexOf(str5)) {
                return;
            }
        }
        MUI mui2 = new MUI();
        mui2.A02 = str;
        mui2.A01 = str3;
        mui2.A04 = str2;
        mui2.A00 = mh9;
        mui2.A03 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mXy.A02 = mui2;
        AbstractC44815L6u.A1G((C58402jW) C1C7.A05(fbUserSession, 16838), true);
        C49Y c49y = (C49Y) AbstractC93734aB.A12(C18N.A0D());
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.ixttriggers.INTEGRITY_REQUIRED_QP");
        c49y.Cur(intentA03);
    }

    public void A01(FbUserSession fbUserSession, String str, String str2) {
        AbstractC93764aE.A13(fbUserSession, str, str2);
        C1GO c1go = (C1GO) C272118f.A01(65725);
        if (c1go.A0I()) {
            return;
        }
        synchronized (c1go) {
        }
        MXy mXy = ((C50227OHn) C273418w.A0D(this.A00)).get();
        C24750yX.A0C(mXy);
        if (mXy.A01 == null && mXy.A02 == null && mXy.A04 == null) {
            mXy.A04 = str;
            MUI mui = new MUI();
            mui.A02 = null;
            mui.A01 = null;
            mui.A04 = null;
            mui.A00 = null;
            mui.A03 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mXy.A02 = mui;
            AbstractC44815L6u.A1G((C58402jW) C1C7.A02(null, fbUserSession, 16838), true);
            C49Y c49y = (C49Y) AbstractC93734aB.A12(C18N.A0D());
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction("com.facebook.ixttriggers.INTEGRITY_REQUIRED_QP");
            c49y.Cur(intentA03);
        }
    }
}
