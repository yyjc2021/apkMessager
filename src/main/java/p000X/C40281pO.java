package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.banner.BasicBannerNotificationView;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.1pO */
/* loaded from: classes2.dex */
public final class C40281pO extends C4LP {
    public View A00;
    public MigColorScheme A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final Context A0E;
    public final C1Ae A0F;

    public C40281pO(C1Ae c1Ae) {
        super("SystemMuteWarningNotification");
        this.A0F = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026);
        this.A0E = context;
        this.A06 = C27791Ba.A00(context, 131212);
        this.A0A = C273318u.A03(interfaceC76673fl, 68766);
        this.A0C = C273318u.A03(interfaceC76673fl, 67053);
        this.A09 = C273518x.A00(66066);
        this.A08 = C273318u.A03(interfaceC76673fl, 66318);
        this.A01 = (MigColorScheme) AbstractC272018e.A08(null, interfaceC76673fl, 66203);
        this.A07 = C273318u.A03(interfaceC76673fl, 98573);
        this.A03 = C273518x.A00(16424);
        this.A04 = C273518x.A00(16436);
        this.A0D = C273518x.A00(16398);
        this.A0B = C273518x.A00(66962);
        this.A05 = C273318u.A03(interfaceC76673fl, 67974);
        this.A02 = (Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026);
        ((C40391pZ) this.A0B.A00.get()).A00 = this;
    }

    public static final void A00(final FbUserSession fbUserSession, final C40281pO c40281pO) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312556918543630L)) {
            Runnable runnable = new Runnable() { // from class: X.3Z8
                public static final String __redex_internal_original_name = "SystemMuteSettingNotification$createBannerNotificationRunnable$1";

                @Override // java.lang.Runnable
                @NeverInline
                public final void run() {
                    final C40281pO c40281pO2 = c40281pO;
                    boolean zA03 = ((C40331pT) C273418w.A0D(c40281pO2.A0C)).A03();
                    Executor executorA0E = C273418w.A0E(c40281pO2.A0D);
                    final FbUserSession fbUserSession2 = fbUserSession;
                    final AnonymousClass482 anonymousClass482 = c40281pO;
                    executorA0E.execute(!zA03 ? new Runnable() { // from class: X.3Z9
                        public static final String __redex_internal_original_name = "SystemMuteSettingNotification$onSystemLevelNotificationSettingOff$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C40281pO c40281pO3 = c40281pO2;
                            C40191pC c40191pC = ((C4LP) c40281pO3).A00;
                            FbUserSession fbUserSession3 = fbUserSession2;
                            AnonymousClass482 anonymousClass4822 = anonymousClass482;
                            if (c40191pC.A09(anonymousClass4822) || ((C4LP) c40281pO3).A00.A08(anonymousClass4822)) {
                                ((AbstractC30199ECs) C273418w.A0D(c40281pO3.A07)).A07(fbUserSession3);
                            }
                        }
                    } : new Runnable() { // from class: X.3Y7
                        public static final String __redex_internal_original_name = "SystemMuteSettingNotification$onSystemLevelNotificationSettingOn$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((C4LP) c40281pO2).A00.A05(anonymousClass482);
                        }
                    });
                }
            };
            if (C273418w.A07(c40281pO.A03).A0A()) {
                C273418w.A0E(c40281pO.A04).execute(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (((C4LP) c40281pO).A00 != null) {
            if (((C40331pT) c40281pO.A0C.A00.get()).A03()) {
                ((C4LP) c40281pO).A00.A05(c40281pO);
            } else if (((C4LP) c40281pO).A00.A09(c40281pO) || ((C4LP) c40281pO).A00.A08(c40281pO)) {
                ((AbstractC30199ECs) c40281pO.A07.A00.get()).A07(fbUserSession);
            }
        }
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A0A.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342419089138434L)) {
            View viewInflate = ((LayoutInflater) this.A06.A00.get()).inflate(C01932._name_removed__res_0x7f1e00a0, viewGroup, false);
            if (viewInflate == null) {
                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.common.banner.BasicBannerNotificationView");
                throw C0RU.createAndThrow();
            }
            BasicBannerNotificationView basicBannerNotificationView = (BasicBannerNotificationView) viewInflate;
            String string = this.A02.getString(2132033892);
            C24750yX.A0C(string);
            basicBannerNotificationView.A0F(new C79693n5(new ColorDrawable(this.A01.B7L()), null, ImmutableList.m410of(), ImmutableList.m410of(), string, C0RG.A01, 0.0f, 0, 0));
            basicBannerNotificationView.setOnClickListener(new C3N9(this, fbUserSessionA06, 2));
            this.A00 = basicBannerNotificationView;
            return basicBannerNotificationView;
        }
        Context context = this.A02;
        C2GO c2goA00 = C2GL.A00(new C41681s6(context));
        long j = C25178Brj.A08;
        MigColorScheme migColorScheme = this.A01;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A15;
        String string2 = context.getString(2132033849);
        String string3 = context.getString(2132028973);
        Integer num = C0RG.A01;
        c2goA00.A2P(new C25178Brj(new C3N9(this, fbUserSessionA06, 1), enumC34131dQ, migColorScheme, num, num, string2, string3));
        c2goA00.A15(this.A01.BHB());
        LithoView lithoViewA01 = LithoView.A01(context, c2goA00.A2N());
        this.A00 = lithoViewA01;
        C24750yX.A0F(lithoViewA01);
        return lithoViewA01;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void BwE(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        if (C24750yX.areEqual(this.A01, migColorScheme)) {
            return;
        }
        this.A01 = migColorScheme;
        if (super.A00.A08(this)) {
            FbUserSession fbUserSessionA00 = C1BN.A00();
            super.A00.A05(this);
            A00(fbUserSessionA00, this);
        }
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A05.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323646525559165L)) {
            return;
        }
        C0M4 c0m4 = this.A09.A00;
        if (((InterfaceC879447u) c0m4.get()).BAO() != C0RG.A0j) {
            ((InterfaceC879447u) c0m4.get()).BAO();
            if (!((InterfaceC879447u) c0m4.get()).BZb() && !((InterfaceC879447u) c0m4.get()).BRy()) {
                ((InterfaceC879447u) c0m4.get()).CrR(null);
                return;
            }
        }
        A00(fbUserSessionA06, this);
    }
}
