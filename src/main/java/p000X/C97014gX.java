package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4gX */
/* loaded from: classes4.dex */
public final class C97014gX implements C45X {
    public Context A00;
    public ScheduledFuture A01;
    public Integer A02;
    public Integer A03;
    public ScheduledFuture A04;
    public ScheduledFuture A05;
    public boolean A06;
    public boolean A07;
    public final Handler A08;
    public final C0M4 A0C;
    public final Runnable A0D;
    public final C49Y A0F;
    public final Runnable A0G;
    public final Runnable A0H;
    public final ScheduledExecutorService A0E = (ScheduledExecutorService) AbstractC272018e.A05(66250);
    public final Set A0I = C272118f.A02(314);
    public final C0M4 A0B = AbstractC93744aC.A0H();
    public final C1GO A09 = (C1GO) C272118f.A01(65725);
    public final C97064gc A0A = (C97064gc) C272118f.A01(49579);

    public C97014gX() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A0F = (C49Y) AbstractC93734aB.A12(contextA00);
        this.A08 = (Handler) C272118f.A01(32856);
        this.A0C = C271818c.A00(49159);
        Integer num = C0RG.A0C;
        this.A02 = num;
        this.A03 = num;
        this.A07 = false;
        this.A0G = new L7C() { // from class: X.4gi
            public static final String __redex_internal_original_name = "MqttClientStateManager$1";

            {
                super("MqttClientStateManager", "appStopped");
            }

            @Override // java.lang.Runnable
            public void run() {
                C1BN.A0B();
                C97014gX.A01(this.A00, getRunnableName());
            }
        };
        this.A0H = new L7C() { // from class: X.4gj
            public static final String __redex_internal_original_name = "MqttClientStateManager$2";

            {
                super("MqttClientStateManager", "deviceStopped");
            }

            @Override // java.lang.Runnable
            public void run() {
                C1BN.A0B();
                C97014gX.A01(this.A00, getRunnableName());
            }
        };
        this.A0D = new L7C() { // from class: X.4gk
            public static final String __redex_internal_original_name = "MqttClientStateManager$3";

            {
                super("MqttClientStateManager", "appStateCheck");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                int i;
                int i2;
                int i3;
                int i4;
                C1BN.A0B();
                C97014gX c97014gX = this.A00;
                C1GO c1go = c97014gX.A09;
                if (c1go.A0L() && !((C97074gd) c97014gX.A0C.get()).A00.isScreenOn()) {
                    synchronized (c1go) {
                        i = c1go.A0V;
                    }
                    if (i <= 0) {
                        synchronized (c1go) {
                            i4 = c1go.A00;
                        }
                        if (i4 > 0) {
                            synchronized (c1go) {
                                i2 = c1go.A00;
                            }
                            Integer numValueOf = Integer.valueOf(i2);
                            synchronized (c1go) {
                                i3 = c1go.A0V;
                            }
                            C18960nH.A0O("MqttClientStateManager", "reportWrongAppState: Screen is off, but there are still active windows  Active floating windows= %d, active activities= %d, Is AppBackgrounded: %s, Time since backgrounded: %d, Time since foreground: %d, Time since applaunch: %d", numValueOf, Integer.valueOf(i3), Boolean.valueOf(c1go.A0I()), Long.valueOf(c1go.A0A()), Long.valueOf(Math.min(C1GO.A00(c1go).now() - c1go.A0b, C1GO.A00(c1go).now() - c1go.A0j)), Long.valueOf(c1go.A09()));
                        }
                    }
                }
                c97014gX.A01 = null;
            }
        };
    }

    private HashSet A00() {
        HashSet hashSet = new HashSet(this.A0I);
        hashSet.addAll(C1C7.A07(((C19p) C272118f.A01(66011)).A02(), 229));
        return hashSet;
    }

    public static void A01(C97014gX c97014gX, String str) {
        Integer num = c97014gX.A02;
        Integer num2 = c97014gX.A03;
        C1GO c1go = c97014gX.A09;
        c97014gX.A02 = c1go.A0L() ? C0RG.A00 : c1go.A0A() < 120000 ? C0RG.A01 : C0RG.A0C;
        long jNow = ((InterfaceC17960lN) c97014gX.A0B.get()).now();
        C97064gc c97064gc = c97014gX.A0A;
        Integer num3 = c97064gc.A02.A03() ? C0RG.A00 : jNow - c97064gc.A05 < 120000 ? C0RG.A01 : C0RG.A0C;
        c97014gX.A03 = num3;
        if ("com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP".equals(str)) {
            Integer num4 = c97014gX.A02;
            Integer num5 = C0RG.A00;
            if (num4 != num5) {
                c97014gX.A02 = num5;
            }
        }
        Integer num6 = c97014gX.A02;
        Integer num7 = C0RG.A00;
        if (num6 == num7) {
            c97014gX.A03 = num7;
            num3 = num7;
        }
        Integer num8 = C0RG.A0C;
        if (num3 == num8) {
            c97014gX.A02 = num8;
            num6 = num8;
        }
        boolean z = num6 != num;
        boolean z2 = num3 != num2;
        if (!z && !z2) {
            if (c97014gX.A07) {
                return;
            } else {
                z2 = true;
            }
        }
        c97014gX.A07 = true;
        if (num3 == num7 && z2) {
            ScheduledFuture scheduledFuture = c97014gX.A05;
            if (scheduledFuture != null) {
                try {
                    scheduledFuture.cancel(false);
                } catch (NullPointerException unused) {
                } catch (Throwable th) {
                    c97014gX.A05 = null;
                    throw th;
                }
                c97014gX.A05 = null;
            }
            Iterator it = c97014gX.A00().iterator();
            while (it.hasNext()) {
                ((InterfaceC90414Jv) it.next()).onDeviceActive();
            }
        }
        if (c97014gX.A02 == num7 && z) {
            ScheduledFuture scheduledFuture2 = c97014gX.A04;
            if (scheduledFuture2 != null) {
                try {
                    scheduledFuture2.cancel(false);
                } catch (NullPointerException unused2) {
                } catch (Throwable th2) {
                    c97014gX.A04 = null;
                    throw th2;
                }
                c97014gX.A04 = null;
            }
            Iterator it2 = c97014gX.A00().iterator();
            while (it2.hasNext()) {
                ((InterfaceC90414Jv) it2.next()).onAppActive();
            }
        }
        Integer num9 = c97014gX.A02;
        Integer num10 = C0RG.A01;
        if (num9 == num10 && z) {
            if (c97014gX.A04 == null) {
                try {
                    c97014gX.A04 = c97014gX.A0E.schedule(c97014gX.A0G, 120000L, TimeUnit.MILLISECONDS);
                } catch (NullPointerException unused3) {
                }
            }
            Iterator it3 = c97014gX.A00().iterator();
            while (it3.hasNext()) {
                ((InterfaceC90414Jv) it3.next()).onAppPaused();
            }
        }
        if (c97014gX.A03 == num10 && z2 && c97014gX.A05 == null) {
            try {
                c97014gX.A05 = c97014gX.A0E.schedule(c97014gX.A0H, 120000L, TimeUnit.MILLISECONDS);
            } catch (NullPointerException unused4) {
            }
        }
        if (c97014gX.A02 == num8 && z) {
            c97014gX.A04 = null;
            Iterator it4 = c97014gX.A00().iterator();
            while (it4.hasNext()) {
                ((InterfaceC90414Jv) it4.next()).onAppStopped();
            }
        }
        if (c97014gX.A03 == num8 && z2) {
            c97014gX.A05 = null;
            Iterator it5 = c97014gX.A00().iterator();
            while (it5.hasNext()) {
                ((InterfaceC90414Jv) it5.next()).onDeviceStopped();
            }
        }
    }

    @Override // p000X.C45X
    public String BEC() {
        return "MqttClientStateManager";
    }

    @Override // p000X.C45X
    public synchronized void init() {
        int i;
        int iA03 = C0DX.A03(-2067109336);
        if (this.A06) {
            i = 546601552;
        } else {
            this.A06 = true;
            C1Dq c1Dq = new C1Dq((C4DX) this.A0F);
            ImmutableSet immutableSetA03 = ImmutableSet.A03(C97064gc.A06, C97064gc.A07);
            ImmutableSet immutableSetA032 = ImmutableSet.A03("com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP", "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
            final FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
            C30203ECw c30203ECw = new C30203ECw(this, fbUserSessionA06, 10);
            C4GG it = immutableSetA03.iterator();
            while (it.hasNext()) {
                c1Dq.A05(c30203ECw, AnonymousClass001.A0h(it));
            }
            C4GG it2 = immutableSetA032.iterator();
            while (it2.hasNext()) {
                c1Dq.A05(c30203ECw, AnonymousClass001.A0h(it2));
            }
            Handler handler = this.A08;
            c1Dq.A04(handler);
            c1Dq.A02().Cm1();
            handler.post(new Runnable() { // from class: X.4gl
                public static final String __redex_internal_original_name = "MqttClientStateManager$6";

                @Override // java.lang.Runnable
                public void run() {
                    C97014gX.A01(this, "init");
                }
            });
            if (C18N.A1X(C1CO.A08(), 36314463883764183L)) {
                ((C97074gd) this.A0C.get()).A00(handler, new C34689Gdh(this, 2));
            }
            i = 444762810;
        }
        C0DX.A09(i, iA03);
    }
}
