package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes8.dex */
public final class IZR extends AbstractC41979JtA {
    public Context A00;
    public Context A01;
    public View A02;
    public FbUserSession A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C40637JMf A09;
    public KDA A0A;

    public static void A00(IZR izr) {
        J8Q j8q = ((AbstractC41979JtA) izr).A05;
        J3M j3mA00 = j8q.A00();
        ((C40913JXq) izr.A04.get()).A01(j8q.A01.A0A, j8q.A00.A1b, "tap_share_action", ImmutableMap.m424of((Object) "num_media", (Object) String.valueOf(j3mA00.A01 ? j3mA00.A00 : 1)));
        C42349K4c c42349K4c = izr.A09.A00.A09.A00;
        KDA kda = c42349K4c.A1L;
        FbUserSession fbUserSession = c42349K4c.A06;
        C24750yX.A0G(fbUserSession, 0);
        C41702Jm5 c41702Jm5 = kda.A0U;
        if (C41702Jm5.A01(c41702Jm5)) {
            C41702Jm5.A00(fbUserSession, c41702Jm5, C18N.A0d(c41702Jm5.A0A.B1E()));
        } else {
            c41702Jm5.A02(true);
        }
        C40903JXg c40903JXg = c41702Jm5.A06;
        if (c40903JXg.A01() == C6HV.A0S || c40903JXg.A01() == C6HV.A05 || c40903JXg.A01() == C6HV.A0x) {
            Context context = c41702Jm5.A00;
            C24750yX.A0K(context, C18M.A00(2));
            ((Activity) context).setResult(-1);
        }
        C41951JsL c41951JsL = (C41951JsL) c42349K4c.A0F.get();
        C6HV c6hv = c42349K4c.A16.A01.A0A;
        C42041JuR c42041JuR = c42349K4c.A11;
        Long lA07 = C42041JuR.A07(c42041JuR);
        C40994JaO c40994JaO = c42041JuR.A0n;
        long jA00 = C42349K4c.A00(c42349K4c);
        C18P.A1J(c6hv, c40994JaO);
        C41951JsL.A00(c41951JsL).A01(EnumC81693qi.A0C, C2KN.A0T, C2KO.A19, C2KS.A06, c6hv, C41951JsL.A02(c40994JaO, lA07, jA00));
    }

    public static boolean A01(FbUserSession fbUserSession, IZR izr) {
        izr.A07.get();
        C6HV c6hvA01 = izr.A0A.A0D.A00.A01();
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c6hvA01);
        if (C6HW.A03(c6hvA01) && C18N.A1X(C1CO.A03(), 72341152073914974L)) {
            return zA0Q;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C6HZ c6hz, C6HZ c6hz2, JZM jzm, C6HV c6hv, boolean z) {
        boolean z2;
        boolean z3;
        if (c6hz == null || c6hz != c6hz2 || z) {
            return false;
        }
        boolean zA0I = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0A, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J});
        if (c6hz2 == C6HZ.A06) {
            z2 = jzm.A03;
        }
        if (!JZM.A00(jzm)) {
            z3 = z2;
        }
        return z3 && !zA0I && C6HW.A03(c6hv);
    }
}
