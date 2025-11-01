package com.facebook.messaging.threadlist.threaditemmenu.plugins.messenger.leavemenuitem;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.C0X0;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2TH;
import p000X.C34420GQm;
import p000X.C34678GdW;
import p000X.C35144GlJ;
import p000X.C40321pS;
import p000X.C51152Oc;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.GS6;
import p000X.GSZ;

/* loaded from: classes7.dex */
public final class LeaveMenuItemImplementation {
    public FbUserSession A00;
    public C273418w A01;

    public static final C34420GQm A00(Context context, ThreadSummary threadSummary) {
        int i;
        C24750yX.A0I(context, threadSummary);
        C272118f.A01(67978);
        if (C51152Oc.A00(threadSummary)) {
            i = 2132024637;
        } else {
            i = 2132024654;
            if (C2TH.A04(threadSummary)) {
                i = 2132024636;
            }
        }
        GSZ gsz = new GSZ();
        gsz.A00 = 4;
        gsz.A05(EnumC34131dQ.A4e);
        GSZ.A03(context, gsz, i);
        return C34420GQm.A00(gsz, "leave conversation");
    }

    public final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) throws Resources.NotFoundException {
        C24750yX.A0G(context, 0);
        C18Q.A0W(threadSummary, c0x0, fbUserSession);
        if (((C40321pS) AbstractC272018e.A07(context, 16689)).A0D(threadSummary) || !(ECF.A1b(threadSummary) || C2TH.A07(threadSummary))) {
            ((C34678GdW) C273418w.A0D(this.A01)).A02(c0x0, fbUserSession, new C35144GlJ(threadSummary, 4), threadSummary, null);
        } else {
            GS6.A00(context, c0x0, fbUserSession, null, (GS6) AbstractC272018e.A07(context, 100568), null, threadSummary, "channel_list");
        }
    }
}
