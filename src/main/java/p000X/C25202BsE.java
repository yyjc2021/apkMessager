package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsE */
/* loaded from: classes6.dex */
public final class C25202BsE extends C1H4 {
    public static final long A0G = AbstractC165627oS.A0B();
    public static final long A0H = Double.doubleToRawLongBits(50.0d);
    public final int A00;
    public final C0X0 A01;
    public final MutableLiveData A02;
    public final AbstractC89334Eq A03;
    public final FbUserSession A04;
    public final C22648ApA A05;
    public final C22485AmP A06;
    public final BRW A07;
    public final HighlightsTabFeedLoaderState A08;
    public final C22487AmR A09;
    public final C23916BQt A0A;
    public final MigColorScheme A0B;
    public final InterfaceC36356HPh A0C;
    public final ImmutableList A0D;
    public final EDW A0E;
    public final EAE A0F;

    public C25202BsE(C0X0 c0x0, MutableLiveData mutableLiveData, AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, C22648ApA c22648ApA, C22485AmP c22485AmP, EDW edw, BRW brw, HighlightsTabFeedLoaderState highlightsTabFeedLoaderState, C22487AmR c22487AmR, EAE eae, C23916BQt c23916BQt, MigColorScheme migColorScheme, InterfaceC36356HPh interfaceC36356HPh, ImmutableList immutableList) {
        C24750yX.A0G(abstractC89334Eq, 1);
        AbstractC22363AkO.A1V(c22648ApA, brw, c22485AmP, highlightsTabFeedLoaderState, migColorScheme);
        AbstractC165637oT.A1O(mutableLiveData, c22487AmR);
        AbstractC93764aE.A15(eae, fbUserSession, edw);
        AbstractC165617oR.A1X(c23916BQt, 13, immutableList);
        this.A03 = abstractC89334Eq;
        this.A05 = c22648ApA;
        this.A07 = brw;
        this.A06 = c22485AmP;
        this.A08 = highlightsTabFeedLoaderState;
        this.A0B = migColorScheme;
        this.A0C = interfaceC36356HPh;
        this.A02 = mutableLiveData;
        this.A09 = c22487AmR;
        this.A0F = eae;
        this.A04 = fbUserSession;
        this.A0E = edw;
        this.A0A = c23916BQt;
        this.A01 = c0x0;
        this.A0D = immutableList;
        this.A00 = 45;
    }

