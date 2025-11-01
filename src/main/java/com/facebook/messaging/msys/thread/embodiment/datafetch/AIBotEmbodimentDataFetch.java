package com.facebook.messaging.msys.thread.embodiment.datafetch;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import p000X.AbstractC165627oS;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass797;
import p000X.C1279360w;
import p000X.C1281361r;
import p000X.C1281461s;
import p000X.C1281561t;
import p000X.C130396Bp;
import p000X.C145536qr;
import p000X.C145546qs;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C4XT;
import p000X.C54511R8u;
import p000X.C73J;
import p000X.EnumC680238d;
import p000X.InterfaceC164817mo;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AIBotEmbodimentDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC90674Kz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A02;
    public C73J A03;
    public C1279360w A04;

    public static AIBotEmbodimentDataFetch create(C1279360w c1279360w, C73J c73j) {
        AIBotEmbodimentDataFetch aIBotEmbodimentDataFetch = new AIBotEmbodimentDataFetch();
        aIBotEmbodimentDataFetch.A04 = c1279360w;
        aIBotEmbodimentDataFetch.A02 = c73j.A02;
        aIBotEmbodimentDataFetch.A01 = c73j.A01;
        aIBotEmbodimentDataFetch.A00 = c73j.A00;
        aIBotEmbodimentDataFetch.A03 = c73j;
        return aIBotEmbodimentDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A04;
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        ViewerContext viewerContext = this.A00;
        AbstractC90674Kz abstractC90674Kz = this.A01;
        C24750yX.A0I(c1279360w, mailboxThreadSourceKey);
        int iA0A = AbstractC165627oS.A0A(viewerContext, abstractC90674Kz, 2);
        FbUserSession fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        Context context = c1279360w.A00;
        C24750yX.A0C(context);
        C24750yX.A0G(fbUserSessionA06, 2);
        C145546qs c145546qs = new C145546qs();
        c145546qs.A00 = context;
        c145546qs.A01 = fbUserSessionA06;
        c145546qs.A03 = mailboxThreadSourceKey;
        c145546qs.A02 = C273318u.A00(148467);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC272018e.A05(147871);
        C24750yX.A0G(threadKey, iA0A);
        C145536qr c145536qr = new C145536qr();
        c145536qr.A00 = context;
        c145536qr.A01 = fbUserSessionA06;
        c145536qr.A03 = threadKey;
        c145536qr.A02 = C273318u.A01(context, 147870);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass797 anonymousClass797 = (AnonymousClass797) AbstractC29061Hl.A06(fbUserSessionA06, 68995);
        C1281361r c1281361r = C1281461s.A01;
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C24750yX.A0G(Bundle.EMPTY, 2);
        C1281561t c1281561tA01 = C1281561t.A01(c1279360w, C1281361r.A01(c145546qs));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA012 = C1281561t.A01(c1279360w, C1281361r.A01(c145536qr));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        return C130396Bp.A01(new C54511R8u(abstractC90674Kz, c1279360w), c1281561tA01, c1281561tA012, C1281561t.A01(c1279360w, c1281361r.A03(threadKey, anonymousClass797)), null, null, null, null, null, null, null, c1279360w, false, false, true, true, true);
    }
}
