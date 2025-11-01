package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Anf */
/* loaded from: classes6.dex */
public final class C22560Anf extends AbstractC140106h3 {
    public static final String __redex_internal_original_name = "HomeDrawerFragment";
    public FbUserSession A00;
    public C33931d2 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public C4EB A06;
    public boolean A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C52082Sn A0B;
    public final C27787D4e A0C;
    public final C57162hE A0D;
    public final C26961CmP A0E;

    public C22560Anf() {
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        this.A0D = c57162hEA0Q;
        this.A0A = C273518x.A00(68049);
        this.A08 = AbstractC22354AkF.A0G();
        this.A09 = C273518x.A00(67327);
        C27787D4e c27787D4e = new C27787D4e();
        c27787D4e.A01 = c57162hEA0Q;
        c27787D4e.A02 = this;
        c27787D4e.A03 = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
        c27787D4e.A04 = COE.A02;
        c27787D4e.A06 = new DPL(c27787D4e);
        c27787D4e.A05 = new DPK(c27787D4e);
        c27787D4e.A00 = C273518x.A00(83038);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = c27787D4e;
        this.A0B = new C52082Sn();
        this.A0E = new C26961CmP(this);
    }

    public static final void A02(C22560Anf c22560Anf) {
        C02M.A05("HomeDrawerFragment.clearSwipeInitialization", 1150525243);
        try {
            c22560Anf.A02 = false;
            C02M.A00(-1607089040);
        } catch (Throwable th) {
            C02M.A00(564404749);
            throw th;
        }
    }

    public static final void A04(C22560Anf c22560Anf, Integer num) {
        C02M.A05("HomeDrawerFragment.ensureStateForDrawerOpening", 1447921163);
        try {
            EM2 em2A1Y = c22560Anf.A1Y();
            if (c22560Anf.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            em2A1Y.A02(num);
            c22560Anf.A1g();
            c22560Anf.A1e();
            if (num.equals(C0RG.A0N)) {
                c22560Anf.A1d();
            } else {
                C02M.A05("HomeDrawerFragmentBase.refreshFoldersUpdateContentSync", 1865894488);
                try {
                    c22560Anf.A1c();
                    c22560Anf.A1i();
                    AbstractC140106h3.A03(c22560Anf);
                    C02M.A00(-314517289);
                } catch (Throwable th) {
                    C02M.A00(-678560745);
                    throw th;
                }
            }
            C02M.A00(1088823537);
        } catch (Throwable th2) {
            C02M.A00(1097892704);
            throw th2;
        }
    }

    @Override // p000X.AbstractC140106h3, p000X.C62082rd
    public void A1S(Bundle bundle) {
        C27787D4e c27787D4e;
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction;
        Object obj;
        C02M.A05("HomeDrawerFragment.onFragmentCreate", 245327898);
        try {
            super.A1S(bundle);
            this.A00 = C18P.A0L(this);
            C273418w.A0G(this.A08);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A07 = C34781ei.A0c(fbUserSession);
                if (this.A0G && !this.A02) {
                    EM2 em2A1Y = A1Y();
                    if (this.A00 != null) {
                        em2A1Y.A02(C0RG.A01);
                    }
                }
                Parcelable parcelable = bundle != null ? bundle.getParcelable("drawer_swipe_action") : null;
                if (this.A02) {
                    c27787D4e = this.A0C;
                    homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
                    obj = DPJ.A00;
                } else if (this.A0G || parcelable == HomeDrawerSwipeStateController$DrawerSwipeAction.A02) {
                    c27787D4e = this.A0C;
                    homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
                    Resources resourcesA05 = AbstractC93744aC.A05(this);
                    C24750yX.A0C(resourcesA05);
                    float fA02 = c27787D4e.A02(resourcesA05);
                    BVs bVs = new BVs();
                    bVs.A00 = fA02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj = bVs;
                } else {
                    c27787D4e = this.A0C;
                    homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
                    obj = COE.A02;
                }
                BVs bVs2 = (InterfaceC30086E7x) obj;
                C24750yX.A0G(bVs2, 1);
                c27787D4e.A03 = homeDrawerSwipeStateController$DrawerSwipeAction;
                c27787D4e.A04 = bVs2;
                C28301Dr c28301DrA00 = AbstractC35411fv.A00(requireContext(), C22597AoG.A00(this, 3));
                this.A06 = c28301DrA00;
                c28301DrA00.Cm1();
                C02M.A00(1612733657);
                return;
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-555808251);
            throw th;
        }
    }

