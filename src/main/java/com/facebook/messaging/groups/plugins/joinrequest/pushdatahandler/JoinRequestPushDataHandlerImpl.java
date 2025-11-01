package com.facebook.messaging.groups.plugins.joinrequest.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.JoinRequestNotification;
import com.facebook.push.constants.PushProperty;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C45E;
import p000X.C5XY;
import p000X.ECI;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.FZB;
import p000X.MDq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class JoinRequestPushDataHandlerImpl {
    public final C273418w A00 = AbstractC93764aE.A0F();

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        ThreadKey threadKeyA0N;
        C24750yX.A0I(context, fbUserSession);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G != null && (threadKeyA0N = ECI.A0N(fbUserSession, c0m4A0I, abstractC38141kxA0G)) != null) {
            String strA0r = abstractC38141kxA0G.A0d("gtt") ? AbstractC93754aD.A0r(abstractC38141kxA0G, "gtt") : null;
            C5XY c5xy = ("GROUP".equalsIgnoreCase(strA0r) || !"CHAT_V2".equalsIgnoreCase(strA0r)) ? C5XY.A03 : C5XY.A02;
            FZB fzb = (FZB) AbstractC272018e.A07(context, 100513);
            if (!C18N.A1X(C1CO.A08(), 36313965667622900L)) {
                return EnumC126405xC.A03;
            }
            if (abstractC38141kx.A0d("message")) {
                String strA0J = C0FA.A0J(abstractC38141kx.A0G("message"), null);
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
                if (abstractC38141kxA0G2 != null && abstractC38141kxA0G2.A0d(MDq.__redex_internal_original_name)) {
                    UserKey userKeyA0a = C18N.A0a(AbstractC93744aC.A0q(abstractC38141kxA0G2, MDq.__redex_internal_original_name, null));
                    C45E c45e = (C45E) C273418w.A0D(fzb.A02);
                    String strA0q = AbstractC22360AkL.A0q(fzb.A00);
                    C24750yX.A0C(strA0q);
                    C24750yX.A0F(userKeyA0a);
                    JoinRequestNotification joinRequestNotification = new JoinRequestNotification(EnumC83273tb.A1k, pushProperty);
                    joinRequestNotification.A04 = strA0q;
                    joinRequestNotification.A03 = strA0J;
                    joinRequestNotification.A00 = threadKeyA0N;
                    joinRequestNotification.A02 = userKeyA0a;
                    joinRequestNotification.A01 = c5xy;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c45e.Bm6(joinRequestNotification);
                    return EnumC126405xC.A09;
                }
            }
        }
        return EnumC126405xC.A05;
    }
}
