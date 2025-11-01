package com.facebook.mobileconfig.init;

import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.Executor;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0w1;
import p000X.C18N;
import p000X.C19U;
import p000X.C1AI;
import p000X.C1Ao;
import p000X.C1B0;
import p000X.C1Cx;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273518x;
import p000X.C45U;
import p000X.C98834jc;
import p000X.InterfaceC90144Im;

/* loaded from: classes2.dex */
public class MobileConfigSessionlessInit {
    public static final int SYNC_UPDATE_WAIT_TIME_MS = 3000;
    public static final Class TAG = MobileConfigSessionlessInit.class;
    public final C0M4 mSessionlessMobileConfig = C273518x.A00(131090);
    public final C0M4 mIdleExecutorProvider = new C271818c(65728);
    public final C0M4 mScheduleFirstSessionlessFetchInIdleThread = new C271918d(131591);
    public final C0M4 mMobileConfigQpl = new C271818c(131128);

    /* renamed from: _UL__ULSEP_com_facebook_mobileconfig_init_MobileConfigSessionlessInit_ULSEP_FACTORY_METHOD */
    public static final MobileConfigSessionlessInit m280x63482533(int i, C45U c45u, Object obj) {
        return new MobileConfigSessionlessInit();
    }

    private void logTestExposures() {
        ((MobileConfigUnsafeContext) C18N.A0N(this.mSessionlessMobileConfig)).Ac4(2324146394597700492L);
        ((MobileConfigUnsafeContext) C18N.A0N(this.mSessionlessMobileConfig)).BGD(18867147086234762L);
    }

    private boolean runPostInit(C1B0 c1b0, boolean z) {
        InterfaceC90144Im interfaceC90144ImAxm = c1b0.Axm();
        boolean zIsValid = interfaceC90144ImAxm.isValid();
        scheduleFirstUpdate(interfaceC90144ImAxm);
        if (z) {
            C1Cx.A00(c1b0, null, "Sessionless");
        }
        if (zIsValid) {
            logTestExposures();
        }
        return zIsValid;
    }

    private void scheduleFirstUpdate(InterfaceC90144Im interfaceC90144Im) {
        Executor executorA14;
        final MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(interfaceC90144Im);
        if (mobileConfigManagerHolderImplA00 == null || !mobileConfigManagerHolderImplA00.isFetchNeeded() || !mobileConfigManagerHolderImplA00.syncFetchReason().equals("FreshInstall")) {
            C98834jc.A00().A00.countDown();
            return;
        }
        Runnable runnableA01 = C0w1.A01(new Runnable() { // from class: X.3YJ
            public static final String __redex_internal_original_name = "MobileConfigSessionlessInit$1";

            @Override // java.lang.Runnable
            public void run() {
                mobileConfigManagerHolderImplA00.tryUpdateConfigsSynchronously(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS);
                C98834jc.A00().A00.countDown();
            }
        }, "MobileConfigSessionlessInit", 0);
        if (AnonymousClass001.A1U(this.mScheduleFirstSessionlessFetchInIdleThread.get())) {
            executorA14 = C18N.A14(this.mIdleExecutorProvider);
        } else {
            AbstractC272018e.A05(68925);
            executorA14 = (Executor) C272118f.A01(16414);
        }
        executorA14.execute(runnableA01);
    }

    public void init() {
        onSessionlessMobileConfigInit();
        onE2ESessionlessMobileConfigForcedFetch();
        onSessionlessMobileConfigLaterInit();
    }

    /* renamed from: lambda$onSessionlessMobileConfigLaterInit$0$com-facebook-mobileconfig-init-MobileConfigSessionlessInit */
    public /* synthetic */ void m281x54030d3f() {
        C1B0 c1b0 = (C1B0) C1AI.A01.A01();
        c1b0.A0L();
        runPostInit(c1b0, false);
    }

    public void onE2ESessionlessMobileConfigForcedFetch() {
        C1Cx.A00((C1B0) C1AI.A01.A01(), null, "Sessionless");
    }

    public void onSessionlessMobileConfigInit() {
        try {
            ((LightweightQuickPerformanceLogger) this.mMobileConfigQpl.get()).markerStart(13631492);
            C19U.A01((MobileConfigContextTracker) C272118f.A01(65801)).A03("", 1);
            C1B0 c1b0 = (C1B0) C1AI.A01.A00();
            c1b0.A0O(true);
            ((LightweightQuickPerformanceLogger) this.mMobileConfigQpl.get()).markerEnd(13631492, c1b0.Axm().isValid() ? (short) 2 : (short) 3);
        } catch (Throwable th) {
            C18N.A0U(this.mMobileConfigQpl).markerEnd(13631492, (short) 3);
            throw th;
        }
    }

    public void onSessionlessMobileConfigLaterInit() {
        ((Executor) this.mIdleExecutorProvider.get()).execute(new Runnable() { // from class: X.1E0
            public static final String __redex_internal_original_name = "MobileConfigSessionlessInit$$ExternalSyntheticLambda0";

            public /* synthetic */ C1E0() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.m281x54030d3f();
            }
        });
    }
}
