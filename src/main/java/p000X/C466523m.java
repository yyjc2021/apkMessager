package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.23m */
/* loaded from: classes2.dex */
public final class C466523m {
    public C0X0 A00;
    public C24B A01;
    public WeakReference A02;
    public WeakReference A03;
    public boolean A04;
    public final C0M4 A0E;
    public volatile InterfaceC50586Ob2 A0H;
    public final C0M4 A0C = new C271918d(16396);
    public final C0M4 A06 = new C271818c(131190);
    public final C0M4 A0A = new C271818c(65663);
    public final C0M4 A09 = new C271818c(131160);
    public final C0M4 A05 = new C271818c(16424);
    public final C0M4 A08 = new C271818c(132456);
    public final C0M4 A0D = new C271818c(16494);
    public final C0M4 A07 = new C271818c(100716);
    public final C0M4 A0F = new C271918d(16419);
    public final C0M4 A0B = new C271818c(66011);
    public final C0M4 A0G = new C271918d(16925);

    public C466523m() {
        this.A0E = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49494);
    }

    public static C24B A00(FbUserSession fbUserSession, C466523m c466523m) {
        C24B c24b = c466523m.A01;
        if (c24b == null) {
            C4MP c4mp = (C4MP) c466523m.A0G.get();
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24A c24a = new C24A(fbUserSession, c466523m);
            AbstractC272018e.A0F(c4mp);
            try {
                c24b = new C24B(contextA00, c24a);
                AbstractC272018e.A0D();
                c466523m.A01 = c24b;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return c24b;
    }

    public static void A01(FbUserSession fbUserSession, C466523m c466523m) {
        C18960nH.A0F("RageShakeDetector", "maybeEnableDetector");
        ((C1CI) c466523m.A05.get()).A01();
        if (c466523m.A04) {
            C18960nH.A0F("RageShakeDetector", "maybeEnableDetector: already enabled");
        } else {
            ((Executor) c466523m.A0F.get()).execute(new Runnable() { // from class: X.23o
                public static final String __redex_internal_original_name = "RageShakeDetector$$ExternalSyntheticLambda3";
                public final /* synthetic */ FbUserSession A00;
                public final /* synthetic */ C466523m A01;

                public /* synthetic */ RunnableC466723o(FbUserSession fbUserSession2, C466523m c466523m2) {
                    c466523m = c466523m2;
                    fbUserSession = fbUserSession2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    String str2;
                    C466523m c466523m2 = c466523m;
                    FbUserSession fbUserSession2 = fbUserSession;
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378184333086300939L) || C18P.A1Q(100717)) {
                        str = "RageShakeDetector";
                        if (c466523m2.A04) {
                            str2 = "setupOnRageShakeEnabled: already enabled";
                        } else if (c466523m2.A03 == null && c466523m2.A02 == null) {
                            str2 = "setupOnRageShakeEnabled: no context";
                        } else {
                            c466523m2.A04 = true;
                            C24B c24bA00 = C466523m.A00(fbUserSession2, c466523m2);
                            if (c24bA00.A01) {
                                throw AnonymousClass001.A0P("Already enabled");
                            }
                            c24bA00.A01 = true;
                            C18960nH.A0F("RageShakeAsyncSensorRegistration", "startReceiving");
                            Future future = c24bA00.A00;
                            if (future != null) {
                                future.cancel(false);
                            }
                            c24bA00.A00 = ((ExecutorService) c24bA00.A04.get()).submit(c24bA00.A05);
                            str2 = "Enabled";
                        }
                    } else {
                        str = "RageShakeDetector";
                        str2 = "maybeEnableDetector: RageShake not available (async path)";
                    }
                    C18960nH.A0F(str, str2);
                }
            });
        }
    }

    public static void A02(final C466523m c466523m) {
        C18960nH.A0F("RageShakeDetector", "maybeDisableDetector");
        ((C1CI) c466523m.A05.get()).A01();
        if (c466523m.A03 != null || c466523m.A02 != null) {
            C18960nH.A0F("RageShakeDetector", "maybeDisableDetector: context present");
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        ((Executor) c466523m.A0F.get()).execute(new Runnable() { // from class: X.3vF
            public static final String __redex_internal_original_name = "RageShakeDetector$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                C466523m c466523m2 = c466523m;
                FbUserSession fbUserSession2 = fbUserSessionA06;
                C18960nH.A0F("RageShakeDetector", "disableDetector");
                if (c466523m2.A04) {
                    c466523m2.A04 = false;
                    C24B c24bA00 = C466523m.A00(fbUserSession2, c466523m2);
                    if (!c24bA00.A01) {
                        throw AnonymousClass001.A0P("Already disabled");
                    }
                    c24bA00.A01 = false;
                    C18960nH.A0F("RageShakeAsyncSensorRegistration", "stopReceiving");
                    Future future = c24bA00.A00;
                    if (future != null) {
                        future.cancel(false);
                    }
                    c24bA00.A00 = ((ScheduledExecutorService) c24bA00.A04.get()).schedule(c24bA00.A05, 2L, TimeUnit.SECONDS);
                    str = "Disabled";
                } else {
                    str = "disableDetector: already disabled";
                }
                C18960nH.A0F("RageShakeDetector", str);
            }
        });
    }
}
