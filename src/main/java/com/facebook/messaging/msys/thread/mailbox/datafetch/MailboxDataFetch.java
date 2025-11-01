package com.facebook.messaging.msys.thread.mailbox.datafetch;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC16250gj;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass610;
import p000X.AnonymousClass611;
import p000X.AnonymousClass790;
import p000X.C112095Na;
import p000X.C112295Nw;
import p000X.C112305Nx;
import p000X.C120195lY;
import p000X.C1279360w;
import p000X.C1279460y;
import p000X.C1279560z;
import p000X.C1279661a;
import p000X.C1279761b;
import p000X.C1279861c;
import p000X.C1279961d;
import p000X.C1280061e;
import p000X.C1280161f;
import p000X.C1280261g;
import p000X.C1280361h;
import p000X.C1280461i;
import p000X.C1280561j;
import p000X.C1280761l;
import p000X.C1280861m;
import p000X.C1281061o;
import p000X.C1281361r;
import p000X.C1281561t;
import p000X.C130336Bh;
import p000X.C130396Bp;
import p000X.C130456Bz;
import p000X.C133806Qf;
import p000X.C188588uj;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C201039gG;
import p000X.C22417AlH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C28356DVz;
import p000X.C29931Lm;
import p000X.C4XT;
import p000X.C59177Tjf;
import p000X.C5LG;
import p000X.C5NY;
import p000X.C5O2;
import p000X.C5OI;
import p000X.C61K;
import p000X.C61L;
import p000X.C61M;
import p000X.C61O;
import p000X.C61S;
import p000X.C61T;
import p000X.C61U;
import p000X.C61V;
import p000X.C61W;
import p000X.C67F;
import p000X.C67G;
import p000X.C6BA;
import p000X.C6C7;
import p000X.C6C9;
import p000X.C6CA;
import p000X.C6CB;
import p000X.C7VZ;
import p000X.C9WW;
import p000X.CH1;
import p000X.EnumC680238d;
import p000X.HOV;
import p000X.InterfaceC162817jQ;
import p000X.InterfaceC164817mo;

