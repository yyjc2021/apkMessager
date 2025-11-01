package p000X;

import android.content.Context;
import com.facebook.advancedcryptotransport.AppInstallContext;
import com.facebook.advancedcryptotransport.PlatformStorageProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableSet;
import com.meta.common.appcontext.AppContext;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* renamed from: X.1X1 */
/* loaded from: classes2.dex */
public final class C1X1 {
    public static final Set A0B;
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C4GU A09;
    public volatile boolean A0A;

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03(C1X2.A01, C1X2.A00);
        if (immutableSetA03 == null) {
            C24750yX.A0K(immutableSetA03, "null cannot be cast to non-null type kotlin.collections.Set<com.facebook.prefs.shared.PrefKey>");
            throw C0RU.createAndThrow();
        }
        A0B = immutableSetA03;
    }

    public C1X1(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A06 = C273318u.A00(67523);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 65548);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 67506);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 67505);
        this.A01 = C273518x.A00(65725);
        this.A02 = C273518x.A00(65663);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A04 = C273318u.A01(contextA00, 67057);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 16585);
        C1X3 c1x3 = new C4GU() { // from class: X.1X3
            @Override // p000X.C4GU
            public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
                C24750yX.A0G(fbSharedPreferences, 0);
                AppInstallContext.mShouldSimulateFutureVersion = fbSharedPreferences.Ac7(C1X2.A01, false);
                AppInstallContext.mShouldForceReverbDatabaseNotifications = fbSharedPreferences.Ac7(C1X2.A00, false);
            }
        };
        this.A09 = c1x3;
        ((FbSharedPreferences) this.A02.A00.get()).CmY(c1x3, A0B);
    }

    public synchronized void A00() {
        int i;
        C02M.A05("TincanWaMsysInitializerImpl.ensureInitialized", -709248154);
        try {
            if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                i = 470970435;
            } else {
                this.A06.A00.get();
                if (C30341Nf.A04()) {
                    if (((AnonymousClass255) C273418w.A0D(this.A04)).A01(this.A00, C0RG.A0C)) {
                        C18960nH.A0F("TincanWaMsysInitializerImpl", "PeriodicDeprecation: Skipping init because client is deprecated.");
                        i = -1779399133;
                    }
                }
                if (this.A0A) {
                    i = -1484304954;
                } else {
                    this.A01.A00.get();
                    AppInstallContext.mIsApplicationFirstRunOnUpgrade = C1GO.A05();
                    C0M4 c0m4 = this.A02.A00;
                    AppInstallContext.mShouldSimulateFutureVersion = ((FbSharedPreferences) c0m4.get()).Ac7(C1X2.A01, false);
                    AppInstallContext.mShouldForceReverbDatabaseNotifications = ((FbSharedPreferences) c0m4.get()).Ac7(C1X2.A00, false);
                    hashCode();
                    PlatformStorageProvider.initialize(AppContext.A01());
                    try {
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325587850779276L)) {
                            ((C4GJ) C273418w.A0D(this.A03)).A09(new C62232rt(this, 13));
                        } else {
                            ((C1XT) this.A05.A00.get()).A07();
                        }
                        ((C2R1) this.A07.A00.get()).A02 = true;
                        C2R4 c2r4 = (C2R4) this.A08.A00.get();
                        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c2r4.A00.A00.get()));
                        c1Dq.A05(new C62222rs(c2r4, 14), "com.facebook.orca.SKEW_CHANGED");
                        c2r4.A03 = c1Dq.A02();
                        C4EB c4eb = c2r4.A03;
                        if (c4eb != null) {
                            c4eb.Cm1();
                        }
                        this.A0A = true;
                        i = -1625706078;
                    } catch (CancellationException unused) {
                        C18960nH.A0G("TincanWaMsysInitializerImpl", "A cancellation happened on login.");
                        i = -1419161206;
                    }
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1885638839);
            throw th;
        }
    }
}
