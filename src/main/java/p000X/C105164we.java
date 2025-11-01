package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105164we {
    public static final String A00() {
        String str;
        String strA00 = AbstractC22351AkC.A00(105);
        try {
            C1G8 c1g8A01 = ((C30841Pv) C272118f.A01(65570)).A01(C1QL.A18);
            String strA0t = (c1g8A01 == null || (str = c1g8A01.A01) == null) ? null : AbstractC93754aD.A0t(str);
            if (strA0t == null) {
                strA0t = ((C30851Pw) C272118f.A01(114698)).A03();
            }
            C0CQ.A02(strA0t, 8);
            return strA0t;
        } catch (Exception e) {
            C18960nH.A0H(strA00, "Error getting device registration ID", e);
            return ((C30851Pw) C272118f.A01(114698)).A03();
        }
    }

    public final void A01(FbUserSession fbUserSession, Function1 function1) {
        C24750yX.A0G(fbUserSession, 0);
        String strA00 = AbstractC22351AkC.A00(105);
        if (!AbstractC68833Dg.A00() || C18N.A1X(C1CO.A08(), 36326541331881105L)) {
            function1.invoke(CKQ.A08);
            return;
        }
        try {
            C22A c22a = (C22A) C1C7.A05(fbUserSession, 66213);
            C29966E3h c29966E3h = new C29966E3h(function1, 18);
            C34446GSu c34446GSu = (C34446GSu) C1C7.A05(fbUserSession, 99213);
            if (C34446GSu.A07(c34446GSu)) {
                C34446GSu.A00(c34446GSu).markerStart(948058566, 0);
                C34446GSu.A00(c34446GSu).markerPoint(948058566, 0, "FETCH_STATUS_START");
                C34446GSu.A00(c34446GSu).markerAnnotate(948058566, 0, AbstractC76793hO.A00(75), c34446GSu.A00.A01());
            }
            if (!C24750yX.areEqual(((C462121l) C272118f.A01(67915)).A03(), true)) {
                c22a.A0G("auto_onboarding_handler", false, true, false).A04(new C27980DHc(c22a, c34446GSu, c29966E3h));
            } else {
                C34446GSu.A01(c34446GSu);
                c29966E3h.invoke(CKQ.A0A);
            }
        } catch (Exception e) {
            C18960nH.A0I(strA00, "Error during meta-owned EB auto onboarding", e);
        }
    }
}
