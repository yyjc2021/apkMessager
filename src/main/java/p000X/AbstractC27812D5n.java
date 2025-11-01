package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.D5n, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27812D5n {
    public static final void A00(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, BTM btm, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0j(1, context, btm, threadKey);
        String str = btm.A03;
        if (str != null) {
            ((D9J) AbstractC272018e.A05(82349)).A06(c2on);
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A1O = btm.A02;
            c1cpA0g.A04(btm.A01);
            c1cpA0g.A1W = AbstractC18130li.A0V(str, C24750yX.A04(Pfu.A0D.toString()), false) ? C18M.A00(137) : "user";
            ((C8VI) AbstractC272018e.A07(context, 65790)).A03(context, c0x0, fbUserSession, threadKey, new User(c1cpA0g), new ContextualProfileLoggingData(threadKey, RegularImmutableMap.A03, "", "", false));
        }
    }

    public static final void A01(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0j(1, context, threadKey, str);
        ((D9J) AbstractC272018e.A05(82349)).A06(c2on);
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A1O = str;
        c1cpA0g.A20 = true;
        c1cpA0g.A04(AbstractC93734aB.A15(threadKey));
        c1cpA0g.A1W = "user";
        ((C8VI) AbstractC272018e.A07(context, 65790)).A03(context, c0x0, fbUserSession, threadKey, new User(c1cpA0g), new ContextualProfileLoggingData(threadKey, RegularImmutableMap.A03, "", "", false));
    }

    public static final void A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey) {
        ThreadKey threadKeyA0A = threadKey;
        AbstractC93754aD.A1L(fbUserSession, threadKey);
        HRJ hrj = (HRJ) AbstractC272018e.A07(context, 65696);
        EnumC113335Tj enumC113335Tj = EnumC113335Tj.A04;
        EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
        C135276Vx c135276Vx = (C135276Vx) hrj;
        if (threadKey.A14()) {
            threadKeyA0A = ThreadKey.A0A(threadKey.A04);
        }
        C24750yX.A0F(threadKeyA0A);
        String strA0T = ThreadKey.A0T(threadKeyA0A);
        C24750yX.A0C(strA0T);
        UserKey userKeyA0R = ThreadKey.A0R(threadKeyA0A);
        GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
        gd9A0b.A08 = enumC113315Th;
        gd9A0b.A00 = enumC113335Tj;
        gd9A0b.A0B = strA0T;
        gd9A0b.A04 = threadKeyA0A;
        gd9A0b.A07 = userKeyA0R;
        FRXParams fRXParams = new FRXParams(gd9A0b);
        c135276Vx.A05.A06(fbUserSession, enumC113335Tj, threadKeyA0A, enumC113315Th, userKeyA0R != null ? userKeyA0R.f3830id : null);
        c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams);
    }
}
