package com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC33444Fpj;
import p000X.AbstractC93764aE;
import p000X.C0X0;
import p000X.C180958fI;
import p000X.C18O;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27551CxK;
import p000X.C28061Ce;
import p000X.C31761EsB;
import p000X.C34420GQm;
import p000X.C35605Gvg;
import p000X.C5S5;
import p000X.Cf8;
import p000X.EnumC34131dQ;
import p000X.FNA;
import p000X.FOX;
import p000X.GBl;
import p000X.GLK;
import p000X.GSZ;

/* loaded from: classes7.dex */
public abstract class RestrictThreadMenuItem {
    public static final C34420GQm A00(Context context, User user) {
        String str;
        C24750yX.A0G(context, 0);
        if (user == null || (str = user.A0a.firstName) == null) {
            str = "";
        }
        GSZ gsz = new GSZ();
        gsz.A00 = 39;
        gsz.A05(EnumC34131dQ.A51);
        GSZ.A02(context, gsz, 2132034459);
        gsz.A07(C18O.A0f(context, str, 2132034221));
        return C34420GQm.A00(gsz, "restrict_user");
    }

    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, threadSummary, c0x0, fbUserSession);
        if (user != null) {
            GLK glk = (GLK) C1C7.A02(null, fbUserSession, 100639);
            GBl gBl = (GBl) AbstractC272018e.A05(100604);
            AbstractC272018e.A05(82146);
            FNA fna = FNA.A0I;
            long jA0B = AbstractC22358AkJ.A0B(user);
            String strA0z = AbstractC22353AkE.A0z(user);
            FOX foxA01 = fna.A01();
            ThreadKey threadKey = threadSummary.A0i;
            Long l = threadSummary.A1Y;
            C31761EsB c31761EsB = new C31761EsB(foxA01, null, threadKey, l, strA0z, 48, jA0B);
            AbstractC272018e.A05(101073);
            if (C180958fI.A01()) {
                new C27551CxK(context, fbUserSession, threadKey, fna, gBl.A01(fbUserSession, threadKey), null, AbstractC33444Fpj.A00(user), l).A00(c0x0, null);
                return;
            }
            if (!user.A0r.A00(66)) {
                if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC22356AkH.A0a(C28061Ce.A01, AbstractC28041Cc.A0B.A06("restrict/").A06("restrict_nux_shown"), fbUserSession), false)) {
                    AbstractC272018e.A05(82147);
                    C35605Gvg c35605Gvg = new C35605Gvg(glk, c31761EsB, 0);
                    RestrictNuxFragment restrictNuxFragmentA00 = Cf8.A00(user);
                    restrictNuxFragmentA00.A00 = c35605Gvg;
                    restrictNuxFragmentA00.A0x(c0x0, AbstractC22351AkC.A00(186));
                    return;
                }
            }
            glk.A02(c31761EsB);
        }
    }

    public static final boolean A02(Context context, FbUserSession fbUserSession, User user, Capabilities capabilities) {
        C24750yX.A0I(context, capabilities);
        C24750yX.A0G(fbUserSession, 3);
        if (!capabilities.A00(85) || C5S5.A00(user)) {
            return false;
        }
        return user == null || !((GLK) C1C7.A05(fbUserSession, 100639)).A04(AbstractC22358AkJ.A0B(user));
    }
}
