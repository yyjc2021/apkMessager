package com.facebook.zero.rewritenative;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.common.BootstrapRequestName;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.tigon.interceptors.RequestInterceptor;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.AbstractC41861sQ;
import p000X.AbstractC57752iI;
import p000X.AbstractC59312mB;
import p000X.AbstractC90794Lp;
import p000X.C0M4;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1Dq;
import p000X.C1EN;
import p000X.C1QL;
import p000X.C20050pB;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C28051Cd;
import p000X.C28991He;
import p000X.C30841Pv;
import p000X.C30851Pw;
import p000X.C36881iW;
import p000X.C41771sF;
import p000X.C45K;
import p000X.C48D;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4EA;
import p000X.C4GU;
import p000X.C59252m5;
import p000X.C59282m8;
import p000X.C59322mE;
import p000X.C59332mF;
import p000X.C59342mG;
import p000X.C59352mH;
import p000X.C63292tg;
import p000X.EnumC57432hl;
import p000X.InterfaceC76143eZ;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class ZeroNativeRequestInterceptor extends RequestInterceptor implements InterfaceC76143eZ, C4GU, C48D, C45K {
    public static final C0M4 bootstrapEnabledRequestsWithExtra = new C0M4() { // from class: X.2m2
        @Override // p000X.C0M4, p000X.InterfaceC12750aj
        public final Object get() {
            C0M4 c0m4 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
            C1F6 c1f6 = new C1F6();
            c1f6.A07(BootstrapRequestName.A00);
            c1f6.A08("fetchZeroToken");
            c1f6.A08("mobile_config_request:mobileconfigsessionless");
            c1f6.A08(AbstractC44809L6o.A00(420));
            return c1f6.build();
        }
    };
    public final C0M4 dialtoneController;
    public final FbSharedPreferences fbSharedPreferences;
    public final C0M4 gqlConfigObserver;
    public Context injectedContext;
    public boolean mBootstrapOptinFixEnabled;
    public final C0M4 mDefaultPhoneIdStore;
    public final C0M4 mExperimentConfigObserver;
    public final C0M4 mExperimentProvider;
    public ImmutableSet mLastFeatures;
    public ImmutableList mLastRewriteRules;
    public final C0M4 mLocalBroadcastManager;
    public final C0M4 mMobileConfig;
    public final C59252m5 mRuleObserver;
    public final Object mRulesChangedLock;
    public final C0M4 mUniqueIdForDeviceHolder;
    public final C0M4 mUnknownStateManager;
    public boolean mUseBootstrapZeroNative;
    public final C0M4 mZeroBalancePingController;
    public final C41771sF mZeroTokenManager = (C41771sF) C272118f.A01(16702);
    public final C0M4 mZeroValuesManager;
    public final C0M4 sessionlessMC;

    static {
        C20050pB.loadLibrary("rewritenativeinterceptor");
    }

    public ZeroNativeRequestInterceptor() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.mMobileConfig = c273418wA00;
        this.sessionlessMC = C273518x.A00(131090);
        this.fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C271818c c271818c = new C271818c(16860);
        this.mUnknownStateManager = c271818c;
        this.mRuleObserver = (C59252m5) C272118f.A01(16859);
        this.gqlConfigObserver = new C271818c(16861);
        C271818c c271818c2 = new C271818c(98397);
        this.dialtoneController = c271818c2;
        C271918d c271918d = new C271918d(66202);
        this.mExperimentProvider = c271918d;
        this.mExperimentConfigObserver = new C271818c(16862);
        Context contextA00 = FbInjector.A00();
        this.injectedContext = contextA00;
        C27801Bb c27801Bb = new C27801Bb(contextA00, 65619);
        this.mLocalBroadcastManager = c27801Bb;
        C271818c c271818c3 = new C271818c(16825);
        this.mZeroBalancePingController = c271818c3;
        this.mZeroValuesManager = new C271918d(65997);
        this.mUniqueIdForDeviceHolder = new C271818c(114698);
        this.mDefaultPhoneIdStore = new C271818c(65570);
        this.mRulesChangedLock = new Object();
        this.mLastFeatures = null;
        this.mLastRewriteRules = null;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        c271918d.get();
        final int i = 0;
        boolean zAc5 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac5(2342168734501722858L, false);
        final int i2 = 1;
        boolean zAc52 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac5(36314158941151358L, true);
        boolean zAc53 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac5(36314137466314872L, true);
        boolean zAc54 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.sessionlessMC.get())).Ac5(18299781906505858L, true);
        boolean zA0R = ((AbstractC90794Lp) c271818c2.get()).A0R();
        boolean zA0T = ((AbstractC90794Lp) c271818c2.get()).A0T();
        boolean zA03 = ((C59282m8) c271818c.get()).A03();
        boolean zA04 = AbstractC59312mB.A04.A04(fbUserSessionA06);
        String strA0F = ((AbstractC90794Lp) c271818c2.get()).A0F();
        String strA0G = this.mZeroTokenManager.A0G();
        String strA03 = AbstractC41861sQ.A03(strA0G == null ? "" : strA0G);
        String strA0G2 = this.mZeroTokenManager.A0G();
        strA0G2 = strA0G2 == null ? "" : strA0G2;
        String str = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.sessionlessMC.get())).Ac5(2324153867841001704L, true) ? C30851Pw.A00((C30851Pw) this.mUniqueIdForDeviceHolder.get()).A01 : "";
        String strA04 = (!(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.sessionlessMC.get())).Ac4(2324154512085900105L) || C18N.A1X(C18N.A0N(this.sessionlessMC), 2324154615165115279L)) || (strA04 = ((C30841Pv) this.mDefaultPhoneIdStore.get()).A04(C1QL.A16)) == null) ? "" : strA04;
        C0M4 c0m4 = c273418wA00.A00;
        this.mHybridData = initHybrid(zAc5, zAc53, zAc54, zA0R, zA0T, zA03, zA04, strA0F, strA03, strA0G2, str, strA04, ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36324557056988861L), maybeGetOverridenCarrierIdForDogfooding(fbUserSessionA06), ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36324973668751396L), ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).BGD(36887923622217487L), ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36319497586490735L), ((C59282m8) c271818c.get()).A03());
        this.mUseBootstrapZeroNative = zAc52;
        this.mBootstrapOptinFixEnabled = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36319497585573227L);
        updateDefaultBootstrapRequests();
        c271918d.get();
        C59332mF c59332mFA00 = ((C59322mE) this.gqlConfigObserver.get()).A00();
        updateConfig(true, c59332mFA00.A01, c59332mFA00.A02, c59332mFA00.A00, c59332mFA00.A03);
        nativeInterceptorExperimentConfigUpdated(((C59342mG) this.mExperimentConfigObserver.get()).A00());
        ((InterfaceC88924Cq) this.mMobileConfig.get()).A5Y(new C4EA(this, i) { // from class: X.2sF

            /* renamed from: $t */
            public final int f165$t;
            public final Object A00;

            {
                this.f165$t = i;
                this.A00 = this;
            }

            @Override // p000X.C4EA
            public int Afn() {
                switch (this.f165$t) {
                    case 0:
                        return 86559;
                    case 1:
                        return 23594;
                    case 2:
                        return 23668;
                    case 3:
                        return 29532;
                    default:
                        return 83079;
                }
            }

            @Override // p000X.C4EA
            public void Bx0() {
                ZeroNativeRequestInterceptor zeroNativeRequestInterceptor;
                InterfaceC88924Cq interfaceC88924CqA0N;
                boolean z;
                C1DO c1do;
                long j;
                int i3 = this.f165$t;
                Object obj = this.A00;
                switch (i3) {
                    case 0:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor2 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m42 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor2.setZeroRatingEnabled(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor2.mMobileConfig)).AcE(C1DO.A07, 2342168734501722858L, false));
                        return;
                    case 1:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor3 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m43 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor3.setUseBackupRewriteRules(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor3.mMobileConfig)).AcE(C1DO.A07, 36314137466314872L, true));
                        return;
                    case 2:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor4 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m44 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor4.mUseBootstrapZeroNative = ((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor4.mMobileConfig)).AcE(C1DO.A07, 36314158941151358L, true);
                        zeroNativeRequestInterceptor4.updateDefaultBootstrapRequests();
                        return;
                    case 3:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m45 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 18299781906505858L;
                        break;
                    default:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m46 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 2324153867841001704L;
                        break;
                }
                zeroNativeRequestInterceptor.setUseSessionlessBackupRewriteRules(((MobileConfigUnsafeContext) interfaceC88924CqA0N).AcE(c1do, j, z));
            }
        });
        ((InterfaceC88924Cq) this.mMobileConfig.get()).A5Y(new C4EA(this, i2) { // from class: X.2sF

            /* renamed from: $t */
            public final int f165$t;
            public final Object A00;

            {
                this.f165$t = i2;
                this.A00 = this;
            }

            @Override // p000X.C4EA
            public int Afn() {
                switch (this.f165$t) {
                    case 0:
                        return 86559;
                    case 1:
                        return 23594;
                    case 2:
                        return 23668;
                    case 3:
                        return 29532;
                    default:
                        return 83079;
                }
            }

            @Override // p000X.C4EA
            public void Bx0() {
                ZeroNativeRequestInterceptor zeroNativeRequestInterceptor;
                InterfaceC88924Cq interfaceC88924CqA0N;
                boolean z;
                C1DO c1do;
                long j;
                int i3 = this.f165$t;
                Object obj = this.A00;
                switch (i3) {
                    case 0:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor2 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m42 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor2.setZeroRatingEnabled(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor2.mMobileConfig)).AcE(C1DO.A07, 2342168734501722858L, false));
                        return;
                    case 1:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor3 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m43 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor3.setUseBackupRewriteRules(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor3.mMobileConfig)).AcE(C1DO.A07, 36314137466314872L, true));
                        return;
                    case 2:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor4 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m44 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor4.mUseBootstrapZeroNative = ((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor4.mMobileConfig)).AcE(C1DO.A07, 36314158941151358L, true);
                        zeroNativeRequestInterceptor4.updateDefaultBootstrapRequests();
                        return;
                    case 3:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m45 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 18299781906505858L;
                        break;
                    default:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m46 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 2324153867841001704L;
                        break;
                }
                zeroNativeRequestInterceptor.setUseSessionlessBackupRewriteRules(((MobileConfigUnsafeContext) interfaceC88924CqA0N).AcE(c1do, j, z));
            }
        });
        final int i3 = 2;
        ((InterfaceC88924Cq) this.mMobileConfig.get()).A5Y(new C4EA(this, i3) { // from class: X.2sF

            /* renamed from: $t */
            public final int f165$t;
            public final Object A00;

            {
                this.f165$t = i3;
                this.A00 = this;
            }

            @Override // p000X.C4EA
            public int Afn() {
                switch (this.f165$t) {
                    case 0:
                        return 86559;
                    case 1:
                        return 23594;
                    case 2:
                        return 23668;
                    case 3:
                        return 29532;
                    default:
                        return 83079;
                }
            }

            @Override // p000X.C4EA
            public void Bx0() {
                ZeroNativeRequestInterceptor zeroNativeRequestInterceptor;
                InterfaceC88924Cq interfaceC88924CqA0N;
                boolean z;
                C1DO c1do;
                long j;
                int i32 = this.f165$t;
                Object obj = this.A00;
                switch (i32) {
                    case 0:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor2 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m42 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor2.setZeroRatingEnabled(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor2.mMobileConfig)).AcE(C1DO.A07, 2342168734501722858L, false));
                        return;
                    case 1:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor3 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m43 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor3.setUseBackupRewriteRules(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor3.mMobileConfig)).AcE(C1DO.A07, 36314137466314872L, true));
                        return;
                    case 2:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor4 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m44 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor4.mUseBootstrapZeroNative = ((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor4.mMobileConfig)).AcE(C1DO.A07, 36314158941151358L, true);
                        zeroNativeRequestInterceptor4.updateDefaultBootstrapRequests();
                        return;
                    case 3:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m45 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 18299781906505858L;
                        break;
                    default:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m46 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 2324153867841001704L;
                        break;
                }
                zeroNativeRequestInterceptor.setUseSessionlessBackupRewriteRules(((MobileConfigUnsafeContext) interfaceC88924CqA0N).AcE(c1do, j, z));
            }
        });
        final int i4 = 3;
        ((InterfaceC88924Cq) this.sessionlessMC.get()).A5Y(new C4EA(this, i4) { // from class: X.2sF

            /* renamed from: $t */
            public final int f165$t;
            public final Object A00;

            {
                this.f165$t = i4;
                this.A00 = this;
            }

            @Override // p000X.C4EA
            public int Afn() {
                switch (this.f165$t) {
                    case 0:
                        return 86559;
                    case 1:
                        return 23594;
                    case 2:
                        return 23668;
                    case 3:
                        return 29532;
                    default:
                        return 83079;
                }
            }

            @Override // p000X.C4EA
            public void Bx0() {
                ZeroNativeRequestInterceptor zeroNativeRequestInterceptor;
                InterfaceC88924Cq interfaceC88924CqA0N;
                boolean z;
                C1DO c1do;
                long j;
                int i32 = this.f165$t;
                Object obj = this.A00;
                switch (i32) {
                    case 0:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor2 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m42 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor2.setZeroRatingEnabled(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor2.mMobileConfig)).AcE(C1DO.A07, 2342168734501722858L, false));
                        return;
                    case 1:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor3 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m43 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor3.setUseBackupRewriteRules(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor3.mMobileConfig)).AcE(C1DO.A07, 36314137466314872L, true));
                        return;
                    case 2:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor4 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m44 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor4.mUseBootstrapZeroNative = ((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor4.mMobileConfig)).AcE(C1DO.A07, 36314158941151358L, true);
                        zeroNativeRequestInterceptor4.updateDefaultBootstrapRequests();
                        return;
                    case 3:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m45 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 18299781906505858L;
                        break;
                    default:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m46 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 2324153867841001704L;
                        break;
                }
                zeroNativeRequestInterceptor.setUseSessionlessBackupRewriteRules(((MobileConfigUnsafeContext) interfaceC88924CqA0N).AcE(c1do, j, z));
            }
        });
        final int i5 = 4;
        ((InterfaceC88924Cq) this.sessionlessMC.get()).A5Y(new C4EA(this, i5) { // from class: X.2sF

            /* renamed from: $t */
            public final int f165$t;
            public final Object A00;

            {
                this.f165$t = i5;
                this.A00 = this;
            }

            @Override // p000X.C4EA
            public int Afn() {
                switch (this.f165$t) {
                    case 0:
                        return 86559;
                    case 1:
                        return 23594;
                    case 2:
                        return 23668;
                    case 3:
                        return 29532;
                    default:
                        return 83079;
                }
            }

            @Override // p000X.C4EA
            public void Bx0() {
                ZeroNativeRequestInterceptor zeroNativeRequestInterceptor;
                InterfaceC88924Cq interfaceC88924CqA0N;
                boolean z;
                C1DO c1do;
                long j;
                int i32 = this.f165$t;
                Object obj = this.A00;
                switch (i32) {
                    case 0:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor2 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m42 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor2.setZeroRatingEnabled(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor2.mMobileConfig)).AcE(C1DO.A07, 2342168734501722858L, false));
                        return;
                    case 1:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor3 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m43 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor3.setUseBackupRewriteRules(((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor3.mMobileConfig)).AcE(C1DO.A07, 36314137466314872L, true));
                        return;
                    case 2:
                        ZeroNativeRequestInterceptor zeroNativeRequestInterceptor4 = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m44 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        zeroNativeRequestInterceptor4.mUseBootstrapZeroNative = ((MobileConfigUnsafeContext) C18N.A0N(zeroNativeRequestInterceptor4.mMobileConfig)).AcE(C1DO.A07, 36314158941151358L, true);
                        zeroNativeRequestInterceptor4.updateDefaultBootstrapRequests();
                        return;
                    case 3:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m45 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 18299781906505858L;
                        break;
                    default:
                        zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) obj;
                        C0M4 c0m46 = ZeroNativeRequestInterceptor.bootstrapEnabledRequestsWithExtra;
                        interfaceC88924CqA0N = C18N.A0N(zeroNativeRequestInterceptor.sessionlessMC);
                        z = true;
                        c1do = C1DO.A07;
                        j = 2324153867841001704L;
                        break;
                }
                zeroNativeRequestInterceptor.setUseSessionlessBackupRewriteRules(((MobileConfigUnsafeContext) interfaceC88924CqA0N).AcE(c1do, j, z));
            }
        });
        ((C59322mE) this.gqlConfigObserver.get()).A00 = this;
        ((AbstractC90794Lp) this.dialtoneController.get()).A0K(this);
        ((C59282m8) this.mUnknownStateManager.get()).A03.add(this);
        ((C59282m8) this.mUnknownStateManager.get()).A04.add(this);
        ((C59342mG) this.mExperimentConfigObserver.get()).A00 = this;
        this.fbSharedPreferences.CmX(this, (C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0H.getValue());
        this.fbSharedPreferences.CmX(this, (C28051Cd) C28991He.A12.getValue());
        this.fbSharedPreferences.CmX(this, (C28051Cd) C28991He.A13.getValue());
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c27801Bb.get()));
        c1Dq.A05(new C63292tg(this, 6), "com.facebook.zero.ZERO_RATING_STATE_CHANGED");
        c1Dq.A02().Cm1();
        ((ZeroBalancePingController) c271818c3.get()).A06(this);
    }

    public static ZeroNativeDataBuilder generateBuilder(Set set, List list, String str) {
        ZeroNativeDataBuilder zeroNativeDataBuilder = new ZeroNativeDataBuilder();
        ArrayList arrayList = new ArrayList();
        arrayList.add("^(https?)://api\\.([0-9a-zA-Z\\.-]*)?facebook\\.com\\/method\\/mobile\\.zeroBalanceDetection");
        arrayList.add("^(https?)://([0-9a-zA-Z\\.-]*)?facebook\\.com\\/zero\\/balance\\/pixel/");
        int size = arrayList.size();
        int[] iArr = new int[size];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = zeroNativeDataBuilder.mFlatBufferBuilder.A04((String) it.next());
            i++;
        }
        C1EN c1en = zeroNativeDataBuilder.mFlatBufferBuilder;
        c1en.A0D(4, size, 4);
        for (int i2 = size - 1; i2 >= 0; i2--) {
            c1en.A06(iArr[i2]);
        }
        zeroNativeDataBuilder.mWhitelistVector = c1en.A03();
        if (list != null) {
            int size2 = list.size();
            int[] iArr2 = new int[size2];
            Iterator it2 = list.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) it2.next();
                C1EN c1en2 = zeroNativeDataBuilder.mFlatBufferBuilder;
                int iA04 = c1en2.A04(zeroUrlRewriteRule.A02);
                int iA042 = zeroNativeDataBuilder.mFlatBufferBuilder.A04(zeroUrlRewriteRule.A03);
                int iA043 = zeroNativeDataBuilder.mFlatBufferBuilder.A04(zeroUrlRewriteRule.A00);
                c1en2.A08(3);
                c1en2.A0A(2, iA043);
                c1en2.A0A(1, iA042);
                c1en2.A0A(0, iA04);
                iArr2[i3] = c1en2.A02();
                i3++;
            }
            C1EN c1en3 = zeroNativeDataBuilder.mFlatBufferBuilder;
            c1en3.A0D(4, size2, 4);
            for (int i4 = size2 - 1; i4 >= 0; i4--) {
                c1en3.A06(iArr2[i4]);
            }
            zeroNativeDataBuilder.mRuleVector = c1en3.A03();
        }
        if (set != null) {
            int size3 = set.size();
            int[] iArr3 = new int[size3];
            Iterator it3 = set.iterator();
            int i5 = 0;
            while (it3.hasNext()) {
                iArr3[i5] = zeroNativeDataBuilder.mFlatBufferBuilder.A04((String) it3.next());
                i5++;
            }
            C1EN c1en4 = zeroNativeDataBuilder.mFlatBufferBuilder;
            c1en4.A0D(4, size3, 4);
            for (int i6 = size3 - 1; i6 >= 0; i6--) {
                c1en4.A06(iArr3[i6]);
            }
            zeroNativeDataBuilder.mFeaturesVector = c1en4.A03();
        }
        zeroNativeDataBuilder.mFullEligibilityHash = str;
        zeroNativeDataBuilder.buildNative();
        return zeroNativeDataBuilder;
    }

    private native HybridData initHybrid(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, String str2, String str3, String str4, String str5, boolean z8, String str6, boolean z9, String str7, boolean z10, boolean z11);

    private ZeroNativeDataBuilder lazyLoadBuilder(boolean z) {
        if (z) {
            synchronized (this.mRulesChangedLock) {
                this.mRuleObserver.A00 = this;
                rulesChanged(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552)), this.mZeroTokenManager.A0E(C1BN.A08(AbstractC272018e.A05(65552))));
            }
            return null;
        }
        this.mExperimentProvider.get();
        this.mRuleObserver.A00 = this;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        ImmutableSet immutableSetA0F = this.mZeroTokenManager.A0F();
        ImmutableList immutableListA0E = this.mZeroTokenManager.A0E(fbUserSessionA06);
        String strA0G = this.mZeroTokenManager.A0G();
        if (strA0G == null) {
            strA0G = "";
        }
        return generateBuilder(immutableSetA0F, immutableListA0E, strA0G);
    }

    private String maybeGetOverridenCarrierIdForDogfooding(FbUserSession fbUserSession) {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac5(36324544172021415L, false) ? C36881iW.A04(this.mZeroValuesManager) : "";
    }

    public void updateDefaultBootstrapRequests() {
        setDefaultBootstrapRequests(!this.mUseBootstrapZeroNative ? null : this.mBootstrapOptinFixEnabled ? (ImmutableSet) bootstrapEnabledRequestsWithExtra.get() : BootstrapRequestName.A00);
    }

    public void nativeInterceptorExperimentConfigUpdated(C59352mH c59352mH) {
        this.mBootstrapOptinFixEnabled = c59352mH.A00;
        updateDefaultBootstrapRequests();
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        setDialtoneEnabled(z);
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        setZeroBalanceState(enumC57432hl.logEvent);
        setOverriddenCarrierIdForDogfooding(maybeGetOverridenCarrierIdForDogfooding(C1BN.A04(context)));
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        FbUserSession fbUserSessionA01 = C1BN.A01();
        setShouldSimulateZeroBalance(AbstractC59312mB.A04.A04(fbUserSessionA01));
        setOverriddenCarrierIdForDogfooding(maybeGetOverridenCarrierIdForDogfooding(fbUserSessionA01));
    }

    @Override // p000X.C48D
    public void onUpdateUnknownState(FbUserSession fbUserSession, boolean z, String str) {
        setIsAppInUnknownState(z);
        setOverriddenCarrierIdForDogfooding(maybeGetOverridenCarrierIdForDogfooding(fbUserSession));
    }

    public void onZeroRatingStateChanged(FbUserSession fbUserSession) {
        boolean zA0T = ((AbstractC90794Lp) this.dialtoneController.get()).A0T();
        String strA0G = this.mZeroTokenManager.A0G();
        if (strA0G == null) {
            strA0G = "";
        }
        String strA03 = AbstractC41861sQ.A03(strA0G);
        String strA0G2 = this.mZeroTokenManager.A0G();
        if (strA0G2 == null) {
            strA0G2 = "";
        }
        setZeroRatingStateMetadata(zA0T, strA03, strA0G2);
        setOverriddenCarrierIdForDogfooding(maybeGetOverridenCarrierIdForDogfooding(fbUserSession));
    }

    public void rulesChanged(FbUserSession fbUserSession, ImmutableList immutableList) {
        ImmutableSet immutableSetA0F = this.mZeroTokenManager.A0F();
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(36324557056923324L)) {
            synchronized (this.mRulesChangedLock) {
                if (AbstractC57752iI.A00(this.mLastFeatures, immutableSetA0F) && AbstractC57752iI.A00(this.mLastRewriteRules, immutableList)) {
                    return;
                }
                this.mLastFeatures = immutableSetA0F;
                this.mLastRewriteRules = immutableList;
                String strA0G = this.mZeroTokenManager.A0G();
                if (strA0G == null) {
                    strA0G = "";
                }
                setData(generateBuilder(immutableSetA0F, immutableList, strA0G));
            }
        } else {
            String strA0G2 = this.mZeroTokenManager.A0G();
            if (strA0G2 == null) {
                strA0G2 = "";
            }
            setData(generateBuilder(immutableSetA0F, immutableList, strA0G2));
        }
        onZeroRatingStateChanged(fbUserSession);
    }

    public native void setData(ZeroNativeDataBuilder zeroNativeDataBuilder);

    public native void setDefaultBootstrapRequests(Set set);

    public native void setDialtoneEnabled(boolean z);

    public native void setIsAppInUnknownState(boolean z);

    public native void setOverriddenCarrierIdForDogfooding(String str);

    public native void setShouldSendUnknownStateHeader(boolean z);

    public native void setShouldSimulateZeroBalance(boolean z);

    public native void setUseBackupRewriteRules(boolean z);

    public native void setUseSessionlessBackupRewriteRules(boolean z);

    public native void setZeroBalanceState(String str);

    public native void setZeroRatingEnabled(boolean z);

    public native void setZeroRatingStateMetadata(boolean z, String str, String str2);

    public native void updateConfig(boolean z, String str, String str2, String str3, String str4);

    public native void updateExperimentConfig();
}
