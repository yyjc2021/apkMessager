package com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.countdownthreadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165627oS;
import p000X.AbstractC22363AkO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C44914LBx;
import p000X.C60P;
import p000X.InterfaceC165037nE;
import p000X.LBl;
import p000X.LC1;

/* loaded from: classes9.dex */
public final class GroupChatUpgradeCountdownThreadViewBannerImplementation {
    public final C273418w A00;
    public final ThreadKey A01;
    public final Context A02;
    public final FbUserSession A03;
    public final InterfaceC165037nE A04;

    public GroupChatUpgradeCountdownThreadViewBannerImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        AbstractC22363AkO.A1U(context, threadKey, interfaceC165037nE, fbUserSession);
        this.A02 = context;
        this.A01 = threadKey;
        this.A04 = interfaceC165037nE;
        this.A03 = fbUserSession;
        this.A00 = C27791Ba.A00(context, 131557);
    }

    public final void A00(C60P c60p) {
        C24750yX.A0G(c60p, 0);
        C44914LBx c44914LBx = (C44914LBx) C273418w.A0D(this.A00);
        ((LBl) AbstractC165627oS.A12(c44914LBx.A00, 131556)).A0G.set(c60p.A02);
    }

    public final void A01(LC1 lc1) {
        C24750yX.A0G(lc1, 0);
        C44914LBx.A00(this.A03, this.A01, (C44914LBx) C273418w.A0D(this.A00), this.A04, lc1, 995);
    }
}