    @Override // p000X.AbstractC140106h3
    public C22996Av7 A1Z(C41681s6 c41681s6) {
        DrawerFolderKey drawerFolderKeyAhe;
        C4CP c4cp = super.A0A;
        if (c4cp == null || (drawerFolderKeyAhe = c4cp.Ahe()) == null) {
            drawerFolderKeyAhe = AbstractC140106h3.A0U;
        }
        C22996Av7 c22996Av7 = new C22996Av7();
        C24043BYq c24043BYq = new C24043BYq(c22996Av7, c41681s6, 0, 0);
        String str = "colorScheme";
        c24043BYq.A03 = new String[]{"addMetaAiFab", "callbacks", "colorScheme", "fbUserSession", "fragmentManager", "header", "impressionTracker", "initialDrawerState", "metaAiFabConfig", "sections", "selectedFolder"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(11);
        c24043BYq.A02 = bitSetA1D;
        c24043BYq.A01 = c22996Av7;
        c24043BYq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MigColorScheme migColorScheme = super.A0B;
        if (migColorScheme != null) {
            c22996Av7.A0E = migColorScheme;
            bitSetA1D.set(2);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                c22996Av7.A01 = fbUserSession;
                bitSetA1D.set(3);
                C273418w.A0G(this.A08);
                if (this.A00 != null) {
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36321052385559764L);
                    C22996Av7 c22996Av72 = c24043BYq.A01;
                    c22996Av72.A0G = zA1X;
                    BitSet bitSet = c24043BYq.A02;
                    bitSet.set(0);
                    c22996Av72.A00 = this.mFragmentManager;
                    bitSet.set(4);
                    C50932Nd c50932Nd = (C50932Nd) C273418w.A0D(this.A09);
                    C22996Av7 c22996Av73 = c24043BYq.A01;
                    c22996Av73.A06 = c50932Nd;
                    BitSet bitSet2 = c24043BYq.A02;
                    bitSet2.set(8);
                    c22996Av73.A0B = super.A09;
                    bitSet2.set(5);
                    c22996Av73.A0F = this.A0F;
                    bitSet2.set(9);
                    c22996Av73.A0A = drawerFolderKeyAhe;
                    bitSet2.set(10);
                    c22996Av73.A05 = this.A0B;
                    c22996Av73.A08 = new C27155Cpm(this);
                    bitSet2.set(1);
                    c24043BYq.A1m(this.A0D);
                    C44811xz c44811xz = super.A03;
                    if (c44811xz != null) {
                        c22996Av73.A07 = c44811xz;
                        bitSet2.set(6);
                        C27787D4e c27787D4e = this.A0C;
                        c22996Av73.A0C = c27787D4e.A04;
                        bitSet2.set(7);
                        c22996Av73.A0D = this.A0G ? c27787D4e.A06 : null;
                        c22996Av73.A09 = this.A0E;
                        C22996Av7 c22996Av7A2N = c24043BYq.A2N();
                        C24750yX.A0C(c22996Av7A2N);
                        return c22996Av7A2N;
                    }
                    str = "passiveImpressionTracker";
                    C24750yX.A0O(str);
                }
            }
            C24750yX.A0O("fbUserSession");
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC140106h3
    public boolean A1k() {
        ComponentTree componentTree;
        C41681s6 c41681s6;
        if (this.A07) {
            C1OF c1of = (C1OF) C272118f.A01(16587);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C1OF.A02(AnonymousClass001.A08("com.facebook.orca.ACTION_CREATE_AI_NUX_UPDATED"), c1of);
        }
        C273418w.A0G(this.A0A);
        if (C34831en.A00() || (componentTree = A1X().A00) == null || (c41681s6 = componentTree.A0V) == null) {
            return false;
        }
        C27787D4e c27787D4e = this.A0C;
        if (!c27787D4e.A04.BbF()) {
            return false;
        }
        BVs bVs = new BVs();
        bVs.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C27787D4e.A01(c41681s6, c27787D4e, bVs, c27787D4e.A05);
        return true;
    }

    public void A1l() {
        C02M.A05("HomeDrawerFragment.onDrawerFinishedClosing", -286977009);
        try {
            this.A0G = false;
            A02(this);
            A1h();
            EM2 em2A1Y = A1Y();
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            EM2.A00(em2A1Y, "drawer_finished_closing", (short) 4, false);
            A1f();
            A1b();
            C02M.A00(63006904);
        } catch (Throwable th) {
            C02M.A00(-260006276);
            throw th;
        }
    }

    public void A1m() {
        C02M.A05("HomeDrawerFragment.onDrawerFinishedOpening", -1078119179);
        try {
            this.A0G = true;
            A02(this);
            EM2 em2A1Y = A1Y();
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C273418w.A0C(em2A1Y.A01).markerPoint(231281612, "DRAWER_FULLY_OPEN");
            ((C32140Ezg) C273418w.A0D(em2A1Y.A00)).A0I("DRAWER_FULLY_OPEN");
            A1g();
            A1e();
            if (AbstractC879047q.A00(getContext())) {
                AbstractC49542Gf.A05(A1X().findViewWithTag("drawer_main_content_component"), 0L);
            }
            C02M.A00(-355366142);
        } catch (Throwable th) {
            C02M.A00(-2123074772);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1705508076);
        C02M.A05("HomeDrawerFragment.onCreateView", 2113524766);
        try {
            Context contextRequireContext = requireContext();
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
            C24750yX.A0G(migColorSchemeA0Y, 0);
            super.A0B = migColorSchemeA0Y;
            A1c();
            super.A02 = LithoView.A03(A1Z(c41681s6A0L), c41681s6A0L);
            ((C40461pg) C272118f.A01(65982)).A01(this, new DSS(this, 6));
            LithoView lithoViewA1X = A1X();
            C02M.A00(-1700194331);
            C0DX.A08(1771141786, iA02);
            return lithoViewA1X;
        } catch (Throwable th) {
            C02M.A00(-1037181154);
            C0DX.A08(15953215, iA02);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-969268421);
        C02M.A05("HomeDrawerFragment.onDestroy", -409864075);
        try {
            super.onDestroy();
            C4EB c4eb = this.A06;
            if (c4eb != null) {
                c4eb.DGl();
            }
            this.A06 = null;
            if (super.A02 != null) {
                A1X().A0y();
            }
            C02M.A00(-1398436988);
            C0DX.A08(800140558, iA02);
        } catch (Throwable th) {
            C02M.A00(-805476337);
            C0DX.A08(316392277, iA02);
            throw th;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (this.A07) {
            C1OF c1of = (C1OF) C272118f.A01(16587);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C1OF.A02(AnonymousClass001.A08("com.facebook.orca.ACTION_CREATE_AI_NUX_UPDATED"), c1of);
        }
    }

    @Override // p000X.AbstractC140106h3, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("drawer_swipe_action", this.A0C.A03);
    }

    @Override // p000X.AbstractC140106h3, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1898340793);
        C02M.A05("HomeDrawerFragment.onStart", 2019081822);
        try {
            super.onStart();
            if (this.A02) {
                A1g();
            }
            C02M.A00(-907444929);
            C0DX.A08(-1866665500, iA02);
        } catch (Throwable th) {
            C02M.A00(-1296262491);
            C0DX.A08(-15457479, iA02);
            throw th;
        }
    }
}
