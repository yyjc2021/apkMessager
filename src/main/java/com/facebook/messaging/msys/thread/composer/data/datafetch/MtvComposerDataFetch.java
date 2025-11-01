package com.facebook.messaging.msys.thread.composer.data.datafetch;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.composer.activation.otms.initparams.OTMSInitMetadata;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import p000X.AbstractC061004r;
import p000X.AbstractC16950jO;
import p000X.AnonymousClass289;
import p000X.AnonymousClass620;
import p000X.AnonymousClass621;
import p000X.AnonymousClass734;
import p000X.AnonymousClass742;
import p000X.AnonymousClass790;
import p000X.C09H;
import p000X.C1279360w;
import p000X.C1281361r;
import p000X.C1281561t;
import p000X.C130396Bp;
import p000X.C145496qn;
import p000X.C145526qq;
import p000X.C146706t0;
import p000X.C1514973a;
import p000X.C1515173c;
import p000X.C1515373e;
import p000X.C1515573g;
import p000X.C1515773i;
import p000X.C1515973l;
import p000X.C1516073m;
import p000X.C1516273o;
import p000X.C1516373p;
import p000X.C19p;
import p000X.C1CO;
import p000X.C209339xO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C4XT;
import p000X.C73M;
import p000X.C73O;
import p000X.C73Q;
import p000X.C73S;
import p000X.C73U;
import p000X.C73W;
import p000X.C73Y;
import p000X.C73k;
import p000X.EnumC680238d;
import p000X.InterfaceC164047lU;
import p000X.InterfaceC164817mo;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class MtvComposerDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HeterogeneousMap A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A02;
    public AnonymousClass734 A03;
    public C1279360w A04;

    public static MtvComposerDataFetch create(C1279360w c1279360w, AnonymousClass734 anonymousClass734) {
        MtvComposerDataFetch mtvComposerDataFetch = new MtvComposerDataFetch();
        mtvComposerDataFetch.A04 = c1279360w;
        mtvComposerDataFetch.A02 = anonymousClass734.A02;
        mtvComposerDataFetch.A01 = anonymousClass734.A01;
        mtvComposerDataFetch.A00 = anonymousClass734.A00;
        mtvComposerDataFetch.A03 = anonymousClass734;
        return mtvComposerDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A04;
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        HeterogeneousMap heterogeneousMap = this.A01;
        ViewerContext viewerContext = this.A00;
        C24750yX.A0G(c1279360w, 0);
        C24750yX.A0G(mailboxThreadSourceKey, 1);
        C24750yX.A0G(heterogeneousMap, 2);
        C24750yX.A0G(viewerContext, 3);
        FbUserSession fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C09H c09hA1O = AbstractC16950jO.A1O();
        AnonymousClass289 anonymousClass289 = AnonymousClass621.A03;
        if (heterogeneousMap.A00(ThreadPreviewParams.A04) != null) {
            c09hA1O.add(new AnonymousClass621(fbUserSessionA06, mailboxThreadSourceKey.A00));
        }
        AnonymousClass289 anonymousClass2892 = AnonymousClass620.A03;
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        C24750yX.A0G(threadKey, 0);
        boolean zA1J = threadKey.A1J();
        if (zA1J) {
            if (((C209339xO) C272118f.A01(69438)).A01()) {
                c09hA1O.add(new AnonymousClass620(fbUserSessionA06, threadKey));
            }
        }
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        Context context = c1279360w.A00;
        C24750yX.A0C(context);
        C24750yX.A0G(fbUserSessionA06, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C272118f.A01(68070);
        C73M c73m = C73M.A00;
        C73O c73o = C73O.A00;
        C73Q c73q = C73Q.A00;
        boolean zA15 = threadKey.A15();
        if ((!zA15 || !((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315739497769160L)) && !threadKey.A1S()) {
            c73q = null;
        }
        C73S c73s = C73S.A00;
        C73U c73u = C73U.A00;
        if (!zA15 && !threadKey.A1R()) {
            c73u = null;
        }
        C73W c73w = C73W.A00;
        if ((!threadKey.A12() && !ThreadKey.A0q(threadKey)) || !((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36323586394313041L)) {
            c73w = null;
        }
        C73Y c73y = C73Y.A00;
        if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36325484769925666L)) {
            c73y = null;
        }
        C1514973a c1514973a = C1514973a.A00;
        C1515173c c1515173c = C1515173c.A00;
        C1515373e c1515373e = C1515373e.A00;
        if (!zA1J) {
            c1515373e = null;
        }
        C1515573g c1515573g = C1515573g.A00;
        if (zA15 && !C146706t0.A02(threadKey, true)) {
            c1515573g = null;
        }
        C1515773i c1515773i = C1515773i.A00;
        if (!threadKey.A1H()) {
            c1515773i = null;
        }
        C73k c73k = C73k.A00;
        if (!threadKey.A17()) {
            c73k = null;
        }
        C1515973l c1515973l = C1515973l.A00;
        if (!ThreadKey.A0q(threadKey)) {
            c1515973l = null;
        }
        C145496qn c145496qn = new C145496qn(context, fbUserSessionA06, new C1516273o(), heterogeneousMap, new C1516373p(), mailboxThreadSourceKey, c09hA1P, AbstractC061004r.A0C(new InterfaceC164047lU[]{c73m, c73o, c73q, c73s, c73u, c73w, c73y, c1514973a, c1515173c, c1515373e, c1515573g, c1515773i, c73k, c1515973l, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343690399459470L) ? C1516073m.A00 : null}));
        OTMSInitMetadata oTMSInitMetadata = (OTMSInitMetadata) heterogeneousMap.A00(OTMSInitMetadata.A01);
        C145526qq c145526qq = new C145526qq(context, oTMSInitMetadata != null ? oTMSInitMetadata.A00 : null, fbUserSessionA06, mailboxThreadSourceKey);
        AnonymousClass742 anonymousClass742 = new AnonymousClass742(context, fbUserSessionA06, threadKey);
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C24750yX.A0G(Bundle.EMPTY, 2);
        C1281561t c1281561tA01 = C1281561t.A01(c1279360w, C1281361r.A01(c145496qn));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA012 = C1281561t.A01(c1279360w, C1281361r.A01(c145526qq));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        return C130396Bp.A01(new AnonymousClass790(c1279360w, 1), c1281561tA01, c1281561tA012, C1281561t.A01(c1279360w, C1281361r.A01(anonymousClass742)), null, null, null, null, null, null, null, c1279360w, false, true, true, true, true);
    }
}
