package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1dC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34011dC implements C44B {
    public C41161r5 A00;
    public C41191r8 A01;
    public C41151r4 A02;
    public ThreadViewParams A03;
    public boolean A04;
    public final Context A05;
    public final C0X0 A06;
    public final FbUserSession A07;
    public final InterfaceC877446q A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C4IU A0N;
    public final C34061dI A0O;
    public final C4CP A0P;
    public final C1ZU A0Q;
    public final C0K4 A0R;
    public final C0K4 A0S;
    public final C273418w A0T;
    public final C1dE A0U;
    public final C34041dG A0V;

    public C34011dC(final Context context, final C0X0 c0x0, final FbUserSession fbUserSession, C1ZU c1zu) {
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c0x0, 3);
        C24750yX.A0G(c1zu, 4);
        this.A05 = context;
        this.A07 = fbUserSession;
        this.A06 = c0x0;
        this.A0Q = c1zu;
        this.A0T = C273318u.A00(68110);
        this.A0K = C273318u.A00(67504);
        this.A0E = C273318u.A00(67503);
        this.A0I = C273318u.A00(68230);
        this.A0H = C273318u.A01(context, 67045);
        this.A0F = C273318u.A00(68010);
        this.A0S = AnonymousClass016.A00(C0RG.A01, new C61812rB(this, 9));
        this.A0M = C273518x.A00(66917);
        this.A0G = C273518x.A00(16730);
        this.A09 = C273518x.A00(67031);
        this.A0A = C273318u.A00(16656);
        this.A0B = C273318u.A00(67440);
        this.A0C = C273518x.A00(83029);
        this.A0R = AnonymousClass016.A01(C34021dD.A00);
        this.A0L = C273318u.A00(65850);
        this.A0D = C273518x.A00(67248);
        final C1dE c1dE = new C1dE(this);
        this.A0U = c1dE;
        this.A08 = new InterfaceC877446q() { // from class: X.1dF
            @Override // p000X.InterfaceC877446q
            public final View AVz() {
                C41151r4 c41151r4 = this.A00.A02;
                if (c41151r4 != null) {
                    return c41151r4.A06;
                }
                C24750yX.A0O("viewHolder");
                throw C0RU.createAndThrow();
            }
        };
        this.A0J = C273318u.A00(67247);
        this.A0V = new C34041dG(this);
        final C4Di c4Di = (C4Di) AbstractC272018e.A08(context, null, 65788);
        final C34061dI c34061dI = new C34061dI(c0x0);
        this.A0O = c34061dI;
        this.A0D.A00.get();
        this.A0N = C34081dK.A00.A01() ? new C4IU(c0x0, c1dE, c34061dI) { // from class: X.3Rv
            public static final ThreadViewSurfaceOptions A03;
            public final C1dE A00;
            public final C0X0 A01;
            public final C34061dI A02;

            static {
                ThreadViewSurfaceOptions threadViewSurfaceOptions = AbstractC34101dM.A00;
                C2N6.A06(threadViewSurfaceOptions);
                A03 = new ThreadViewSurfaceOptions(threadViewSurfaceOptions.A00, threadViewSurfaceOptions.A01, new UpButtonConfig(null, null, null));
            }

            {
                this.A00 = c1dE;
                this.A02 = c34061dI;
                this.A01 = c0x0;
            }

            public static C41311rK A00(C71863Rv c71863Rv) {
                return C34011dC.A00(c71863Rv.A00.A00);
            }

            @Override // p000X.C4IU
            public void AGR() {
                DAJ();
            }

            @Override // p000X.C4IU
            public void AGc() {
                DAI();
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0059  */
            @Override // p000X.C4IU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C41151r4 AJr(Context context2) {
                View c4be;
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(context2, null, 65552));
                C34061dI c34061dI2 = this.A02;
                C0X0 c0x02 = this.A01;
                C24750yX.A0H(fbUserSessionA08, 0, c34061dI2);
                int iA00 = C34081dK.A00(R.attr._name_removed__res_0x7f040e09);
                int iA002 = C34081dK.A00(R.attr._name_removed__res_0x7f040e08);
                if (((C41121qz) C272118f.A01(83029)).A01()) {
                    C272118f.A01(68049);
                    if (C34831en.A00()) {
                        c4be = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b1632);
                    } else {
                        c4be = new C4BE(context2, c0x02, fbUserSessionA08, c34061dI2);
                        c4be.setId(R.id._name_removed__res_0x7f0b1632);
                        c4be.setTag(R.id._name_removed__res_0x7f0b08b9, AnonymousClass001.A0K());
                    }
                }
                View viewA00 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b08c8);
                FbFrameLayout fbFrameLayoutA00 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b13f1);
                FbFrameLayout fbFrameLayoutA002 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b13d4);
                FbFrameLayout fbFrameLayoutA003 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b16cc);
                FbFrameLayout fbFrameLayoutA004 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b0a42);
                FbFrameLayout fbFrameLayoutA005 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b0f06);
                FbFrameLayout fbFrameLayoutA006 = AbstractC68993Dx.A00(context2, R.id._name_removed__res_0x7f0b16db);
                FbFrameLayout fbFrameLayout = new FbFrameLayout(context2);
                fbFrameLayout.setId(R.id._name_removed__res_0x7f0b0d28);
                fbFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                CustomLinearLayout customLinearLayout = new CustomLinearLayout(context2);
                customLinearLayout.setId(R.id._name_removed__res_0x7f0b04b0);
                FbFrameLayout fbFrameLayout2 = new FbFrameLayout(context2);
                fbFrameLayout2.setLayoutParams(new ViewGroup.LayoutParams(iA00, -1));
                fbFrameLayout2.addView(c4be);
                fbFrameLayout2.addView(fbFrameLayoutA002);
                customLinearLayout.addView(fbFrameLayout2);
                FbFrameLayout fbFrameLayout3 = new FbFrameLayout(context2);
                fbFrameLayout3.setLayoutParams(new ViewGroup.LayoutParams(iA002, -1));
                fbFrameLayout3.setBackgroundResource(C01872._name_removed__res_0x7f18004f);
                customLinearLayout.addView(fbFrameLayout3);
                FbFrameLayout fbFrameLayout4 = new FbFrameLayout(context2);
                fbFrameLayout4.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                fbFrameLayout4.addView(fbFrameLayoutA006);
                fbFrameLayout4.addView(fbFrameLayoutA003);
                fbFrameLayout4.addView(fbFrameLayoutA004);
                fbFrameLayout4.addView(fbFrameLayoutA005);
                customLinearLayout.addView(fbFrameLayout4);
                fbFrameLayout.addView(customLinearLayout);
                fbFrameLayout.addView(viewA00);
                FbFrameLayout fbFrameLayout5 = new FbFrameLayout(context2);
                fbFrameLayout5.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                fbFrameLayout5.addView(fbFrameLayoutA00);
                fbFrameLayout.addView(fbFrameLayout5);
                return new C41151r4(c4be, viewA00, fbFrameLayoutA002, fbFrameLayoutA003, fbFrameLayoutA004, fbFrameLayoutA00, fbFrameLayout);
            }

            @Override // p000X.C4IU
            public ThreadViewSurfaceOptions BJL() {
                return A03;
            }

            @Override // p000X.C4IU
            public void BSa() {
                C41311rK c41311rKA00 = A00(this);
                C41311rK.A06(c41311rKA00);
                C41311rK.A07(c41311rKA00);
                if (c41311rKA00.A09 == null) {
                    c41311rKA00.A06.A0O(new C30Z(), R.id._name_removed__res_0x7f0b16db);
                }
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void BTi() {
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A08();
                if (c41311rKA00.A09 == null) {
                    c41311rKA00.A06.A0O(new C30Z(), R.id._name_removed__res_0x7f0b16db);
                }
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void D9f(BRJ brj) {
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0G();
                c41311rKA00.A0I(brj);
                C41311rK.A03(c41311rKA00);
            }

            @Override // p000X.C4IU
            public void DA3(EnumC77733jJ enumC77733jJ) {
                C24750yX.A0G(enumC77733jJ, 0);
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0F();
                c41311rKA00.A0B();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DA4(Fragment fragment) {
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0G();
                if (c41311rKA00.A03 != null) {
                    C0A7 c0a7 = c41311rKA00.A06;
                    c0a7.A0E(0, 0);
                    if (c41311rKA00.A00 != null) {
                        c0a7.A0P(fragment, R.id._name_removed__res_0x7f0b16eb);
                    } else {
                        c0a7.A0O(fragment, R.id._name_removed__res_0x7f0b16eb);
                    }
                }
                C41311rK.A03(c41311rKA00);
            }

            @Override // p000X.C4IU
            public void DAI() {
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0G();
                C41311rK.A03(c41311rKA00);
            }

            @Override // p000X.C4IU
            public void DAJ() {
                C41311rK c41311rKA00 = A00(this);
                Fragment fragment = c41311rKA00.A01;
                if (fragment != null) {
                    c41311rKA00.A06.A0N(fragment);
                } else {
                    c41311rKA00.A0G();
                }
                c41311rKA00.A0E();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DAT(Integer num) {
                C24750yX.A0G(num, 0);
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0K(num);
                c41311rKA00.A0A();
                c41311rKA00.A09();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DAU() {
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0H();
                c41311rKA00.A0D();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DAe(ThreadViewParams threadViewParams) {
                C41311rK c41311rKA00 = A00(this);
                c41311rKA00.A0J(threadViewParams, A03);
                Fragment fragment = c41311rKA00.A09;
                if (fragment != null) {
                    c41311rKA00.A06.A0L(fragment);
                }
                c41311rKA00.A09();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public boolean DEu() {
                return false;
            }
        } : new C4IU(context, c0x0, fbUserSession, c1dE, c34061dI) { // from class: X.1dL
            public static final ThreadViewSurfaceOptions A08 = AbstractC34101dM.A00;
            public final C1dE A03;
            public final C34061dI A04;
            public final Context A05;
            public final C0X0 A06;
            public final FbUserSession A07;
            public final C273418w A01 = C273518x.A00(16730);
            public final C273418w A02 = C273518x.A00(100097);
            public final C273418w A00 = C273518x.A00(67762);

            {
                this.A07 = fbUserSession;
                this.A05 = context;
                this.A03 = c1dE;
                this.A04 = c34061dI;
                this.A06 = c0x0;
            }

            private final boolean A00() {
                C34061dI c34061dI2 = this.A04;
                return c34061dI2.A09() || c34061dI2.A07() || c34061dI2.A05();
            }

            @Override // p000X.C4IU
            public void AGR() {
                DAJ();
            }

            @Override // p000X.C4IU
            public void AGc() {
                if (!A00()) {
                    DAJ();
                    return;
                }
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                Fragment fragment = c41311rKA00.A08;
                if (fragment != null) {
                    C34261df.A00(fragment);
                    c41311rKA00.A06.A0L(fragment);
                }
                c41311rKA00.A0L(true);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0050 A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #1 {all -> 0x00bc, blocks: (B:4:0x001d, B:7:0x002f, B:9:0x0035, B:12:0x0050, B:11:0x004f, B:6:0x002c), top: B:23:0x001d, outer: #0, inners: #2 }] */
            @Override // p000X.C4IU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C41151r4 AJr(Context context2) {
                View c4be;
                int i;
                FbUserSession fbUserSession2 = this.A07;
                C34061dI c34061dI2 = this.A04;
                C0X0 c0x02 = this.A06;
                C24750yX.A0G(c34061dI2, 2);
                C02M.A05("M4HomeNavigationViewFactory.create", 697621676);
                try {
                    C02M.A05("M4HomeNavigationViewFactory.createTabContainerView", 713811084);
                    try {
                        if (((C41121qz) C272118f.A01(83029)).A01()) {
                            C272118f.A01(68049);
                            if (C34831en.A00()) {
                                c4be = C1r3.A00(context2, R.id._name_removed__res_0x7f0b1632);
                                i = 31080739;
                            } else {
                                c4be = new C4BE(context2, c0x02, fbUserSession2, c34061dI2);
                                c4be.setId(R.id._name_removed__res_0x7f0b1632);
                                c4be.setTag(R.id._name_removed__res_0x7f0b08b9, AnonymousClass001.A0K());
                                i = 2065198352;
                            }
                        }
                        C02M.A00(i);
                        FbFrameLayout fbFrameLayoutA00 = C1r3.A00(context2, R.id._name_removed__res_0x7f0b08c8);
                        FbFrameLayout fbFrameLayoutA002 = C1r3.A00(context2, R.id._name_removed__res_0x7f0b13d4);
                        FbFrameLayout fbFrameLayoutA003 = C1r3.A00(context2, R.id._name_removed__res_0x7f0b16cc);
                        FbFrameLayout fbFrameLayoutA004 = C1r3.A00(context2, R.id._name_removed__res_0x7f0b0a42);
                        FbFrameLayout fbFrameLayoutA005 = C1r3.A00(context2, R.id._name_removed__res_0x7f0b0f06);
                        FbFrameLayout fbFrameLayoutA006 = C1r3.A00(context2, R.id._name_removed__res_0x7f0b13f1);
                        FbFrameLayout fbFrameLayout = new FbFrameLayout(context2);
                        fbFrameLayout.setId(R.id._name_removed__res_0x7f0b0d28);
                        fbFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        fbFrameLayout.addView(c4be);
                        fbFrameLayout.addView(fbFrameLayoutA00);
                        fbFrameLayout.addView(fbFrameLayoutA006);
                        fbFrameLayout.addView(fbFrameLayoutA002);
                        fbFrameLayout.addView(fbFrameLayoutA003);
                        fbFrameLayout.addView(fbFrameLayoutA004);
                        fbFrameLayout.addView(fbFrameLayoutA005);
                        C41151r4 c41151r4 = new C41151r4(c4be, fbFrameLayoutA00, fbFrameLayoutA002, fbFrameLayoutA003, fbFrameLayoutA004, fbFrameLayoutA006, fbFrameLayout);
                        C02M.A00(-300726210);
                        return c41151r4;
                    } catch (Throwable th) {
                        C02M.A00(1305470571);
                        throw th;
                    }
                } catch (Throwable th2) {
                    C02M.A00(-1633900443);
                    throw th2;
                }
            }

            @Override // p000X.C4IU
            public ThreadViewSurfaceOptions BJL() {
                return A08;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // p000X.C4IU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void BSa() {
                C0A7 c0a7;
                Fragment fragment;
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                Fragment fragment2 = c41311rKA00.A08;
                if (fragment2 != null) {
                    c0a7 = c41311rKA00.A06;
                    c0a7.A0E(C41311rK.A00(c41311rKA00), 0);
                } else {
                    fragment2 = c41311rKA00.A01;
                    if (fragment2 == null) {
                        c41311rKA00.A0G();
                        fragment = c41311rKA00.A07;
                        if (fragment != null) {
                            C0A7 c0a72 = c41311rKA00.A06;
                            c0a72.A0E(C41311rK.A00(c41311rKA00), 0);
                            c0a72.A0N(fragment);
                            Fragment fragment3 = c41311rKA00.A03;
                            if (fragment3 != null) {
                                ((C33891cx) fragment3).A1Y();
                                ((C33891cx) fragment3).A1f(false);
                            }
                        }
                        c41311rKA00.A0L(true);
                    }
                    c0a7 = c41311rKA00.A06;
                }
                c0a7.A0N(fragment2);
                fragment = c41311rKA00.A07;
                if (fragment != null) {
                }
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void BTi() {
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A08();
                if (!A00()) {
                    C41311rK.A06(c41311rKA00);
                    C41311rK.A07(c41311rKA00);
                }
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void D9f(BRJ brj) {
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A0G();
                c41311rKA00.A0I(brj);
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                C41311rK.A03(c41311rKA00);
            }

            @Override // p000X.C4IU
            public void DA3(EnumC77733jJ enumC77733jJ) {
                C24750yX.A0G(enumC77733jJ, 0);
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A0F();
                c41311rKA00.A0A();
                c41311rKA00.A0B();
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DA4(Fragment fragment) {
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A0G();
                if (c41311rKA00.A03 != null) {
                    C0A7 c0a7 = c41311rKA00.A06;
                    c0a7.A0E(0, 0);
                    if (c41311rKA00.A00 != null) {
                        c0a7.A0P(fragment, R.id._name_removed__res_0x7f0b16eb);
                    } else {
                        c0a7.A0O(fragment, R.id._name_removed__res_0x7f0b16eb);
                    }
                }
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                C41311rK.A03(c41311rKA00);
            }

            @Override // p000X.C4IU
            public void DAI() {
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A0G();
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                if (c41311rKA00.A08 != null) {
                    c41311rKA00.A0E();
                }
                if (c41311rKA00.A01 != null) {
                    c41311rKA00.A0D();
                }
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DAJ() {
                FbUserSession fbUserSession2 = this.A07;
                if (this.A04.A08() || A00()) {
                    C25U c25u = (C25U) C273418w.A0D(this.A01);
                    c25u.A01(fbUserSession2, c25u.A02);
                }
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                Fragment fragment = c41311rKA00.A07;
                if (fragment != null) {
                    C0A7 c0a7 = c41311rKA00.A06;
                    c0a7.A0E(0, R.anim._name_removed__res_0x7f010009);
                    c0a7.A0L(fragment);
                    Fragment fragment2 = c41311rKA00.A03;
                    if (fragment2 != null) {
                        ((C33891cx) fragment2).A1Y();
                    }
                }
                Fragment fragment3 = c41311rKA00.A01;
                if (fragment3 != null) {
                    c41311rKA00.A06.A0N(fragment3);
                } else {
                    c41311rKA00.A0G();
                }
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                c41311rKA00.A0E();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DAT(Integer num) {
                C24750yX.A0G(num, 0);
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A0K(num);
                c41311rKA00.A0A();
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                c41311rKA00.A09();
                c41311rKA00.A0L(true);
            }

            @Override // p000X.C4IU
            public void DAU() {
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                c41311rKA00.A0H();
                c41311rKA00.A0D();
                c41311rKA00.A0L(true);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
            @Override // p000X.C4IU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void DAe(ThreadViewParams threadViewParams) {
                boolean z;
                C0M4 c0m4;
                FbUserSession fbUserSession2;
                FbUserSession fbUserSession3 = this.A07;
                ThreadKey threadKey = threadViewParams.A08;
                boolean zAc4 = false;
                if (!threadKey.A15() && !threadKey.A16()) {
                    C41201r9 c41201r9 = (C41201r9) this.A02.A00.get();
                    zAc4 = c41201r9.A07(threadKey) ? ((MobileConfigUnsafeContext) C41201r9.A02(c41201r9)).Ac4(2342162906232602395L) : true;
                }
                C0M4 c0m42 = this.A00.A00;
                C34781ei c34781ei = (C34781ei) c0m42.get();
                long j = threadViewParams.A03;
                boolean z2 = j > 0;
                ThreadKey threadKey2 = threadViewParams.A08;
                C24750yX.A0G(threadKey2, 2);
                if ((threadKey2.A13() || (threadKey2.A14() && z2)) && !c34781ei.A1T(C18O.A0g(threadKey2)) && C34781ei.A0Y(fbUserSession3)) {
                    EnumC28021Bz enumC28021Bz = threadViewParams.A0E;
                    C2ON c2onA00 = AbstractC70593Md.A00(enumC28021Bz);
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0K(this.A05, c2onA00, threadKey2, Long.valueOf(j), enumC28021Bz.toString(), false);
                        return;
                    }
                    return;
                }
                if (((C34781ei) c0m42.get()).A1M(fbUserSession3, threadKey2, j > 0)) {
                    z = C18N.A1X(C1CO.A08(), 36325471885744655L);
                }
                C41311rK c41311rKA00 = C34011dC.A00(this.A03.A00);
                if (z) {
                    C0A7 c0a7 = c41311rKA00.A06;
                    c0a7.A0E(R.anim._name_removed__res_0x7f01000a, 0);
                    C41311rK.A06(c41311rKA00);
                    if (c41311rKA00.A05 != null || c41311rKA00.A02 != null) {
                        C41311rK.A07(c41311rKA00);
                    }
                    C41291rI c41291rI = c41311rKA00.A0C;
                    ThreadKey threadKey3 = threadViewParams.A08;
                    EnumC28021Bz enumC28021Bz2 = threadViewParams.A0E;
                    long j2 = threadViewParams.A03;
                    C18O.A1K(threadKey3, 0, enumC28021Bz2);
                    Long lValueOf = j2 == 0 ? null : Long.valueOf(j2);
                    C2ON c2onA002 = AbstractC70593Md.A00(enumC28021Bz2);
                    boolean zA13 = threadKey3.A13();
                    C0M4 c0m43 = c41291rI.A02.A00;
                    if (zA13) {
                        C81093pf c81093pf = (C81093pf) c0m43.get();
                        String string = c2onA002.toString();
                        c0m4 = c41291rI.A01.A00;
                        C34781ei c34781ei2 = (C34781ei) c0m4.get();
                        fbUserSession2 = c41291rI.A00;
                        boolean zA1I = c34781ei2.A1I(fbUserSession2, threadKey3);
                        String strValueOf = String.valueOf(threadKey3.A02);
                        c81093pf.A0I(string, strValueOf, zA1I, false);
                        ((C81093pf) c0m43.get()).A0G(AbstractC76793hO.A00(57), strValueOf);
                    } else {
                        C81093pf c81093pf2 = (C81093pf) c0m43.get();
                        String string2 = c2onA002.toString();
                        c0m4 = c41291rI.A01.A00;
                        C34781ei c34781ei3 = (C34781ei) c0m4.get();
                        fbUserSession2 = c41291rI.A00;
                        c81093pf2.A0H(string2, String.valueOf(j2), c34781ei3.A1I(fbUserSession2, threadKey3));
                        ((C81093pf) c0m43.get()).A0G(AbstractC22351AkC.A00(48), String.valueOf(lValueOf));
                    }
                    int iOrdinal = enumC28021Bz2.ordinal();
                    EnumC28021Bz enumC28021Bz3 = iOrdinal != 2 ? iOrdinal != 114 ? iOrdinal != 93 ? iOrdinal != 79 ? null : EnumC28021Bz.A2m : EnumC28021Bz.A2n : EnumC28021Bz.A2g : EnumC28021Bz.A2Y;
                    c0m4.get();
                    Fragment fragmentA00 = C34781ei.A0Y(fbUserSession2) ? AbstractC26253CaO.A00(c2onA002, threadKey3, enumC28021Bz3, lValueOf, false) : AbstractC26252CaN.A00(c2onA002, threadKey3, enumC28021Bz3, lValueOf, false);
                    c0a7.A0O(fragmentA00, R.id._name_removed__res_0x7f0b0a42);
                    c41311rKA00.A02 = fragmentA00;
                } else {
                    c41311rKA00.A0J(threadViewParams, A08);
                }
                c41311rKA00.A0A();
                c41311rKA00.A0B();
                Fragment fragment = c41311rKA00.A07;
                if (fragment != null) {
                    C0A7 c0a72 = c41311rKA00.A06;
                    c0a72.A0E(0, R.anim._name_removed__res_0x7f01000b);
                    c0a72.A0K(fragment);
                }
                c41311rKA00.A09();
                c41311rKA00.A0L(zAc4);
            }

            @Override // p000X.C4IU
            public boolean DEu() {
                return true;
            }
        };
        this.A0P = new AbstractC874945j(c4Di) { // from class: X.1dZ
            {
                C24750yX.A0G(c4Di, 1);
                super.A00 = c4Di;
            }

            @Override // p000X.C4CP
            public void AGQ() {
                this.A00.A0N.AGR();
            }

            @Override // p000X.C4CP
            public void AGS(EnumC680738j enumC680738j) {
                C24750yX.A0G(enumC680738j, 0);
                EnumC680738j enumC680738j2 = EnumC680738j.MENU_TAB;
                C34011dC c34011dC = this.A00;
                if (enumC680738j != enumC680738j2) {
                    C34011dC.A07(c34011dC);
                    return;
                }
                Fragment fragmentA02 = c34011dC.A0O.A02();
                if (fragmentA02 != null) {
                    C34011dC.A01(c34011dC);
                    C34211da.A00(fragmentA02);
                }
            }

            @Override // p000X.C4CP
            public void AGT() {
                C34011dC c34011dC = this.A00;
                Fragment fragmentA00 = C34061dI.A00(c34011dC.A0O, R.id._name_removed__res_0x7f0b08c8);
                if (fragmentA00 == null || fragmentA00.isHidden()) {
                    return;
                }
                c34011dC.A0B();
            }

            @Override // p000X.C4CP
            public void AGb() {
                C34011dC c34011dC = this.A00;
                if (!c34011dC.A0O.A09()) {
                    C34011dC.A03(c34011dC);
                }
                c34011dC.A0N.AGc();
            }

            @Override // p000X.C4CP
            public void AGd() {
                C34011dC c34011dC = this.A00;
                C41311rK c41311rKA00 = C34011dC.A00(c34011dC);
                c41311rKA00.A0H();
                Fragment fragment = c41311rKA00.A04;
                if (fragment != null) {
                    C41311rK.A02(fragment, c41311rKA00);
                    c41311rKA00.A04 = null;
                }
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                c41311rKA00.A0D();
                c41311rKA00.A0L(true);
                c34011dC.A0R.getValue();
                if (!C124205t1.A00()) {
                    C34011dC.A06(c34011dC, true);
                }
                C34011dC.A04(c34011dC);
            }

            @Override // p000X.C4CP
            public void AGg() {
                C34011dC c34011dC = this.A00;
                C34011dC.A03(c34011dC);
                c34011dC.A0N.BSa();
                c34011dC.A0A();
            }

            @Override // p000X.C4CP
            public DrawerFolderKey Ahe() {
                C34061dI c34061dI2 = this.A00.A0O;
                Fragment fragmentA00 = C34061dI.A00(c34061dI2, R.id._name_removed__res_0x7f0b16eb);
                if (fragmentA00 == null || fragmentA00.isHidden()) {
                    return null;
                }
                LifecycleOwner lifecycleOwnerA00 = C34061dI.A00(c34061dI2, R.id._name_removed__res_0x7f0b16eb);
                C24750yX.A0K(lifecycleOwnerA00, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.interfaces.DrawerFolderFragment");
                return ((C4IY) lifecycleOwnerA00).Akf();
            }

            @Override // p000X.C4CP
            public void CfX(Integer num) {
                C24750yX.A0G(num, 0);
                Integer num2 = C0RG.A03;
                C24750yX.A0G(num2, 1);
                this.A00.A0G(num, num2);
            }

            @Override // p000X.C4CP
            public void CfZ(BRJ brj, EnumC680738j enumC680738j) {
                C24750yX.A0I(brj, enumC680738j);
                this.A00.A0E(brj, enumC680738j);
            }

            @Override // p000X.C4CP
            public void Cfa(Fragment fragment, BRJ brj, EnumC680738j enumC680738j) {
                C24750yX.A0G(enumC680738j, 2);
                this.A00.A0D(fragment, enumC680738j);
            }

            @Override // p000X.C4CP
            public void Cff(EnumC77733jJ enumC77733jJ) {
                C24750yX.A0G(enumC77733jJ, 0);
                this.A00.A0N.DA3(enumC77733jJ);
            }

            @Override // p000X.C4CP
            public void Cfx(Integer num) {
                C24750yX.A0G(num, 0);
                C34011dC c34011dC = this.A00;
                c34011dC.A0N.DAT(num);
                ((C25U) C273418w.A0D(c34011dC.A0G)).A01(c34011dC.A07, "search");
            }

            @Override // p000X.C4CP
            public void Cg5(Bundle bundle, EnumC34711eb enumC34711eb) {
                C24750yX.A0G(enumC34711eb, 0);
                this.A00.A0C(bundle, enumC34711eb);
            }

            @Override // p000X.C4CP
            public void Cg8(ThreadViewParams threadViewParams) {
                C24750yX.A0G(threadViewParams, 0);
                this.A00.A0F(threadViewParams);
            }

            @Override // p000X.C4CP
            public void D6h(int i) {
                C34011dC c34011dC = this.A00;
                Fragment fragmentA02 = c34011dC.A0O.A02();
                if (fragmentA02 != null) {
                    C34011dC.A01(c34011dC);
                    ((C33891cx) fragmentA02).A1a(i);
                }
            }

            @Override // p000X.C4CP
            public void DAV(C70203Jt c70203Jt) {
                C34011dC c34011dC = this.A00;
                C41311rK c41311rKA00 = C34011dC.A00(c34011dC);
                c41311rKA00.A0G();
                if (c41311rKA00.A03 != null) {
                    C0A7 c0a7 = c41311rKA00.A06;
                    c0a7.A0E(R.anim._name_removed__res_0x7f01000a, 0);
                    Fragment fragment = c41311rKA00.A04;
                    if (fragment == null) {
                        C34491e2 c34491e2A02 = C34491e2.A02(c70203Jt);
                        c0a7.A0O(c34491e2A02, R.id._name_removed__res_0x7f0b13f1);
                        c41311rKA00.A04 = c34491e2A02;
                    } else {
                        c0a7.A0N(fragment);
                    }
                }
                C41311rK.A04(c41311rKA00);
                C41311rK.A05(c41311rKA00);
                C41311rK.A03(c41311rKA00);
                c34011dC.A0R.getValue();
                if (!C124205t1.A00()) {
                    C34011dC.A06(c34011dC, false);
                }
                C34011dC.A04(c34011dC);
            }

            @Override // p000X.C4CP
            public void DJQ(int i, int i2) {
                C1ZS c1zs = this.A00.A0Q.A00;
                Window window = c1zs.A0U().getWindow();
                if (window != null) {
                    C272118f.A01(68296);
                    FbUserSession fbUserSession2 = c1zs.A0D;
                    if (C43331vN.A00(fbUserSession2)) {
                        ((C43341vO) C28231Dh.A01(c1zs.A0U(), 67513)).A02(window, fbUserSession2, i, i2);
                    } else {
                        AbstractC272018e.A05(49152);
                        C93774aF.A01(window, i, i2);
                    }
                }
            }
        };
    }

    public static final C41311rK A00(C34011dC c34011dC) {
        C0X0 c0x0 = c34011dC.A06;
        C34211da c34211daA01 = A01(c34011dC);
        C34221db c34221db = (C34221db) c34011dC.A0K.A00.get();
        C41291rI c41291rI = (C41291rI) c34011dC.A0E.A00.get();
        C34261df c34261df = (C34261df) c34011dC.A0I.A00.get();
        C34281dh c34281dh = (C34281dh) c34011dC.A0H.A00.get();
        C34311dk c34311dk = (C34311dk) c34011dC.A0A.A00.get();
        FbUserSession fbUserSession = c34011dC.A07;
        C34471e0 c34471e0A00 = c34311dk.A00(fbUserSession);
        C41301rJ c41301rJ = (C41301rJ) c34011dC.A0B.A00.get();
        C34241dd c34241dd = (C34241dd) c34011dC.A0F.A00.get();
        C34301dj c34301dj = (C34301dj) c34011dC.A0J.A00.get();
        C24750yX.A0G(c34211daA01, 1);
        C24750yX.A0G(c34221db, 2);
        C24750yX.A0G(c41291rI, 3);
        C24750yX.A0G(c34261df, 4);
        C24750yX.A0G(c34281dh, 5);
        C24750yX.A0G(c41301rJ, 7);
        C24750yX.A0G(c34241dd, 8);
        C24750yX.A0G(c34301dj, 9);
        return new C41311rK(c0x0, fbUserSession, c34281dh, c34471e0A00, c34241dd, c34301dj, c41301rJ, c34211daA01, c34261df, c41291rI, c34221db);
    }

    public static final C34211da A01(C34011dC c34011dC) {
        return (C34211da) c34011dC.A0T.A00.get();
    }

    private final void A02() {
        A0C(null, EnumC34711eb.A0A);
        C41311rK c41311rKA00 = A00(this);
        c41311rKA00.A0G();
        C41311rK.A04(c41311rKA00);
        C41311rK.A05(c41311rKA00);
        c41311rKA00.A0E();
        c41311rKA00.A0D();
        c41311rKA00.A0C();
        c41311rKA00.A0L(true);
        A06(this, true);
        A04(this);
    }

    public static final void A03(C34011dC c34011dC) {
        if (c34011dC.A0O.A08() || c34011dC.A0H()) {
            C25U c25u = (C25U) c34011dC.A0G.A00.get();
            c25u.A01(c34011dC.A07, c25u.A02);
        }
    }

    public static final void A04(C34011dC c34011dC) {
        Fragment fragmentA02 = c34011dC.A0O.A02();
        if (fragmentA02 != null) {
            A01(c34011dC);
            ((C33891cx) fragmentA02).A1Z();
        }
    }

    public static final void A05(final C34011dC c34011dC, final ThreadViewParams threadViewParams) {
        c34011dC.A0N.DAe(threadViewParams);
        c34011dC.A0A();
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604631875591433L);
        if (jAxI != (C0RG.A00.intValue() != 0 ? 2L : 0L)) {
            String str = jAxI == (C0RG.A0C.intValue() != 0 ? 2L : 0L) ? "ForUiThread" : "UiIdle";
            C1IT c1it = (C1IT) C272118f.A01(67028);
            C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
            c1i7.A01 = new Runnable() { // from class: X.6j7
                public static final String __redex_internal_original_name = "M4HomeNavigationUiController$navigateToThread$1";

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass472 anonymousClass472;
                    C41311rK c41311rKA00 = C34011dC.A00(this.A00);
                    ThreadViewParams threadViewParams2 = threadViewParams;
                    List<Fragment> list = c41311rKA00.A0D;
                    for (Fragment fragment : list) {
                        ThreadKey threadKey = threadViewParams2.A08;
                        ThreadKey threadKeyBIw = null;
                        if ((fragment instanceof AnonymousClass472) && (anonymousClass472 = (AnonymousClass472) fragment) != null) {
                            threadKeyBIw = anonymousClass472.BIw();
                        }
                        if (!C24750yX.areEqual(threadKey, threadKeyBIw)) {
                            c41311rKA00.A06.A0L(fragment);
                        }
                    }
                    AbstractC11850Vz.A08(list, new C61882rI(5, c41311rKA00, threadViewParams2));
                    c41311rKA00.A0L(false);
                }
            };
            c1i7.A03("RemoveHiddenMsysThreadView");
            c1i7.A02(str);
            c1it.A03(c1i7.A01(), "ReplaceExisting");
        }
        Fragment fragmentA00 = C34061dI.A00(c34011dC.A0O, R.id._name_removed__res_0x7f0b16cc);
        if (fragmentA00 instanceof C34231dc) {
            C34231dc c34231dc = (C34231dc) fragmentA00;
            if (!c34231dc.isHidden()) {
                c34231dc.A1Z();
            }
        }
        FKV fkv = threadViewParams.A0D;
        ThreadKey threadKeyA0P = threadViewParams.A08;
        if (fkv != null) {
            long j = threadKeyA0P.A04;
            if (j <= -1) {
                InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("invalid_thread_key_for_logging_public_channel_open", 817894169);
                interfaceC09250JqACl.A8b("thread_key_fbid", j);
                interfaceC09250JqACl.report();
            } else {
                threadKeyA0P = fkv == FKV.A03 ? ThreadKey.A0P(C2M9.A0S, j) : ThreadKey.A07(j);
            }
        }
        if (threadViewParams.A0E != EnumC28021Bz.A0b) {
            C25U c25u = (C25U) c34011dC.A0G.A00.get();
            FbUserSession fbUserSession = c34011dC.A07;
            ThreadPreviewParams threadPreviewParams = threadViewParams.A0F;
            c25u.A00(fbUserSession, threadKeyA0P, threadPreviewParams != null ? Boolean.valueOf(threadPreviewParams.A03) : null, Boolean.valueOf(threadViewParams.A0b));
        }
    }

    public static final void A06(C34011dC c34011dC, boolean z) {
        Fragment fragmentA02 = c34011dC.A0O.A02();
        if (fragmentA02 != null) {
            A01(c34011dC);
            ((C33891cx) fragmentA02).A1e(z);
        }
    }

    public static final boolean A07(C34011dC c34011dC) {
        if (!((C41121qz) C273418w.A0D(c34011dC.A0C)).A00()) {
            return false;
        }
        ((C124375tN) C28231Dh.A01(c34011dC.A05, 82511)).A00(new FolderNameDrawerFolderKey(EnumC28011By.A0M));
        c34011dC.A02();
        return true;
    }

    public final ThreadKey A08() {
        C34061dI c34061dI = this.A0O;
        LifecycleOwner lifecycleOwnerA00 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0d28);
        if (lifecycleOwnerA00 == null) {
            lifecycleOwnerA00 = c34061dI.A03();
        }
        Fragment fragmentA02 = c34061dI.A02();
        if (!(lifecycleOwnerA00 instanceof AnonymousClass472)) {
            if (!(fragmentA02 instanceof C33891cx)) {
                return null;
            }
            C33891cx c33891cx = (C33891cx) fragmentA02;
            if (c33891cx.A06 == null) {
                return null;
            }
            C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
            C24750yX.A0G(enumC34711ebA1X, 1);
            if (enumC34711ebA1X != EnumC34711eb.A03) {
                return null;
            }
            lifecycleOwnerA00 = childFragmentManager.A0a("AI_STUDIO");
            if (!(lifecycleOwnerA00 instanceof AnonymousClass472)) {
                return null;
            }
        }
        AnonymousClass472 anonymousClass472 = (AnonymousClass472) lifecycleOwnerA00;
        if (anonymousClass472 != null) {
            return anonymousClass472.BIw();
        }
        return null;
    }

    public final String A09() {
        try {
            C34061dI c34061dI = this.A0O;
            if (c34061dI.A07()) {
                LifecycleOwner lifecycleOwnerA00 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0f06);
                if (lifecycleOwnerA00 instanceof InterfaceC83863v3) {
                    return ((InterfaceC83863v3) lifecycleOwnerA00).AYw();
                }
            } else {
                if (!c34061dI.A09()) {
                    if (c34061dI.A08()) {
                        return "search";
                    }
                    if (!c34061dI.A06()) {
                        return null;
                    }
                    Fragment fragmentA02 = c34061dI.A02();
                    if (fragmentA02 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    A01(this);
                    EnumC34711eb enumC34711ebA1X = ((C33891cx) fragmentA02).A1X();
                    if (enumC34711ebA1X == EnumC34711eb.A0A) {
                        C0X0 c0x0 = this.A06;
                        if (c0x0.A0T() > 0) {
                            C0WG c0wgA0d = c0x0.A0d(c0x0.A0T() - 1);
                            C24750yX.A0C(c0wgA0d);
                            LifecycleOwner lifecycleOwnerA0a = c0x0.A0a(((C0A7) c0wgA0d).A0A);
                            if (lifecycleOwnerA0a != null && (lifecycleOwnerA0a instanceof InterfaceC83863v3)) {
                                return ((InterfaceC83863v3) lifecycleOwnerA0a).AYw();
                            }
                        }
                    }
                    return AbstractC10760Rg.A0Z("tab_", enumC34711ebA1X.name());
                }
                LifecycleOwner lifecycleOwnerA002 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b16cc);
                if (lifecycleOwnerA002 instanceof InterfaceC83863v3) {
                    return ((InterfaceC83863v3) lifecycleOwnerA002).AYw();
                }
            }
            return "thread";
        } catch (IndexOutOfBoundsException | ConcurrentModificationException unused) {
            return "fragment_backstack_changed";
        }
    }

    public final void A0A() {
        if (((C41301rJ) this.A0B.A00.get()).A02.getValue() != null) {
            Fragment fragmentAkg = this.A0O.Akg();
            if (fragmentAkg instanceof AbstractC140106h3) {
                ((AbstractC140106h3) fragmentAkg).A1k();
            }
        }
    }

    @NeverInline
    public final void A0B() {
        A03(this);
        this.A0N.DAI();
        A06(this, true);
        A04(this);
    }

    public final void A0C(Bundle bundle, EnumC34711eb enumC34711eb) {
        C02M.A05("M4HomeNavigationUiController.navigateToTab", 574815139);
        try {
            C34061dI c34061dI = this.A0O;
            if (!c34061dI.A06()) {
                A0B();
            }
            Fragment fragmentA02 = c34061dI.A02();
            if (fragmentA02 == null) {
                throw AnonymousClass001.A0O();
            }
            A01(this);
            ((C33891cx) fragmentA02).A1b(bundle, enumC34711eb);
            C02M.A00(-144856697);
        } catch (Throwable th) {
            C02M.A00(1135286527);
            throw th;
        }
    }

    public final void A0D(Fragment fragment, EnumC680738j enumC680738j) {
        C33891cx c33891cx;
        if (enumC680738j != EnumC680738j.MENU_TAB) {
            A0C(null, EnumC34711eb.A0A);
            this.A0N.DA4(fragment);
            A06(this, false);
            A04(this);
            return;
        }
        C41311rK c41311rKA00 = A00(this);
        c41311rKA00.A0G();
        c41311rKA00.A0C();
        c41311rKA00.A0L(true);
        Fragment fragmentA02 = this.A0O.A02();
        if (!(fragmentA02 instanceof C33891cx) || (c33891cx = (C33891cx) fragmentA02) == null) {
            return;
        }
        c33891cx.A1c(fragment);
    }

    public final void A0E(BRJ brj, EnumC680738j enumC680738j) {
        FolderNameDrawerFolderKey folderNameDrawerFolderKey;
        if (enumC680738j == EnumC680738j.MENU_TAB) {
            C41311rK c41311rKA00 = A00(this);
            c41311rKA00.A0G();
            c41311rKA00.A0C();
            c41311rKA00.A0L(true);
            Fragment fragmentA02 = this.A0O.A02();
            C33891cx c33891cx = fragmentA02 instanceof C33891cx ? (C33891cx) fragmentA02 : null;
            if (((C41301rJ) C273418w.A0D(this.A0B)).A02.getValue() != null) {
                Fragment fragmentA00 = C141206j6.A00(this.A07, brj);
                if (c33891cx != null) {
                    c33891cx.A1c(fragmentA00);
                    return;
                }
                return;
            }
            return;
        }
        DrawerFolderKey drawerFolderKey = brj.A03;
        EnumC28011By enumC28011By = (!(drawerFolderKey instanceof FolderNameDrawerFolderKey) || (folderNameDrawerFolderKey = (FolderNameDrawerFolderKey) drawerFolderKey) == null) ? null : folderNameDrawerFolderKey.A00;
        EnumC28011By enumC28011By2 = EnumC28011By.A0M;
        if (enumC28011By == enumC28011By2) {
            A02();
            ((C124375tN) C28231Dh.A01(this.A05, 82511)).A00(new FolderNameDrawerFolderKey(enumC28011By2));
            return;
        }
        A0C(null, EnumC34711eb.A0A);
        A01(this);
        Fragment fragmentA022 = this.A0O.A02();
        if (fragmentA022 != null) {
            C0X0 childFragmentManager = fragmentA022.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            if (childFragmentManager.A0a("INBOX") != null) {
                this.A0N.D9f(brj);
                A06(this, false);
                A04(this);
            }
        }
    }

    public final void A0F(ThreadViewParams threadViewParams) {
        ListenableFuture listenableFutureA00;
        C02M.A05("M4HomeNavigationUiController.showThread", 393304013);
        try {
            ((C29321Iv) this.A09.A00.get()).A04(5505032);
            FbUserSession fbUserSession = this.A07;
            Context context = this.A05;
            ((C21S) AbstractC29061Hl.A04(context, fbUserSession, 66056)).A00(context, threadViewParams.A08, true);
            C41191r8 c41191r8 = this.A01;
            if (c41191r8 != null) {
                C34041dG c34041dG = this.A0V;
                C24750yX.A0G(c34041dG, 1);
                C02M.A05("PlatypusExperimentThreadViewLauncher.showThread", 381182732);
                try {
                    C41201r9 c41201r9 = c41191r8.A0A;
                    if (((MobileConfigUnsafeContext) C41201r9.A02(c41201r9)).Ac4(36319897020153641L)) {
                        ThreadKey threadKey = threadViewParams.A08;
                        if (ThreadKey.A0q(threadKey)) {
                            Context context2 = c41191r8.A00;
                            C2BR c2br = (C2BR) C273318u.A05(context2, 66826);
                            FbUserSession fbUserSession2 = c41191r8.A01;
                            C2BW c2bw = (C2BW) AbstractC29061Hl.A04(context2, fbUserSession2, 69180);
                            C2BK c2bk = (C2BK) AbstractC29061Hl.A06(fbUserSession2, 66825);
                            C2BT c2btA00 = c2br.A00(context2, fbUserSession2, UserKey.A00(Long.valueOf(threadKey.A02)));
                            c2btA00.A01 = new C187188rL(new C187188rL(c2bw.A00(c2bw.A01(C2BX.A00)), c2bk, 1), c2bk, 0);
                            listenableFutureA00 = c2btA00.A00();
                        } else {
                            listenableFutureA00 = C1E6.A09(C0Es.A00);
                            C24750yX.A0C(listenableFutureA00);
                        }
                        C1E6.A0E(new C64082vJ(2, c41191r8, c34041dG, threadViewParams), listenableFutureA00, (ExecutorService) C272118f.A01(16449));
                    } else {
                        C41191r8.A00(c41191r8, c34041dG, threadViewParams, c41201r9.A07(threadViewParams.A08));
                    }
                    C02M.A00(-1191677847);
                } catch (Throwable th) {
                    C02M.A00(-613557630);
                    throw th;
                }
            } else {
                this.A03 = threadViewParams;
            }
            C02M.A00(1039189541);
        } catch (Throwable th2) {
            C02M.A00(-937444531);
            throw th2;
        }
    }

    public final void A0G(Integer num, Integer num2) {
        C24750yX.A0I(num, num2);
        C141206j6 c141206j6 = (C141206j6) ((C41301rJ) C273418w.A0D(this.A0B)).A02.getValue();
        if (c141206j6 != null) {
            boolean zA01 = ((C41121qz) C273418w.A0D(this.A0C)).A01();
            int i = R.id._name_removed__res_0x7f0b0d28;
            if (zA01) {
                i = R.id._name_removed__res_0x7f0b1632;
            }
            c141206j6.A03(this.A0O.Akg(), this.A06, this.A07, num, num2, i);
        }
    }

    public final boolean A0H() {
        C34061dI c34061dI = this.A0O;
        return c34061dI.A09() || c34061dI.A07() || c34061dI.A05();
    }

    @Override // p000X.C44B
    public Map Ail() {
        C34061dI c34061dI = this.A0O;
        LifecycleOwner lifecycleOwnerA00 = C34061dI.A00(c34061dI, R.id._name_removed__res_0x7f0b0d28);
        if (lifecycleOwnerA00 == null) {
            lifecycleOwnerA00 = c34061dI.A03();
        }
        return lifecycleOwnerA00 instanceof C44B ? ((C44B) lifecycleOwnerA00).Ail() : RegularImmutableMap.A03;
    }
}
