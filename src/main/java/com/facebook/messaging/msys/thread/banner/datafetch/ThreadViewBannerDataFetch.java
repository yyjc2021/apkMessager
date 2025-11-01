package com.facebook.messaging.msys.thread.banner.datafetch;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import p000X.AbstractC168947v7;
import p000X.AbstractC171137yp;
import p000X.AbstractC272018e;
import p000X.AnonymousClass790;
import p000X.C112305Nx;
import p000X.C120465m2;
import p000X.C1279360w;
import p000X.C1281361r;
import p000X.C1281461s;
import p000X.C1281561t;
import p000X.C130396Bp;
import p000X.C145446qi;
import p000X.C170967yX;
import p000X.C19p;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C4XT;
import p000X.C5O3;
import p000X.C5OB;
import p000X.C5OI;
import p000X.EnumC680238d;
import p000X.HOV;
import p000X.InterfaceC164817mo;
import p000X.InterfaceC165477o2;

/* loaded from: classes4.dex */
public final class ThreadViewBannerDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HeterogeneousMap A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A02;
    public C120465m2 A03;
    public C1279360w A04;

    public static ThreadViewBannerDataFetch create(C1279360w c1279360w, C120465m2 c120465m2) {
        ThreadViewBannerDataFetch threadViewBannerDataFetch = new ThreadViewBannerDataFetch();
        threadViewBannerDataFetch.A04 = c1279360w;
        threadViewBannerDataFetch.A02 = c120465m2.A02;
        threadViewBannerDataFetch.A01 = c120465m2.A01;
        threadViewBannerDataFetch.A00 = c120465m2.A00;
        threadViewBannerDataFetch.A03 = c120465m2;
        return threadViewBannerDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A04;
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        ViewerContext viewerContext = this.A00;
        HeterogeneousMap heterogeneousMap = this.A01;
        C24750yX.A0G(c1279360w, 0);
        C24750yX.A0G(mailboxThreadSourceKey, 1);
        C24750yX.A0G(viewerContext, 2);
        C24750yX.A0G(heterogeneousMap, 3);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        FbUserSession fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C271918d c271918d = new C271918d(67749);
        C271918d c271918d2 = new C271918d(67784);
        C170967yX c170967yX = (C170967yX) AbstractC272018e.A05(66054);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287069473789L)) {
            c271918d.get();
            builder.add((Object) new C5OB(c1279360w.A00, ((C19p) C272118f.A01(66011)).A06(viewerContext), threadKey));
        }
        if (!threadKey.A18() && !threadKey.A17()) {
            c271918d2.get();
            builder.add((Object) new C5O3(c1279360w.A00, fbUserSessionA06, threadKey));
        }
        AbstractC171137yp abstractC171137yp = AbstractC171137yp.$redex_init_class;
        if (threadKey.A1G()) {
            AbstractC168947v7.A00();
            AbstractC168947v7.A00();
            AbstractC168947v7.A00();
            AbstractC168947v7.A00();
            AbstractC168947v7.A00();
            if ("".length() != 0) {
                AbstractC168947v7.A00();
            }
        }
        Context context = c1279360w.A00;
        C24750yX.A0C(context);
        builder.addAll(c170967yX.A00(context, fbUserSessionA06, heterogeneousMap, mailboxThreadSourceKey));
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        C5OI c5oi = new C5OI(immutableListBuild);
        ImmutableList immutableListBuild2 = builder.build();
        C24750yX.A0C(immutableListBuild2);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        Iterator<E> it = immutableListBuild2.iterator();
        while (it.hasNext()) {
            builder2.add((Object) ((InterfaceC165477o2) it.next()).Auy());
        }
        final ImmutableList immutableListBuild3 = builder2.build();
        C24750yX.A0C(immutableListBuild3);
        C1281461s c1281461sA02 = C1281361r.A02(new HOV(immutableListBuild3) { // from class: X.7yu
            public final ImmutableList A00;

            {
                this.A00 = immutableListBuild3;
            }

            @Override // p000X.HOV
            public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                HeterogeneousMap heterogeneousMap2 = (HeterogeneousMap) obj;
                C24750yX.A0G(heterogeneousMap2, 0);
                ImmutableList immutableList = this.A00;
                ImmutableList.Builder builder3 = ImmutableList.builder();
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    AnonymousClass289 anonymousClass289 = (AnonymousClass289) it2.next();
                    C24750yX.A0F(anonymousClass289);
                    Object objA00 = heterogeneousMap2.A00(anonymousClass289);
                    if (objA00 != null) {
                        builder3.add(objA00);
                    }
                }
                ImmutableList immutableListBuild4 = builder3.build();
                C24750yX.A0C(immutableListBuild4);
                return immutableListBuild4;
            }
        }, C112305Nx.A00, c5oi);
        C145446qi c145446qi = new C145446qi(context, fbUserSessionA06, mailboxThreadSourceKey);
        C1281561t c1281561tA01 = C1281561t.A01(c1279360w, c1281461sA02);
        C24750yX.A0G(Bundle.EMPTY, 2);
        return C130396Bp.A01(new AnonymousClass790(c1279360w, 0), c1281561tA01, C1281561t.A01(c1279360w, C1281361r.A01(c145446qi)), null, null, null, null, null, null, null, null, c1279360w, false, true, true, true, true);
    }
}
