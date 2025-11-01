package com.facebook.messaging.msys.thread.titlebar.datafetch;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import p000X.AbstractC071909t;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass797;
import p000X.AnonymousClass798;
import p000X.C03R;
import p000X.C120475m3;
import p000X.C1279360w;
import p000X.C1281361r;
import p000X.C1281461s;
import p000X.C1281561t;
import p000X.C130396Bp;
import p000X.C144536oz;
import p000X.C145376qb;
import p000X.C145386qc;
import p000X.C145396qd;
import p000X.C145406qe;
import p000X.C145456qj;
import p000X.C145506qo;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C25854CGw;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28355DVy;
import p000X.C29931Lm;
import p000X.C4XT;
import p000X.EnumC680238d;
import p000X.InterfaceC162817jQ;
import p000X.InterfaceC164817mo;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class TitlebarDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A01;
    public C120475m3 A02;
    public C1279360w A03;

    public static final C130396Bp A00(final C1279360w c1279360w, @Prop MailboxThreadSourceKey mailboxThreadSourceKey, @Prop ViewerContext viewerContext) {
        C1281561t c1281561tA01;
        C24750yX.A0G(c1279360w, 0);
        C24750yX.A0G(mailboxThreadSourceKey, 1);
        C24750yX.A0G(viewerContext, 2);
        FbUserSession fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(167);
        C145376qb c145376qb = (C145376qb) AbstractC272018e.A05(83134);
        Context context = c1279360w.A00;
        C24750yX.A0C(context);
        C145386qc c145386qc = (C145386qc) AbstractC272018e.A07(context, 68738);
        C24750yX.A0G(fbUserSessionA06, 1);
        C145396qd c145396qd = new C145396qd(context, fbUserSessionA06, c145386qc, mailboxThreadSourceKey);
        C145406qe c145406qe = (C145406qe) AbstractC272018e.A05(67608);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315739491674264L);
        AnonymousClass797 anonymousClass797 = (AnonymousClass797) AbstractC29061Hl.A06(fbUserSessionA06, 68995);
        AnonymousClass797 anonymousClass7972 = (AnonymousClass797) AbstractC29061Hl.A06(fbUserSessionA06, 83135);
        AnonymousClass797 anonymousClass7973 = (AnonymousClass797) AbstractC29061Hl.A06(fbUserSessionA06, 68558);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSessionA06, 67740);
        AnonymousClass797 anonymousClass7974 = (AnonymousClass797) AbstractC29061Hl.A06(fbUserSessionA06, 83009);
        C271918d c271918d = new C271918d(147889);
        AnonymousClass797 anonymousClass7975 = (AnonymousClass797) AbstractC29061Hl.A06(fbUserSessionA06, 68739);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        Bundle bundleA00 = AbstractC071909t.A00(new C03R("thread_key", threadKey));
        C1281361r c1281361r = C1281461s.A01;
        C144536oz c144536ozA0D = c186188pa.A0D(fbUserSessionA06, threadKey.A0z());
        C24750yX.A0G(bundleA00, 2);
        C1281561t c1281561tA012 = C1281561t.A01(c1279360w, C1281361r.A01(c144536ozA0D));
        C1281561t c1281561tA013 = C1281561t.A01(c1279360w, c1281361r.A03(threadKey, anonymousClass797));
        C1281561t c1281561tA014 = C1281561t.A01(c1279360w, c1281361r.A03(threadKey, anonymousClass7972));
        boolean zA17 = threadKey.A17();
        C130396Bp c130396BpA01 = C130396Bp.A01(new InterfaceC162817jQ() { // from class: X.6qt
            @Override // p000X.InterfaceC162817jQ
            public /* bridge */ /* synthetic */ Object AHC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                return new C27328Csl((C61Z) obj, (C61Z) obj2, (C61Z) obj3, (C61Z) obj4, (C61Z) obj5, (C61Z) obj6);
            }
        }, c1281561tA012, c1281561tA013, c1281561tA014, zA17 ? C1281561t.A01(c1279360w, c1281361r.A03(threadKey, (AnonymousClass797) c29931Lm.get())) : null, C1281561t.A01(c1279360w, c1281361r.A03(threadKey, anonymousClass7973)), C1281561t.A01(c1279360w, c1281361r.A03(threadKey, anonymousClass7974)), null, null, null, null, c1279360w, true, true, true, true, true);
        C1281561t c1281561tA015 = C1281561t.A01(c1279360w, C1281361r.A01(c145396qd));
        AnonymousClass798 c145506qo = threadKey.A15() ? new C145506qo(context, fbUserSessionA06, mailboxThreadSourceKey) : new C145456qj(fbUserSessionA06, mailboxThreadSourceKey);
        C24750yX.A0G(Bundle.EMPTY, 2);
        C1281561t c1281561tA016 = C1281561t.A01(c1279360w, C1281361r.A01(c145506qo));
        if (zA17) {
            c271918d.get();
            C25854CGw c25854CGw = new C25854CGw();
            c25854CGw.A01 = fbUserSessionA06;
            c25854CGw.A00 = context;
            c25854CGw.A02 = mailboxThreadSourceKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1281561tA01 = C1281561t.A01(c1279360w, C1281361r.A01(c25854CGw));
        } else {
            c1281561tA01 = null;
        }
        return C130396Bp.A01(new C28355DVy(fbUserSessionA06, threadKey, c145376qb, c1279360w, c145406qe, zAc4), c1281561tA015, c130396BpA01, c1281561tA016, c1281561tA01, (threadKey.A1P() && C18N.A1X(C1CO.A05(fbUserSessionA06), 72343518600767484L)) ? C1281561t.A01(c1279360w, c1281361r.A03(threadKey, anonymousClass7975)) : null, null, null, null, null, null, c1279360w, false, false, true, true, true);
    }

    public static TitlebarDataFetch create(C1279360w c1279360w, C120475m3 c120475m3) {
        TitlebarDataFetch titlebarDataFetch = new TitlebarDataFetch();
        titlebarDataFetch.A03 = c1279360w;
        titlebarDataFetch.A01 = c120475m3.A01;
        titlebarDataFetch.A00 = c120475m3.A00;
        titlebarDataFetch.A02 = c120475m3;
        return titlebarDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        return A00(this.A03, this.A01, this.A00);
    }
}
