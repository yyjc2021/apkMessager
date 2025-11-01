package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class D89 {
    public static final CallerContext A00 = CallerContext.A0C("CoplayDrawerUIUtils", "CoplayDrawerUIUtils");

    public static final C2H9 A00(FbUserSession fbUserSession, C41681s6 c41681s6, C29V c29v, C8IE c8ie, BOE boe, MigColorScheme migColorScheme, C06I c06i) {
        BOD bodA0w;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22361AkM.A0y(3, migColorScheme, c06i, c8ie);
        if (!AbstractC22361AkM.A1S() || boe.A0l() == null || (bodA0w = boe.A0w()) == null || bodA0w.A0t(275290592) == null) {
            return null;
        }
        String strA0l = boe.A0l();
        BOD bodA0w2 = boe.A0w();
        String strA0Q = c41681s6.A0Q(2132020979, strA0l, bodA0w2 != null ? bodA0w2.A0t(275290592) : null);
        String strA0P = c41681s6.A0P(2132021004);
        SpannableString spannableString = new SpannableString(AbstractC10760Rg.A0b(strA0Q, strA0P, ' '));
        C23035Avo c23035Avo = new C23035Avo(c41681s6, c06i, migColorScheme, "https://www.facebook.com/privacy/policy/", 1);
        int length = strA0Q.length();
        spannableString.setSpan(c23035Avo, length + 1, length + strA0P.length(), 33);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0s(12.0f);
        c2heA05.A0O();
        c2heA05.A0G();
        c2heA05.A2q(spannableString);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2n(c29v);
        c2heA05.A2W();
        c2heA05.A2Q();
        return c2heA05.A2N();
    }

    public static final void A01(CO3 co3, FbUserSession fbUserSession, C41681s6 c41681s6, C22539AnJ c22539AnJ, BOE boe, C22709Aq9 c22709Aq9) {
        String strA0t;
        C23863BOq c23863BOqA0w;
        BOC bocA0x;
        C23863BOq c23863BOqA0w2;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, c41681s6, c22709Aq9, c22539AnJ);
        Context contextA00 = C41681s6.A00(c41681s6);
        CX9 cx9 = (CX9) C28231Dh.A01(contextA00, 82936);
        BOD bodA0w = boe.A0w();
        List listA0m = (bodA0w == null || (c23863BOqA0w2 = bodA0w.A0w()) == null) ? C17700kr.A00 : AbstractC12100Xa.A0m(AbstractC93764aE.A0R(c23863BOqA0w2, 109264468));
        C27228Cqx c27228Cqx = c22709Aq9.A08;
        List list = c27228Cqx.A02;
        List listA0m2 = list != null ? AbstractC12100Xa.A0m(list) : listA0m;
        String str = c27228Cqx.A01;
        if (str == null) {
            str = "FRIENDS_AND_MUTUAL_GAME_PLAYERS";
        }
        EnumC46568MFv enumC46568MFv = listA0m2.contains("gaming_user_picture") ? EnumC46568MFv.A04 : EnumC46568MFv.A02;
        BOD bodA0w2 = boe.A0w();
        if (bodA0w2 == null || (c23863BOqA0w = bodA0w2.A0w()) == null || (bocA0x = c23863BOqA0w.A0x()) == null || (strA0t = bocA0x.A0t(-160985414)) == null) {
            strA0t = "";
        }
        cx9.A00(contextA00, fbUserSession, enumC46568MFv, boe.A0m(), str, strA0t, listA0m2, listA0m, C29979E3u.A00(boe, c22539AnJ, co3, fbUserSession, 23), true);
    }
}