/* loaded from: classes4.dex */
public final class MailboxDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A01;
    public C120195lY A02;
    public C1279360w A03;

    public static MailboxDataFetch create(C1279360w c1279360w, C120195lY c120195lY) {
        MailboxDataFetch mailboxDataFetch = new MailboxDataFetch();
        mailboxDataFetch.A03 = c1279360w;
        mailboxDataFetch.A01 = c120195lY.A01;
        mailboxDataFetch.A00 = c120195lY.A00;
        mailboxDataFetch.A02 = c120195lY;
        return mailboxDataFetch;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x022e  */
    @Override // p000X.C4XT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC164817mo A01() {
        InterfaceC164817mo interfaceC164817moA01;
        C1281561t c1281561tA01;
        final C1279360w c1279360w = this.A03;
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A01;
        ViewerContext viewerContext = this.A00;
        C24750yX.A0G(c1279360w, 0);
        C24750yX.A0G(mailboxThreadSourceKey, 1);
        C24750yX.A0G(viewerContext, 2);
        final FbUserSession fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
        final ThreadKey threadKey = mailboxThreadSourceKey.A00;
        C112295Nw c112295Nw = new C112295Nw(fbUserSessionA06, mailboxThreadSourceKey);
        C24750yX.A0G(fbUserSessionA06, 1);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSessionA06, 82917);
        C1279560z c1279560z = (C1279560z) AbstractC29061Hl.A06(fbUserSessionA06, 69021);
        AnonymousClass610 anonymousClass610 = (AnonymousClass610) AbstractC29061Hl.A06(fbUserSessionA06, 82919);
        final AnonymousClass611 anonymousClass611 = (AnonymousClass611) AbstractC272018e.A05(69027);
        final C61K c61k = (C61K) AbstractC29061Hl.A06(fbUserSessionA06, 83303);
        final C61L c61l = (C61L) AbstractC272018e.A05(66184);
        final C61M c61m = (C61M) AbstractC272018e.A05(83295);
        final C61O c61oAid = c1279560z.Aid(threadKey);
        C61S c61s = (C61S) AbstractC29061Hl.A06(fbUserSessionA06, 82918);
        Context context = c1279360w.A00;
        C24750yX.A0C(context);
        C5NY c5ny = new C5NY(context, fbUserSessionA06, mailboxThreadSourceKey);
        C1279460y c1279460y = new C1279460y(context, fbUserSessionA06, mailboxThreadSourceKey);
        C61T c61t = (C61T) AbstractC29061Hl.A06(fbUserSessionA06, 82915);
        C61U c61u = (C61U) AbstractC29061Hl.A06(fbUserSessionA06, 82916);
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(2342163838239130504L)) {
            C61V c61v = (C61V) AbstractC29061Hl.A06(fbUserSessionA06, 69028);
            ((C19p) C272118f.A01(66011)).A06(viewerContext);
            interfaceC164817moA01 = C1281561t.A01(c1279360w, C1281361r.A02(c61v.AXh(threadKey), c61v.AfB(threadKey), c61v.Aid(threadKey)));
        } else {
            C1279961d c1279961d = (C1279961d) AbstractC29061Hl.A06(fbUserSessionA06, 69468);
            C1280061e c1280061e = (C1280061e) AbstractC29061Hl.A06(fbUserSessionA06, 83160);
            C1279661a c1279661a = (C1279661a) AbstractC29061Hl.A06(fbUserSessionA06, 68556);
            C1279761b c1279761b = (C1279761b) AbstractC29061Hl.A06(fbUserSessionA06, 68552);
            C1279861c c1279861c = (C1279861c) AbstractC29061Hl.A06(fbUserSessionA06, 68554);
            C9WW c9ww = (C9WW) AbstractC29061Hl.A06(fbUserSessionA06, 68613);
            C1280361h c1280361h = (C1280361h) AbstractC29061Hl.A06(fbUserSessionA06, 68560);
            AbstractC272018e.A05(69003);
            boolean zA00 = C1280461i.A00(fbUserSessionA06, threadKey);
            C133806Qf c133806Qf = (C133806Qf) AbstractC29061Hl.A06(fbUserSessionA06, 69190);
            C61W c61w = (C61W) AbstractC29061Hl.A06(fbUserSessionA06, 68995);
            C1280161f c1280161f = (C1280161f) AbstractC29061Hl.A06(fbUserSessionA06, 69012);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36323655113855519L);
            boolean zA02 = ((C1280261g) AbstractC272018e.A05(68561)).A02();
            boolean zA002 = ((C1280561j) AbstractC272018e.A05(68511)).A00(fbUserSessionA06, threadKey);
            AbstractC272018e.A05(69015);
            if (!threadKey.A1R()) {
                boolean z = threadKey.A15();
                boolean zA01 = ((C1280861m) C272118f.A01(68555)).A01(context, fbUserSessionA06, threadKey);
                C272118f.A01(68537);
                boolean zA003 = C1281061o.A00(threadKey);
                C5O2 c5o2Aid = c1279861c.Aid(threadKey);
                C5O2 c5o2Aid2 = c1280361h.Aid(threadKey);
                C5O2 c5o2Aid3 = c133806Qf.Aid(threadKey);
                C5O2 c5o2Aid4 = c9ww.Aid(threadKey);
                C5O2 c5o2Aid5 = ((C67F) AbstractC29061Hl.A06(fbUserSessionA06, 68553)).Aid(threadKey);
                C5O2 c5o2Aid6 = ((C1280761l) AbstractC29061Hl.A06(fbUserSessionA06, 69005)).Aid(threadKey);
                C5O2 c5o2Aid7 = ((C67G) AbstractC29061Hl.A06(fbUserSessionA06, 68558)).Aid(threadKey);
                C5O2 c5o2Aid8 = ((C188588uj) AbstractC29061Hl.A06(fbUserSessionA06, 68614)).Aid(threadKey);
                C5O2 c5o2A00 = C7VZ.A00(fbUserSessionA06, threadKey);
                ArrayList arrayListA1E = AbstractC16250gj.A1E(c5o2Aid);
                if (zA02) {
                    arrayListA1E.add(c5o2Aid2);
                }
                if (zA1X) {
                    arrayListA1E.add(c5o2Aid4);
                }
                if (zA00) {
                    arrayListA1E.add(c5o2Aid3);
                }
                if (zA002) {
                    arrayListA1E.add(c5o2Aid5);
                }
                arrayListA1E.add(c5o2Aid6);
                if (z) {
                    arrayListA1E.add(c5o2Aid7);
                }
                if (zA01) {
                    arrayListA1E.add(c5o2Aid8);
                }
                if (zA003) {
                    arrayListA1E.add(c5o2A00);
                }
                interfaceC164817moA01 = C130396Bp.A01(new C28356DVz(c1279360w, c5o2Aid.A00, c5o2Aid3.A00, c5o2Aid2.A00, c5o2Aid4.A00, c5o2Aid5.A00, c5o2Aid6.A00, c5o2Aid7.A00, c5o2Aid8.A00, c5o2A00.A00), C1281561t.A01(c1279360w, C1281361r.A02(C130336Bh.A00, C112305Nx.A00, new C5OI(C18N.A0d(arrayListA1E)))), C1281361r.A00(threadKey, c1279360w, c1279961d, c1279961d.Aid(threadKey)), C1281361r.A00(threadKey, c1279360w, c1279761b, c1279761b.Aid(threadKey)), C1281361r.A00(threadKey, c1279360w, c1279661a, c1279661a.Aid(threadKey)), C1281361r.A00(threadKey, c1279360w, c61w, c61w.Aid(threadKey)), C1281361r.A00(threadKey, c1279360w, c1280161f, c1280161f.Aid(threadKey)), C1281361r.A00(threadKey, c1279360w, c1280061e, c1280061e.Aid(threadKey)), null, null, null, c1279360w, true, true, true, true, true);
            }
        }
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA012 = C1281561t.A01(c1279360w, C1281361r.A02(c1279460y.AXh(threadKey), c1279460y.AfB(threadKey), c1279460y.Aid(threadKey)));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C130396Bp c130396BpA01 = C130396Bp.A01(new AnonymousClass790(c1279360w, 2), C1281561t.A01(c1279360w, C1281361r.A02(c112295Nw.AXh(threadKey), c112295Nw.AfB(threadKey), c112295Nw.Aid(threadKey))), c1281561tA012, null, null, null, null, null, null, null, null, c1279360w, true, false, true, true, true);
        if (threadKey.A15()) {
            C272118f.A01(82231);
            if (C5LG.A00(((C19p) C272118f.A01(66011)).A06(viewerContext))) {
                ((C19p) C272118f.A01(66011)).A06(viewerContext);
                CH1 ch1 = (CH1) c29931Lm.get();
                c130396BpA01 = C130396Bp.A01(new C22417AlH(threadKey, c1279360w, 0), C1281361r.A00(threadKey, c1279360w, ch1, ch1.Aid(threadKey)), c130396BpA01, null, null, null, null, null, null, null, null, c1279360w, true, false, true, true, true);
            }
        }
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C130396Bp c130396BpA012 = C130396Bp.A01(new C22417AlH(threadKey, c1279360w, 1), C1281561t.A01(c1279360w, C1281361r.A02((HOV) C273318u.A05(context, 67174), new C130456Bz(), ((C112095Na) AbstractC29061Hl.A06(fbUserSessionA06, 68019)).A00(mailboxThreadSourceKey))), c130396BpA01, null, null, null, null, null, null, null, null, c1279360w, true, false, true, true, true);
        final C6BA c6ba = C6BA.A00;
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA013 = C1281561t.A01(c1279360w, C1281361r.A02(c1279560z.AXh(threadKey), c1279560z.AfB(threadKey), c61oAid));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA014 = C1281561t.A01(c1279360w, C1281361r.A02(anonymousClass610.AXh(threadKey), anonymousClass610.AfB(threadKey), anonymousClass610.Aid(threadKey)));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA015 = C1281561t.A01(c1279360w, C1281361r.A02((HOV) AbstractC272018e.A05(68730), C6C7.A00, c61s.Aid(threadKey)));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        AbstractC272018e.A05(68984);
        C1281561t c1281561tA016 = C1281561t.A01(c1279360w, C1281361r.A02(C6CA.A00, C6CB.A00, new C6C9(fbUserSessionA06, FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02)));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA017 = C1281561t.A01(c1279360w, C1281361r.A02(c61t.AXh(threadKey), c61t.AfB(threadKey), c61t.Aid(threadKey)));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA018 = C1281561t.A01(c1279360w, C1281361r.A02(c61u.AXh(threadKey), c61u.AfB(threadKey), c61u.Aid(threadKey)));
        ((C19p) C272118f.A01(66011)).A06(viewerContext);
        C1281561t c1281561tA019 = C1281561t.A01(c1279360w, C1281361r.A02(c5ny.AXh(threadKey), c5ny.AfB(threadKey), c5ny.Aid(threadKey)));
        if (threadKey.A18()) {
            ((C19p) C272118f.A01(66011)).A06(viewerContext);
            c1281561tA01 = C1281561t.A01(c1279360w, C1281361r.A02(C130336Bh.A00, C112305Nx.A00, ((C201039gG) AbstractC29061Hl.A06(fbUserSessionA06, 69387)).A00(context, mailboxThreadSourceKey)));
        } else {
            c1281561tA01 = null;
        }
        C130396Bp c130396BpA013 = C130396Bp.A01(new InterfaceC162817jQ() { // from class: X.6CD
            /* JADX WARN: Removed duplicated region for block: B:18:0x00e4 A[PHI: r4
              0x00e4: PHI (r4v4 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v5 java.lang.Integer) binds: [B:17:0x00e2, B:15:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // p000X.InterfaceC162817jQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object AHC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                Integer num2;
                C6CW c6cw;
                C61Z c61z;
                C6CW c6cw2;
                C6CO c6co = (C6CO) obj;
                C5OA c5oa = (C5OA) obj8;
                C130386Bn c130386Bn = (C130386Bn) obj9;
                C1279360w c1279360w2 = c1279360w;
                C6BA c6ba2 = c6ba;
                ThreadKey threadKey2 = threadKey;
                FbUserSession fbUserSession = fbUserSessionA06;
                C61L c61l2 = c61l;
                InterfaceC163977lN interfaceC163977lN = c61oAid;
                InterfaceC163997lP interfaceC163997lP = anonymousClass611;
                C61K c61k2 = c61k;
                C61M c61m2 = c61m;
                C24750yX.A0G(c6ba2, 1);
                C24750yX.A0G(c61l2, 4);
                C24750yX.A0G(interfaceC163997lP, 6);
                C24750yX.A0G(c61k2, 7);
                C24750yX.A0G(c61m2, 8);
                C24750yX.A0G(c5oa, 16);
                C24750yX.A0G(c130386Bn, 17);
                C6CR c6cr = C6CR.A00;
                Context context2 = c1279360w2.A00;
                C24750yX.A0C(context2);
                ArrayList arrayListA04 = c6cr.A04(c130386Bn, (List) obj2, (Map) obj3, new C186648qN(interfaceC163977lN, 24), threadKey2.A13());
                Capabilities capabilitiesAe2 = c130386Bn.Ae2();
                C24750yX.A0C(capabilitiesAe2);
                List listA01 = C6CR.A01(context2, fbUserSession, (C186238pf) obj6, (C186278pj) obj7, (C186398pv) obj4, threadKey2, c61m2, c6ba2, capabilitiesAe2, (C6CQ) obj10, interfaceC163997lP, c61k2, c6co, arrayListA04, C6CS.A00(c130386Bn), (Map) obj5);
                Iterator it = listA01.iterator();
                boolean z2 = false;
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((C131016Ek) ((InterfaceC21908AcS) it.next())).A01.A05) {
                        break;
                    }
                    i++;
                }
                if (c6co == null || (c61z = c6co.A05) == null || (c6cw2 = (C6CW) c61z.A00) == null || (num2 = c6cw2.A00) == null) {
                    num2 = C0RG.A00;
                    if (c6co != null) {
                        C61Z c61z2 = c6co.A05;
                        if (c61z2 != null && (c6cw = (C6CW) c61z2.A00) != null) {
                            z2 = c6cw.A03;
                        }
                    }
                }
                C130556Cj c130556Cj = new C130556Cj();
                c130556Cj.A09 = new C130566Ck(num2, i, z2);
                C130556Cj.A00(c130556Cj, "anchoredMessageParams");
                c130556Cj.A0B = listA01;
                c130556Cj.A0A = c130386Bn.A0E;
                c130556Cj.A00 = c130386Bn.A00;
                C130586Cm c130586CmBJ4 = c130386Bn.BJ4();
                c130556Cj.A08 = c130586CmBJ4;
                String str = "threadReadState";
                C130586Cm c130586Cm = c130586CmBJ4;
                if (c130586CmBJ4 != null) {
                    C130556Cj.A00(c130556Cj, "threadReadState");
                    c130556Cj.A01 = c130386Bn.A02;
                    c130556Cj.A02 = c130386Bn.A03;
                    c130556Cj.A05 = capabilitiesAe2;
                    C130556Cj.A00(c130556Cj, "capabilities");
                    c130556Cj.A04 = c5oa;
                    InterfaceC22186AhF interfaceC22186AhFAwd = c130386Bn.Awd();
                    c130556Cj.A07 = interfaceC22186AhFAwd;
                    str = "loadMoreData";
                    c130586Cm = interfaceC22186AhFAwd;
                    if (interfaceC22186AhFAwd != null) {
                        C130556Cj.A00(c130556Cj, "loadMoreData");
                        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                        C35821gg c35821ggA00 = C35811gf.A00();
                        ((C130596Cn) C1Y5.A00("com_facebook_messaging_msys_thread_plugins_interfaces_processor_ProcessorMetadataFactoryInterfaceSpec", "All", new Object[]{context2, fbUserSession, threadKey2})).A00.A00(c35821ggA00, c130386Bn);
                        c130556Cj.A06 = c35821ggA00.A00();
                        C130556Cj.A00(c130556Cj, "metadata");
                        c130556Cj.A03 = threadKey2;
                        return new C130686Cw(c130556Cj);
                    }
                }
                C2N6.A07(c130586Cm, str);
                throw C0RU.createAndThrow();
            }
        }, interfaceC164817moA01, c1281561tA013, c1281561tA014, c1281561tA015, c1281561tA016, c1281561tA017, c1281561tA018, c1281561tA019, c130396BpA012, c1281561tA01, c1279360w, true, true, true, false, false);
        if (!mobileConfigUnsafeContext.Ac4(36320829025305478L)) {
            return c130396BpA013;
        }
        C24750yX.A0F(c130396BpA013);
        return new C59177Tjf(c130396BpA013);
    }
}
