package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6h3 */
/* loaded from: classes4.dex */
public abstract class AbstractC140106h3 extends C62082rd implements C4EI, C4AH, InterfaceC75543dE, InterfaceC30047E6k {
    public static final FolderNameDrawerFolderKey A0U = new FolderNameDrawerFolderKey(EnumC28011By.A0M);
    public static final String __redex_internal_original_name = "HomeDrawerFragmentBase";
    public FbUserSession A00;
    public C4C8 A01;
    public LithoView A02;
    public C44811xz A03;
    public GI6 A04;
    public GA2 A05;
    public FSV A06;
    public C140096h2 A07;
    public EM2 A08;
    public InterfaceC30085E7w A09;
    public C4CP A0A;
    public MigColorScheme A0B;
    public InterfaceC875945w A0C;
    public Runnable A0D;
    public boolean A0G;
    public boolean A0H;
    public C124535tg A0I;
    public String A0J;
    public final C273418w A0P = C273518x.A00(68049);
    public final C273418w A0N = C273518x.A00(99777);
    public final C0K4 A0R = AnonymousClass016.A01(new C22415AlF(this, 25));
    public final C0K4 A0S = AnonymousClass016.A00(C0RG.A0C, new C22415AlF(this, 26));
    public final C0K4 A0Q = AnonymousClass016.A01(new C22415AlF(this, 24));
    public final C273418w A0L = C273518x.A00(82551);
    public final C4A8 A0T = new C30411ELy(this);
    public final C273418w A0M = C273518x.A00(83029);
    public final C273418w A0K = C273518x.A00(67365);
    public final C273418w A0O = C273518x.A00(101295);
    public List A0F = C17700kr.A00;
    public HashMap A0E = AnonymousClass001.A0w();

