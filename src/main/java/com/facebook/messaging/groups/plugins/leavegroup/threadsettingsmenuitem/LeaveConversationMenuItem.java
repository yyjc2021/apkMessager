package com.facebook.messaging.groups.plugins.leavegroup.threadsettingsmenuitem;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC22352AkD;
import p000X.C0X0;
import p000X.C134996Uv;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27618Cyj;
import p000X.C34678GdW;
import p000X.C35036GjT;
import p000X.C35144GlJ;
import p000X.C35538Gu1;
import p000X.C51152Oc;
import p000X.ECH;
import p000X.FND;
import p000X.GCL;
import p000X.GS6;
import p000X.HPU;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class LeaveConversationMenuItem {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public ThreadSummary A06;
    public HPU A07;
    public InterfaceC30127E9n A08;

    public final GCL A00() {
        C272118f.A01(67978);
        return new GCL(FND.A1G, C51152Oc.A00(this.A06) ? 2132034403 : 2132034404);
    }

    public final void A01() throws Resources.NotFoundException {
        GS6 gs6 = (GS6) C273418w.A0D(this.A03);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        ThreadSummary threadSummary = this.A06;
        if (gs6.A05(fbUserSession, threadSummary) && ((C27618Cyj) C273418w.A0D(this.A05)).A02(fbUserSession, threadSummary.A06)) {
            GS6.A01(context, this.A01, fbUserSession, new C35036GjT(this, 2), (GS6) C273418w.A0D(this.A03), threadSummary, this.A08);
            return;
        }
        if (!ECH.A0Q(this.A04).A0D(threadSummary) && threadSummary.A0i.A17()) {
            GS6.A00(context, this.A01, fbUserSession, new C35036GjT(this, 3), (GS6) C273418w.A0D(this.A03), null, threadSummary, "thread_settings");
            return;
        }
        C134996Uv c134996Uv = (C134996Uv) C273318u.A05(context, 67083);
        C0X0 c0x0 = this.A01;
        C35538Gu1 c35538Gu1 = new C35538Gu1(this, 2);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(this.A06);
        C35144GlJ c35144GlJ = threadKeyA0b.A11() ? new C35144GlJ(this, 2) : ThreadKey.A0a(threadKeyA0b) ? new C35144GlJ(this, 1) : null;
        C24750yX.A0I(fbUserSession, c0x0);
        C24750yX.A0G(threadSummary, 2);
        ((C34678GdW) c134996Uv.A00.get()).A02(c0x0, fbUserSession, c35144GlJ, threadSummary, c35538Gu1);
    }
}
