package com.facebook.messaging.groups.plugins.core.addmembersmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC10740Re;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34420GQm;
import p000X.EnumC34131dQ;
import p000X.FLD;
import p000X.FO4;
import p000X.GA5;
import p000X.GQC;
import p000X.GSZ;

/* loaded from: classes7.dex */
public final class AddMembersMenuItemImplementation {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public AddMembersMenuItemImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = C273318u.A00(147811);
        this.A00 = C273318u.A00(99868);
    }

    public final C34420GQm A00(Context context) {
        GSZ gszA00 = GSZ.A00(context);
        gszA00.A00 = 36;
        gszA00.A05(EnumC34131dQ.A3p);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
        GSZ.A02(context, gszA00, 2132017977);
        c0m4A0I.get();
        GSZ.A01(context, gszA00, 2132017977);
        return C34420GQm.A00(gszA00, "add_members");
    }

    public final void A01(Context context, AbstractC10740Re abstractC10740Re, ThreadSummary threadSummary) {
        AbstractC93754aD.A1K(threadSummary, context);
        FbUserSession fbUserSession = this.A02;
        GA5 ga5 = (GA5) AbstractC29061Hl.A06(fbUserSession, 99860);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        ga5.A01(FO4.LONG_PRESS_MENU, threadKeyA0b, null);
        ((GQC) C273418w.A0D(this.A00)).A01(context, abstractC10740Re, fbUserSession, threadKeyA0b, FLD.A0G);
    }
}
