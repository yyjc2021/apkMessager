package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.nativepagereply.plugins.toolstab.tabcontent.BusinessToolsTabContentImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.systrace.Systrace;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62902sy implements InterfaceC878747m {

    /* renamed from: $t */
    public final int f210$t;
    public final Object A00;

    public C62902sy(Object obj, int i) {
        this.f210$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878747m
    public void C6m() {
        if (this.f210$t == 0) {
            C35541gA c35541gA = ((C35521g8) this.A00).A07;
            C02M.A05("InboxLoaderCoordinator.onFragmentInvisible", 757362375);
            try {
                c35541gA.A0K = false;
                C35651gL c35651gL = c35541gA.A01;
                if (c35651gL == null) {
                    C24750yX.A0O("itemSupplierPluginLifecycle");
                    throw C0RU.createAndThrow();
                }
                c35651gL.A01();
                C02M.A00(-149589213);
                return;
            } catch (Throwable th) {
                C02M.A00(494568735);
                throw th;
            }
        }
        C33891cx c33891cx = (C33891cx) this.A00;
        C42251tM c42251tM = c33891cx.A0B;
        if (c42251tM == null) {
            throw AnonymousClass001.A0O();
        }
        c42251tM.A02.A16(false);
        ListenableFuture listenableFuture = c33891cx.A0E;
        if (listenableFuture != null && !listenableFuture.isDone()) {
            listenableFuture.cancel(true);
            c33891cx.A0E = null;
        }
        C40171pA c40171pA = c33891cx.A05;
        if (c40171pA != null) {
            Iterator it = c40171pA.A03.A00.iterator();
            while (it.hasNext()) {
                C4C0 c4c0A00 = C40171pA.A00(c40171pA, it);
                if (c4c0A00 != null) {
                    c4c0A00.A03(c40171pA.A00, c40171pA.A01);
                }
            }
        }
        C42301tT c42301tT = c33891cx.A08;
        if (c42301tT != null) {
            c42301tT.A03(C18O.A0B(c33891cx), c33891cx.A0g);
        }
        if (!((C41121qz) C273418w.A0D(c33891cx.A0U)).A00()) {
            ((C4C0) C273418w.A0D(c33891cx.A0Z)).A03(C18O.A0B(c33891cx), c33891cx.A0g);
        }
        C42261tN c42261tN = c33891cx.A04;
        if (c42261tN != null) {
            c42261tN.A03(C18O.A0B(c33891cx), c33891cx.A0g);
        }
        C273418w.A0G(c33891cx.A0V);
        C0K4 c0k4 = c33891cx.A0i;
        if (C18N.A1X(C1CO.A0A((FbUserSession) c0k4.getValue()), 36323646523920755L)) {
            ((C4C0) c33891cx.A0j.getValue()).A03((FbUserSession) c0k4.getValue(), c33891cx.A0g);
        }
        C34761eg c34761eg = c33891cx.A09;
        if (c34761eg != null) {
            c34761eg.A01();
        }
    }

    @Override // p000X.InterfaceC878747m
    public void C6q() {
        if (this.f210$t == 0) {
            C35541gA c35541gA = ((C35521g8) this.A00).A07;
            C02M.A05("InboxLoaderCoordinator.onFragmentVisible", 305297765);
            try {
                c35541gA.A0K = true;
                C35651gL c35651gL = c35541gA.A01;
                if (c35651gL == null) {
                    C24750yX.A0O("itemSupplierPluginLifecycle");
                    throw C0RU.createAndThrow();
                }
                c35651gL.A04();
                C02M.A00(-1620889149);
                return;
            } catch (Throwable th) {
                C02M.A00(1115763480);
                throw th;
            }
        }
        final C33891cx c33891cx = (C33891cx) this.A00;
        C34851ep c34851epA05 = ((C34771eh) C273418w.A0D(c33891cx.A0c)).A05(c33891cx.requireContext());
        C34851ep c34851ep = c33891cx.A07;
        if (c34851ep == null) {
            C24750yX.A0O("tabConfiguration");
            throw C0RU.createAndThrow();
        }
        if (!c34851ep.equals(c34851epA05)) {
            c33891cx.A07 = c34851epA05;
            int iIndexOf = c34851epA05.A00.indexOf(EnumC34711eb.A0A);
            c33891cx.A01 = iIndexOf;
            c33891cx.A00 = iIndexOf;
            C33891cx.A0C(null, c33891cx);
        }
        C34761eg c34761eg = c33891cx.A09;
        if (c34761eg != null) {
            c34761eg.A00();
        }
        Runnable runnable = new Runnable() { // from class: X.1yy
            public static final String __redex_internal_original_name = "M4TabNavigationFragment$subscribeToBadgeChangesCriticalPathAware$subscribeToBadgeChangesRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C33891cx c33891cx2 = c33891cx;
                C02M.A05("M4TabNavigationFragment.subscribeToBadgeChanges", -1369240681);
                try {
                    C40171pA c40171pA = c33891cx2.A05;
                    if (c40171pA != null) {
                        Iterator it = c40171pA.A03.A00.iterator();
                        while (it.hasNext()) {
                            C4C0 c4c0A00 = C40171pA.A00(c40171pA, it);
                            if (c4c0A00 != null) {
                                c4c0A00.A04(c40171pA.A00, c40171pA.A01);
                            }
                        }
                    }
                    C42301tT c42301tT = c33891cx2.A08;
                    if (c42301tT != null) {
                        c42301tT.A04(C18O.A0B(c33891cx2), c33891cx2.A0g);
                    }
                    if (!((C41121qz) C273418w.A0D(c33891cx2.A0U)).A00()) {
                        ((C4C0) C273418w.A0D(c33891cx2.A0Z)).A04(C18O.A0B(c33891cx2), c33891cx2.A0g);
                    }
                    C46221Lu6 c46221Lu6 = c33891cx2.A03;
                    if (c46221Lu6 != null) {
                        c46221Lu6.A04(C18O.A0B(c33891cx2), c33891cx2.A0g);
                    }
                    C42261tN c42261tN = c33891cx2.A04;
                    if (c42261tN != null) {
                        c42261tN.A04(C18O.A0B(c33891cx2), c33891cx2.A0g);
                    }
                    C273418w.A0G(c33891cx2.A0V);
                    C0K4 c0k4 = c33891cx2.A0i;
                    if (C18N.A1X(C1CO.A0A((FbUserSession) c0k4.getValue()), 36323646523920755L)) {
                        ((C57122h6) c33891cx2.A0j.getValue()).A04((FbUserSession) c0k4.getValue(), c33891cx2.A0g);
                    }
                    if (c33891cx2.A0B != null) {
                        C33891cx.A0G(c33891cx2);
                        C33891cx.A0F(c33891cx2);
                    }
                    C02M.A00(-578830093);
                } catch (Throwable th2) {
                    C02M.A00(-423100310);
                    throw th2;
                }
            }
        };
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        C0M4 c0m4 = c33891cx.A0S.A00;
        C1IT c1it = (C1IT) c0m4.get();
        c1i7.A01 = runnable;
        c1i7.A03("UpdateTabBar");
        c33891cx.A0i.getValue();
        c1i7.A02(C18N.A1X(C1CO.A08(), 2342165281348406050L) ? "UiIdle" : "ForUiThread");
        c33891cx.A0E = c1it.A03(c1i7.A01(), "None");
        C42251tM c42251tM = c33891cx.A0B;
        if (c42251tM == null) {
            throw AnonymousClass001.A0O();
        }
        c42251tM.A02.A16(true);
        C33891cx.A0I(c33891cx, false);
        C1I7 c1i72 = (C1I7) AbstractC272018e.A05(67032);
        C1IT c1it2 = (C1IT) c0m4.get();
        c1i72.A01 = new Runnable() { // from class: X.1yz
            public static final String __redex_internal_original_name = "M4TabNavigationFragment$logTabImpressionsCriticalPathAware$1";

            @Override // java.lang.Runnable
            public final void run() {
                C33891cx c33891cx2 = c33891cx;
                C02M.A05("M4TabNavigationFragment.logTabImpressions", 699436428);
                try {
                    C34851ep c34851ep2 = c33891cx2.A07;
                    if (c34851ep2 == null) {
                        C24750yX.A0O("tabConfiguration");
                        throw C0RU.createAndThrow();
                    }
                    for (EnumC34711eb enumC34711eb : c34851ep2.A00) {
                        C34551e9 c34551e9A06 = c33891cx2.A0A;
                        if (c34551e9A06 == null) {
                            c34551e9A06 = C33891cx.A06(c33891cx2);
                        }
                        String str = enumC34711eb.tabFinderKey;
                        C34541e8 c34541e8 = c34551e9A06.A00.A00;
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        C1YE c1ye = c34541e8.A0O;
                        c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "logTabImpression");
                        try {
                            if (str.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                                C18O.A16(c1ye, "logTabImpression", atomicInteger);
                                try {
                                    try {
                                        BusinessToolsTabContentImplementation businessToolsTabContentImplementation = c34541e8.A09;
                                        C273418w.A0G(businessToolsTabContentImplementation.A03);
                                        FbUserSession fbUserSession = businessToolsTabContentImplementation.A01;
                                        C32150Ezq c32150Ezq = businessToolsTabContentImplementation.A04;
                                        Integer numValueOf = c32150Ezq != null ? Integer.valueOf(c32150Ezq.A00) : null;
                                        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_business_tools_tab_tab_button_impression");
                                        if (c62112rgA0A.isSampled()) {
                                            C62112rg.A06(c62112rgA0A, "biim_tools_tab");
                                            C66612zp c66612zp = new C66612zp();
                                            c66612zp.A06("badge_number", numValueOf != null ? C18O.A0b(numValueOf) : null);
                                            C62112rg.A03(c66612zp, c62112rgA0A, fbUserSession);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th2) {
                                    C18P.A18(c1ye);
                                    throw th2;
                                }
                            } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation", "logTabImpression");
                                AbstractC122415pY.A00(C2KL.ONE_PX_IMPRESSION, Long.valueOf(((JewelDataProvider) c34541e8.A05.A02.A00.get()).A07()));
                            } else {
                                c1ye.A00();
                            }
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                        } catch (Throwable th3) {
                            c1ye.A00();
                            throw th3;
                        }
                    }
                    C02M.A00(877181480);
                } catch (Throwable th4) {
                    C02M.A00(-1976653199);
                    throw th4;
                }
            }
        };
        c1i72.A03("LogTabImpression");
        c1i72.A02("UiIdle");
        c1it2.A03(c1i72.A01(), "None");
        C33891cx.A0H(c33891cx, 0);
        C0M4 c0m42 = c33891cx.A0O.A00;
        if (((C45401z8) c0m42.get()).A0K()) {
            C45401z8 c45401z8 = (C45401z8) c0m42.get();
            if (C45401z8.A03(c45401z8).Ac7(C45401z8.A05(c45401z8).A00(AbstractC22351AkC.A00(634)), false)) {
                return;
            }
            CHG chg = MigBottomSheetDialogFragment.A00;
            C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            AbstractC26245CaG.A00(c33891cx.requireContext(), childFragmentManager);
        }
    }
}