    /* JADX WARN: Type inference failed for: r3v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v24, types: [boolean, int] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ArrayList arrayListA0t;
        C41681s6 c41681s6;
        Object next;
        String str;
        List listA0w;
        List list;
        int iIntValue;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(83094);
        C273418w c273418wA002 = C273318u.A00(16396);
        FbUserSession fbUserSession = this.A04;
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 83098);
        CRF crf = (CRF) AbstractC29061Hl.A06(fbUserSession, 82973);
        Object objA00 = C2JB.A00(c479229a, C29322Dql.A00).A00();
        C2JG c2jgA00 = C2JB.A00(c479229a, C29323Dqm.A00);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29321Dqk.A00);
        C22487AmR c22487AmR = this.A09;
        MigColorScheme migColorScheme = this.A0B;
        ImmutableList immutableList = (ImmutableList) C2J4.A00(c479229a, new C29678DwX(46, this, c479229a), new Object[]{c22487AmR, migColorScheme});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C22383Akj.A0B(c273418wA00, c479229a, 8));
        C0Es c0Es = C0Es.A00;
        C2JI.A00(c479229a, new C29678DwX(42, this, c2jgA00), new Object[]{c0Es});
        C2JI.A00(c479229a, new C29678DwX(43, c479229a, c2jgA002), new Object[]{c0Es});
        BRW brw = this.A07;
        C24750yX.A0G(brw, 0);
        BRW brw2 = crf.A00;
        if (brw2 != null) {
            arrayListA0t = AnonymousClass001.A0t();
            List list2 = brw.A00;
            C0QV c0qvA11 = AbstractC12100Xa.A11(list2);
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(c0qvA11));
            Iterator it = c0qvA11.iterator();
            while (it.hasNext()) {
                C0BU c0bu = (C0BU) it.next();
                C18N.A1N(((HighlightsFeedContent) c0bu.A01).A0O, linkedHashMapA0s, c0bu.A00);
            }
            List list3 = brw2.A00;
            int i = 0;
            for (Object obj : list3) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj;
                Number number = (Number) linkedHashMapA0s.get(highlightsFeedContent.A0O);
                if (number == null || (iIntValue = number.intValue()) == -1 || iIntValue != i) {
                    arrayListA0t.add(highlightsFeedContent);
                }
                i = i2;
            }
            if (list3.isEmpty()) {
                arrayListA0t.addAll(list2);
            }
            arrayListA0t.isEmpty();
        } else {
            arrayListA0t = null;
        }
        brw.A00();
        BRW brw3 = crf.A00;
        if (brw3 != null && (list = brw3.A00) != null) {
            list.size();
        }
        brw.A00.size();
        if (arrayListA0t != null) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(((HighlightsFeedContent) it2.next()).A0O);
            }
            arrayListA1R.size();
        }
        crf.A00 = brw;
        HighlightsFeedContent highlightsFeedContent2 = (HighlightsFeedContent) AbstractC12100Xa.A0V(brw.A00);
        if (highlightsFeedContent2 != null && (str = highlightsFeedContent2.A0a) != null && (listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) != null) {
            AbstractC12100Xa.A0a(listA0w, 0);
        }
        List list4 = brw.A00;
        if (list4 != null) {
            list4.size();
        }
        HighlightsTabFeedLoaderState highlightsTabFeedLoaderState = this.A08;
        Integer num = highlightsTabFeedLoaderState.A01;
        Integer num2 = C0RG.A00;
        if (num == num2 && brw.equals(BRW.A01)) {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A01, true, 2), C0RG.A07, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190083)), C0RG.A0C, 0, A0H);
            C41681s6 c41681s62 = c479229a.A06;
            return AbstractC165607oQ.A0Z(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null), c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA00);
        }
        Integer num3 = C0RG.A01;
        if (num == num3 && brw.equals(BRW.A01)) {
            ((C27496Cw8) c29931LmA0L.get()).A00(0);
            ((C27432Cuz) C272118f.A01(82974)).A00(null);
            long j = C25110Bqd.A0A;
            C22648ApA c22648ApA = this.A05;
            C22711AqC c22711AqC = (C22711AqC) C273418w.A0D(c273418wA00);
            EAE eae = this.A0F;
            InterfaceC36356HPh interfaceC36356HPh = this.A0C;
            MutableLiveData mutableLiveData = this.A02;
            C24750yX.A0G(migColorScheme, 1);
            AbstractC22363AkO.A0u(3, c22648ApA, c22711AqC, c22487AmR, immutableList);
            AbstractC93744aC.A1L(eae, 7, mutableLiveData);
            C25110Bqd c25110Bqd = new C25110Bqd();
            c25110Bqd.A07 = migColorScheme;
            c25110Bqd.A03 = highlightsTabFeedLoaderState;
            c25110Bqd.A02 = c22648ApA;
            c25110Bqd.A04 = c22711AqC;
            c25110Bqd.A05 = c22487AmR;
            c25110Bqd.A09 = immutableList;
            c25110Bqd.A06 = eae;
            c25110Bqd.A08 = interfaceC36356HPh;
            c25110Bqd.A01 = fbUserSession;
            c25110Bqd.A00 = mutableLiveData;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c25110Bqd;
        }
        C41681s6 c41681s63 = c479229a.A06;
        EAE eae2 = this.A0F;
        InterfaceC36356HPh interfaceC36356HPh2 = this.A0C;
        Object objA0D = C273418w.A0D(c273418wA00);
        C22485AmP c22485AmP = this.A06;
        TE1 te1 = ((TA1) C1Y5.A00("com_facebook_messaging_highlightstab_components_plugins_interfaces_feedsection_HighlightsTabFeedSectionInterfaceSpec", "All", new Object[]{c41681s63, migColorScheme, c22487AmR, immutableList, eae2, interfaceC36356HPh2, objA0D, brw, c22485AmP, c120855moA00, fbUserSession, this.A02, objA00, this.A0E, this.A0A, this.A01})).A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = te1.A0D;
        c1ye.A05("messaging.highlightstab.components.feedsection.HighlightsTabFeedSectionInterfaceSpec", "getComponent");
        try {
            int i3 = te1.A00;
            int i4 = i3;
            if (i3 == -1) {
                ?? A1N = AnonymousClass001.A1N(TE1.A00(te1) ? 1 : 0);
                te1.A00 = A1N;
                i4 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i4);
            if (TE1.A00(te1)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.highlightstab.components.feedsection.highlightstabstoriessection.HighlightsTabStoriesSectionImplementation", "getComponent");
                try {
                    try {
                        throw AnonymousClass001.A0R("colorScheme");
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i5 = te1.A00;
                int i6 = i5;
                if (i5 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(TE1.A00(te1) ? 1 : 0);
                    te1.A00 = A1N2;
                    i6 = A1N2;
                }
                if (size >= i6) {
                    break;
                }
                arrayListA0u.add(null);
            }
            c1ye.A00();
            List listA0j = AbstractC12100Xa.A0j(arrayListA0u);
            long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190014);
            C03R[] c03rArrA1b = AbstractC93754aD.A1b(InterfaceC36356HPh.class, interfaceC36356HPh2);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s63);
            C18O.A1L(c22485AmP, 2, migColorScheme);
            C24239Bca c24239Bca = new C24239Bca();
            c24239Bca.A00 = fbUserSession;
            c24239Bca.A01 = c22485AmP;
            c24239Bca.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24239Bca);
            int iAeB = migColorScheme.AeB();
            int iB7L = migColorScheme.B7L();
            AbstractC89334Eq abstractC89334Eq = this.A03;
            C27096Con c27096Con = new C27096Con(new C29678DwX(44, this, crf), 0);
            long j2 = A0G;
            long jA04 = AbstractC165617oR.A04();
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(jA04), AbstractC22352AkD.A0f(j2), AbstractC22352AkD.A0f(j2));
            Integer numValueOf = Integer.valueOf(iAeB);
            Integer numValueOf2 = Integer.valueOf(iB7L);
            E55 e55 = new E55(1, listA0j, brw);
            C29678DwX c29678DwX = new C29678DwX(45, this, c120855moA00);
            C22496Ama c22496AmaA00 = C22496Ama.A00(c273418wA002, this, c120855moA00, 35);
            E55 e552 = new E55(2, c120855moA00, c2jgA00);
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s64 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s64);
            AnonymousClass655.A02(anonymousClass655A0Y, listA0j, C29871Dzq.A00, E4W.A00);
            List list5 = brw.A00;
            AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A0m(list5), C29872Dzr.A00, new E49(14, c120855moA00, brw, this, c273418wA00));
            boolean zAreEqual = C24750yX.areEqual(highlightsTabFeedLoaderState.A00, true);
            C29Y c29y2 = C29X.A02;
            C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num3, 1.0f, 1);
            if (zAreEqual) {
                C29X c29xA0d = AbstractC165607oQ.A0d(null, c61672qwA0q);
                c41681s6 = anonymousClass655A0Y.A00;
                AnonymousClass655.A00(AbstractC22363AkO.A0H(c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0d), anonymousClass655A0Y, null, false);
            } else {
                C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165607oQ.A0d(null, c61672qwA0q), new C50192Ix(num2, function1A01), 0, jA05);
                c41681s6 = anonymousClass655A0Y.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
                AbstractC22358AkJ.A1P(c2heA0p, AbstractC480029j.A08(c2h4A0V2, 2132022250));
                c2heA0p.A2p(migColorScheme);
                c2heA0p.A2v(true);
                c2heA0p.A01.A0E = AbstractC43861wL.A03;
                AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
                AnonymousClass655.A00(C2H5.A0a(c41681s6, c2h4A0V2, c29xA0L), anonymousClass655A0Y, null, false);
            }
            int i7 = this.A00;
            if (i7 > 0) {
                AnonymousClass655.A00(C2H5.A0q(c41681s6, AbstractC165637oT.A0J(null, i7, 0)), anonymousClass655A0Y, null, false);
            }
            c2h4A0V.A00(new C120995n2(c4fk, c23198AyqA00, null, abstractC89334Eq, null, null, null, AnonymousClass657.A06(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c120855moA00, c27096Con, null, null, null, null, null, null, null, null, null, numValueOf, numValueOf2, null, c22496AmaA00, c29678DwX, e55, e552, true, true, true, true, true, false, false));
            C31879Euw c31879EuwA05 = C32035Exv.A05(c41681s64);
            EnumC25900CIy enumC25900CIy = EnumC25900CIy.A03;
            C23908BQl c23908BQl = new C23908BQl();
            c23908BQl.A09 = enumC25900CIy;
            c23908BQl.A00 = 0;
            c23908BQl.A06 = 0;
            c23908BQl.A08 = -1L;
            c23908BQl.A03 = -1;
            c23908BQl.A01 = -1;
            c23908BQl.A07 = -1L;
            c23908BQl.A02 = -1;
            c23908BQl.A05 = -1;
            c23908BQl.A04 = -1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C25817CEd c25817CEd = new C25817CEd();
            c25817CEd.A00 = c23908BQl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c31879EuwA05.A2P(c25817CEd);
            c31879EuwA05.A0R();
            c31879EuwA05.A0Q();
            C2YA c2yaA0V = AbstractC22352AkD.A0V(AbstractC165617oR.A0H(c31879EuwA05.A2N(), c41681s63, c2h4A0V), c03rArrA1b, null);
            ((C27496Cw8) c29931LmA0L.get()).A00(list5.size());
            HighlightsFeedContent highlightsFeedContentA00 = brw.A00();
            Integer num4 = highlightsFeedContentA00 != null ? highlightsFeedContentA00.A0A : null;
            Iterator<E> it3 = CLI.A00.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                int i8 = ((CLI) next).value;
                if (num4 != null && i8 == num4.intValue()) {
                    break;
                }
            }
            CLI cli = (CLI) next;
            C27432Cuz c27432Cuz = (C27432Cuz) C272118f.A01(82974);
            list5.size();
            c27432Cuz.A00(cli);
            return c2yaA0V;
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }
}