    public static final C7PJ A01(AbstractC140106h3 abstractC140106h3) {
        C273418w.A0G(abstractC140106h3.A0P);
        CKX ckx = C34831en.A00() ? CKX.A0G : CKX.A0D;
        C273418w.A0G(abstractC140106h3.A0N);
        if (abstractC140106h3.A00 != null) {
            String str = C124205t1.A00() ? "MenuRedesignSectionsWithNewPluginLayout" : "MenuWithNewPluginLayout";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context contextRequireContext = abstractC140106h3.requireContext();
            C22598AoH c22598AoH = new C22598AoH(abstractC140106h3, 1);
            FbUserSession fbUserSession = abstractC140106h3.A00;
            if (fbUserSession != null) {
                C33659FtN c33659FtN = (C33659FtN) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_foldersection_HomeDrawerFolderSectionInterfaceSpec", str, new Object[]{contextRequireContext, c22598AoH, fbUserSession, ckx});
                C7PJ c7pj = new C7PJ();
                c7pj.A00 = c33659FtN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7pj;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    private final void A02() {
        String str;
        EM2 em2A1Y = A1Y();
        if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            C273418w.A0C(em2A1Y.A01).markerPoint(231281612, "DRAWER_VIEW_CREATED");
            ((AbstractC63092tJ) C273418w.A0D(em2A1Y.A00)).A0I("DRAWER_VIEW_CREATED");
            List list = this.A0F;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((BRK) it.next()).A06);
            }
            ArrayList arrayListA1T = AnonymousClass177.A1T(arrayListA1R);
            C4C8 c4c8 = this.A01;
            if (c4c8 != null) {
                c4c8.Chn(new HCV(this, arrayListA1T));
                return;
            }
            str = "backgroundHandler";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A03(AbstractC140106h3 abstractC140106h3) {
        Object next;
        Iterator it = abstractC140106h3.A0F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = ((BRK) next).A02;
            if (num == C0RG.A00 || num == C0RG.A0C) {
                break;
            }
        }
        BRK brk = (BRK) next;
        if (brk == null || brk.A01 == C0RG.A01) {
            EM2 em2A1Y = abstractC140106h3.A1Y();
            if (abstractC140106h3.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C273418w.A0C(em2A1Y.A01).markerPoint(231281612, "REFRESH_CONTENT_WITH_ALL_SECTIONS_LOADED");
            ((AbstractC63092tJ) C273418w.A0D(em2A1Y.A00)).A0I("REFRESH_CONTENT_WITH_ALL_SECTIONS_LOADED");
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C02M.A05("HomeDrawerFragmentBase.onFragmentCreate", 1001761629);
        try {
            FbUserSession fbUserSessionA01 = C1g4.A01(this, (C19p) C272118f.A01(66011), (InterfaceC90234Iy) AbstractC272018e.A07(requireContext(), 65552));
            this.A00 = fbUserSessionA01;
            String str = "fbUserSession";
            if (fbUserSessionA01 != null) {
                C140096h2 c140096h2 = (C140096h2) C1C7.A05(fbUserSessionA01, 101296);
                C24750yX.A0G(c140096h2, 0);
                this.A07 = c140096h2;
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    this.A0I = (C124535tg) C1C7.A05(fbUserSession, 98634);
                    GI6 gi6 = (GI6) C272118f.A01(101231);
                    C24750yX.A0G(gi6, 0);
                    this.A04 = gi6;
                    AbstractC272018e.A05(147714);
                    requireContext();
                    FSV fsv = new FSV();
                    fsv.A00 = C273318u.A00(83048);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = fsv;
                    C4C8 c4c8 = (C4C8) AbstractC272018e.A05(16425);
                    C24750yX.A0G(c4c8, 0);
                    this.A01 = c4c8;
                    AbstractC272018e.A05(115473);
                    C4A8 c4a8 = this.A0T;
                    C24750yX.A0G(c4a8, 1);
                    C65302xX c65302xX = new C65302xX();
                    c65302xX.A00 = AbstractC93734aB.A1C(c4a8);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C140096h2 c140096h22 = this.A07;
                    if (c140096h22 != null) {
                        this.A03 = new C44811xz(c65302xX, c140096h22);
                        EM2 em2 = (EM2) AbstractC272018e.A05(101297);
                        C24750yX.A0G(em2, 0);
                        this.A08 = em2;
                        GA2 ga2 = (GA2) C272118f.A01(99993);
                        C24750yX.A0G(ga2, 0);
                        this.A05 = ga2;
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            this.A0J = ((FbUserSessionImpl) fbUserSession2).A00;
                            this.A0D = new De4(this);
                            this.A0G = bundle != null ? bundle.getBoolean("BUNDLE_IS_DRAWER_OPENED") : this.A0G;
                            Context contextRequireContext = requireContext();
                            FbUserSession fbUserSession3 = this.A00;
                            if (fbUserSession3 != null) {
                                DPM dpm = new DPM(this);
                                C159447dm c159447dm = new C159447dm();
                                C28408DZt c28408DZt = new C28408DZt();
                                c28408DZt.A00 = contextRequireContext;
                                c28408DZt.A01 = fbUserSession3;
                                c28408DZt.A08 = c159447dm;
                                c28408DZt.A07 = dpm;
                                C159437dd c159437dd = new C159437dd();
                                c159437dd.A00 = contextRequireContext;
                                c159437dd.A01 = fbUserSession3;
                                c159437dd.A03 = c159447dm;
                                c159437dd.A02 = dpm;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C22597AoG c22597AoG = new C22597AoG(c28408DZt, 2);
                                C1OX c1ox = new C1OX(c159437dd);
                                c22597AoG.invoke(c1ox);
                                C4HH c4hh = c1ox.A00;
                                ArrayList arrayList = c1ox.A02;
                                ArrayList arrayList2 = c1ox.A01;
                                C24750yX.A0K(c4hh, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.events.controller.config.HomeDrawerEventsGlobalConfig");
                                c28408DZt.A04 = (C159437dd) c4hh;
                                Object obj = arrayList.get(0);
                                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.events.controller.config.HomeDrawerCriticalPathAwareBackgroundQueueConfig");
                                c28408DZt.A02 = (C3UE) obj;
                                Object obj2 = arrayList.get(1);
                                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.events.controller.config.HomeDrawerCriticalPathAwareBackgroundQueueConfig");
                                c28408DZt.A03 = (C3UE) obj2;
                                Object obj3 = arrayList2.get(0);
                                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.events.handlers.interop.ThirdPartyChatsOptInStateEventHandlerConfig");
                                c28408DZt.A06 = (C28400DZl) obj3;
                                Object obj4 = arrayList2.get(1);
                                C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.events.handlers.badging.AccountSwitcherBadgingEventHandlerConfig");
                                c28408DZt.A05 = (C28399DZk) obj4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C1Oe c1Oe = new C1Oe(c28408DZt);
                                c159447dm.A00 = c1Oe;
                                this.A0C = c1Oe;
                                C02M.A05("HomeDrawerFragmentBase.setVisibilityLifecycle", -1917383565);
                                try {
                                    AbstractC35081fI.A00(this, new C22459Alz(this, 1));
                                    C02M.A00(-1214681306);
                                    C02M.A00(-1442057177);
                                    return;
                                } catch (Throwable th) {
                                    C02M.A00(973899991);
                                    throw th;
                                }
                            }
                        }
                    } else {
                        str = "homeDrawerLogger";
                    }
                }
            }
            C24750yX.A0O(str);
        } catch (Throwable th2) {
            C02M.A00(1518646672);
            throw th2;
        }
    }

    public final LithoView A1X() {
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            return lithoView;
        }
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    public final EM2 A1Y() {
        EM2 em2 = this.A08;
        if (em2 != null) {
            return em2;
        }
        C24750yX.A0O("homeDrawerPerfLogger");
        throw C0RU.createAndThrow();
    }

    public abstract C22996Av7 A1Z(C41681s6 c41681s6);

    public final void A1a() {
        int i;
        C02M.A05("HomeDrawerFragmentBase.invalidateDrawerContents", -511395467);
        try {
            if (getContext() == null) {
                i = -1071408556;
            } else {
                C1CI c1ci = (C1CI) C272118f.A01(16424);
                c1ci.A06(new RunnableC59661Tur(c1ci, this));
                i = -2140915709;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(2017950771);
            throw th;
        }
    }

    public final void A1b() {
        boolean z;
        int i;
        CommunityDrawerFolderKey communityDrawerFolderKey;
        Long lValueOf;
        C02M.A05("HomeDrawerFragmentBase.maybeUpdateNewBadgeAfterImpression", -1931890409);
        try {
            HashMap map = this.A0E;
            if (!map.isEmpty()) {
                C124535tg c124535tg = this.A0I;
                if (c124535tg == null) {
                    C24750yX.A0O("communityNewBadgeHelper");
                } else {
                    String str = this.A0J;
                    if (str == null) {
                        C24750yX.A0O("loggedInUserId");
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator itA10 = AnonymousClass001.A10(map);
                        while (itA10.hasNext()) {
                            Object key = AnonymousClass001.A13(itA10).getKey();
                            if ((key instanceof CommunityDrawerFolderKey) && (communityDrawerFolderKey = (CommunityDrawerFolderKey) key) != null && (lValueOf = Long.valueOf(communityDrawerFolderKey.A00)) != null) {
                                arrayListA0t.add(lValueOf);
                            }
                        }
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it = arrayListA0t.iterator();
                        loop1: while (true) {
                            z = false;
                            while (it.hasNext()) {
                                long jA07 = AnonymousClass001.A07(it.next());
                                if (((C52712Wn) C273418w.A0D(c124535tg.A01)).A00(44, jA07)) {
                                    C7ZV c7zv = (C7ZV) C273418w.A0D(c124535tg.A02);
                                    String strValueOf = String.valueOf(jA07);
                                    if (c7zv.A01(strValueOf, str)) {
                                        break;
                                    }
                                    String strA0n = AbstractC10760Rg.A0n("community_new_badge_impressions_for_user_", strValueOf, str, '_');
                                    SharedPreferences sharedPreferences = c7zv.A00;
                                    int i2 = sharedPreferences.getInt(strA0n, 0);
                                    if (i2 < 2) {
                                        sharedPreferences.edit().putInt(strA0n, i2 + 1).apply();
                                    } else {
                                        c7zv.A00(strValueOf, str);
                                        z = true;
                                    }
                                } else if (((C52712Wn) C273418w.A0D(c124535tg.A01)).A00(59, jA07)) {
                                    C18N.A1R(arrayListA0t2, jA07);
                                }
                            }
                            break loop1;
                        }
                        if (arrayListA0t2.isEmpty()) {
                            if (z) {
                            }
                            map.clear();
                            i = -997889268;
                        } else {
                            C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(c124535tg.A03);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35643Gws(0, c52742Wq, mailboxFutureImplA04, 1, arrayListA0t2), false);
                        }
                        A1c();
                        map.clear();
                        i = -997889268;
                    }
                }
                throw C0RU.createAndThrow();
            }
            i = 341787181;
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1193625728);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1c() {
        C22995Av6 c22995Av6A00;
        C02M.A05("HomeDrawerFragmentBase.refreshDrawerItems", 1338905373);
        try {
            this.A0F = ((C7PJ) this.A0R.getValue()).A00.A00.ApH();
            C22738Aqm c22738Aqm = ((C26962CmQ) C18N.A0q(this.A0S)).A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c22738Aqm.A03;
            c1ye.A05("messaging.navigation.drawer.header.HomeDrawerHeaderInterfaceSpec", "getDrawerHeader");
            C22995Av6 c22995Av6 = null;
            try {
                if (C22738Aqm.A01(c22738Aqm)) {
                    try {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.settings.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation", "getDrawerHeader");
                        try {
                            MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = c22738Aqm.A04;
                            AbstractC93754aD.A0I(meSettingsDrawerHeaderImplementation.A07).removeCallbacks(meSettingsDrawerHeaderImplementation.A0D);
                            C273418w.A0G(meSettingsDrawerHeaderImplementation.A05);
                            if (C34831en.A00()) {
                                C22995Av6 c22995Av6A002 = MeSettingsDrawerHeaderImplementation.A00(meSettingsDrawerHeaderImplementation);
                                int i = ((C4C0) ((C32149Ezp) C273418w.A0D(meSettingsDrawerHeaderImplementation.A03))).A00.A00;
                                int iA01 = meSettingsDrawerHeaderImplementation.A09.A01("settings");
                                C152617Bx c152617Bx = new C152617Bx();
                                c152617Bx.A02 = c22995Av6A002;
                                c152617Bx.A00 = i;
                                c152617Bx.A01 = iA01;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c22995Av6A00 = c152617Bx;
                            } else {
                                c22995Av6A00 = MeSettingsDrawerHeaderImplementation.A00(meSettingsDrawerHeaderImplementation);
                            }
                            c1ye.A00();
                            c22995Av6 = c22995Av6A00;
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                }
                this.A09 = c22995Av6;
                C02M.A00(1896033457);
            } finally {
                c1ye.A00();
            }
        } catch (Throwable th) {
            C02M.A00(700574549);
            throw th;
        }
    }

    public final void A1d() {
        C02M.A05("HomeDrawerFragmentBase.refreshFoldersUpdateContentAsync", -725778077);
        try {
            A1c();
            C02M.A05("HomeDrawerFragmentBase.updateContentAsync", 1324348385);
            try {
                C41681s6 c41681s6 = A1X().A0A;
                C24750yX.A0C(c41681s6);
                A1X().A11(A1Z(c41681s6));
                A02();
                C02M.A00(-1267312112);
                A03(this);
                Context context = getContext();
                if (context != null) {
                    C28291Dn c28291DnA00 = C28291Dn.A00(context);
                    Intent intentA08 = AnonymousClass001.A08(C18M.A00(1152));
                    List list = this.A0F;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        AbstractC11850Vz.A05(((BRK) it.next()).A06, arrayListA0t);
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(((BRJ) it2.next()).A03);
                    }
                    c28291DnA00.A02(intentA08.putParcelableArrayListExtra("home_drawer_folder_keys", AnonymousClass001.A0v(arrayListA1R)));
                }
                C02M.A00(1628602918);
            } catch (Throwable th) {
                C02M.A00(1210711229);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(2072148382);
            throw th2;
        }
    }

    public final void A1e() {
        C44811xz c44811xz = this.A03;
        if (c44811xz != null) {
            c44811xz.A04(true);
            C44811xz c44811xz2 = this.A03;
            if (c44811xz2 != null) {
                c44811xz2.A05(true);
                return;
            }
        }
        C24750yX.A0O("passiveImpressionTracker");
        throw C0RU.createAndThrow();
    }

    public final void A1f() {
        C44811xz c44811xz = this.A03;
        if (c44811xz != null) {
            c44811xz.A04(false);
            C44811xz c44811xz2 = this.A03;
            if (c44811xz2 != null) {
                c44811xz2.A05(false);
                return;
            }
        }
        C24750yX.A0O("passiveImpressionTracker");
        throw C0RU.createAndThrow();
    }

    public final void A1g() {
        int i;
        C02M.A05("HomeDrawerFragmentBase.subscribe", 525099425);
        try {
            if (this.A0H) {
                i = -449447182;
            } else {
                this.A0H = true;
                EM2 em2A1Y = A1Y();
                if (this.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C273418w.A0C(em2A1Y.A01).markerPoint(231281612, "ON_SUBSCRIBE_TO_DATA");
                ((C32140Ezg) C273418w.A0D(em2A1Y.A00)).A0I("ON_SUBSCRIBE_TO_DATA");
                C22738Aqm c22738Aqm = ((C26962CmQ) C18N.A0q(this.A0S)).A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c22738Aqm.A03;
                c1ye.A05("messaging.navigation.drawer.header.HomeDrawerHeaderInterfaceSpec", "subscribe");
                try {
                    if (C22738Aqm.A01(c22738Aqm)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.settings.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation", "subscribe");
                        try {
                            try {
                                MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = c22738Aqm.A04;
                                C273418w.A0G(meSettingsDrawerHeaderImplementation.A05);
                                FbUserSession fbUserSession = meSettingsDrawerHeaderImplementation.A01;
                                if (C18N.A1X(C1CO.A05(fbUserSession), 72342814226130092L)) {
                                    ((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A04(meSettingsDrawerHeaderImplementation.A0A);
                                    Boolean bool = meSettingsDrawerHeaderImplementation.A0C;
                                    if (bool == null) {
                                        meSettingsDrawerHeaderImplementation.A0C = Boolean.valueOf(((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A07());
                                    } else if (!bool.equals(Boolean.valueOf(((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A07()))) {
                                        AbstractC93754aD.A0I(meSettingsDrawerHeaderImplementation.A07).postDelayed(meSettingsDrawerHeaderImplementation.A0D, 250L);
                                        meSettingsDrawerHeaderImplementation.A0C = Boolean.valueOf(((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A07());
                                    }
                                }
                                ((C32149Ezp) C273418w.A0D(meSettingsDrawerHeaderImplementation.A03)).A04(fbUserSession, meSettingsDrawerHeaderImplementation.A08);
                                meSettingsDrawerHeaderImplementation.A09.A03("settings");
                                C18P.A18(c1ye);
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    c1ye.A00();
                    ((C7PJ) this.A0R.getValue()).A00.A00.DDt();
                    i = -1635432883;
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            }
            C02M.A00(i);
        } catch (Throwable th3) {
            C02M.A00(1404695862);
            throw th3;
        }
    }

    public final void A1h() {
        int i;
        C02M.A05("HomeDrawerFragmentBase.unsubscribe", -2079338123);
        try {
            if (this.A0H) {
                this.A0H = false;
                Object value = this.A0S.getValue();
                C24750yX.A0C(value);
                C22738Aqm c22738Aqm = ((C26962CmQ) value).A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c22738Aqm.A03;
                c1ye.A05("messaging.navigation.drawer.header.HomeDrawerHeaderInterfaceSpec", "unsubscribe");
                try {
                    if (C22738Aqm.A01(c22738Aqm)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.settings.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation", "unsubscribe");
                        try {
                            try {
                                MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = c22738Aqm.A04;
                                meSettingsDrawerHeaderImplementation.A05.A00.get();
                                FbUserSession fbUserSession = meSettingsDrawerHeaderImplementation.A01;
                                C24750yX.A0G(fbUserSession, 0);
                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342814226130092L)) {
                                    ((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A05(meSettingsDrawerHeaderImplementation.A0A);
                                }
                                ((C32149Ezp) C273418w.A0D(meSettingsDrawerHeaderImplementation.A03)).A03(fbUserSession, meSettingsDrawerHeaderImplementation.A08);
                                meSettingsDrawerHeaderImplementation.A09.A04("settings");
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    c1ye.A00();
                    ((C7PJ) this.A0R.getValue()).A00.A00.DHE();
                    i = 2003185590;
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            } else {
                i = -146228485;
            }
            C02M.A00(i);
        } catch (Throwable th3) {
            C02M.A00(-1505619285);
            throw th3;
        }
    }

    public final void A1i() {
        C02M.A05("HomeDrawerFragmentBase.updateContentSync", -283615527);
        try {
            C41681s6 c41681s6 = A1X().A0A;
            C24750yX.A0C(c41681s6);
            A1X().A10(A1Z(c41681s6));
            A02();
            C02M.A00(327644218);
        } catch (Throwable th) {
            C02M.A00(162309946);
            throw th;
        }
    }

    public final boolean A1j() {
        return (getContext() == null || !isAdded() || this.mRemoving) ? false : true;
    }

    public abstract boolean A1k();

    @Override // p000X.C4AH
    public boolean Bqr() {
        C02M.A05("HomeDrawerFragmentBase.onBackPressed", 611980307);
        try {
            boolean zA1k = A1k();
            C02M.A00(-400521025);
            return zA1k;
        } catch (Throwable th) {
            C02M.A00(-1401050427);
            throw th;
        }
    }

    @Override // p000X.InterfaceC75543dE
    public void CDK() {
        C02M.A05("HomeDrawerFragmentBase.onLogoutStart", 367999754);
        C02M.A00(102393531);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A0A = c4cp;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        C02M.A05("HomeDrawerFragmentBase.onSaveInstanceState", -1829652017);
        try {
            super.onSaveInstanceState(bundle);
            bundle.putBoolean("BUNDLE_IS_DRAWER_OPENED", this.A0G);
            C02M.A00(-570047927);
        } catch (Throwable th) {
            C02M.A00(1614439262);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1813997781);
        C02M.A05("HomeDrawerFragmentBase.onStart", 1340234034);
        try {
            super.onStart();
            if (this.A0G) {
                A1g();
            }
            C02M.A00(-810371119);
            C0DX.A08(2140784411, iA02);
        } catch (Throwable th) {
            C02M.A00(-1504294690);
            C0DX.A08(719673249, iA02);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1197640872);
        C02M.A05("HomeDrawerFragmentBase.onStop", 812117883);
        try {
            super.onStop();
            A1h();
            EM2 em2A1Y = A1Y();
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            EM2.A00(em2A1Y, "on_stop", (short) 4, false);
            C02M.A00(-1657189660);
            C0DX.A08(584362163, iA02);
        } catch (Throwable th) {
            C02M.A00(-2118725690);
            C0DX.A08(198398777, iA02);
            throw th;
        }
    }
}
