package p000X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.MessageQueue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;

/* renamed from: X.1GO */
/* loaded from: classes2.dex */
public final class C1GO {
    public static final C28051Cd A0p;
    public static final C28051Cd A0q;
    public int A00;
    public String A01;
    public ScheduledFuture A02;
    public final MessageQueue.IdleHandler A03;
    public final C1II A04;
    public final C273418w A05;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final Object A0K;
    public final Runnable A0L;
    public final Runnable A0M;
    public final Runnable A0N;
    public final LinkedList A0O;
    public final C0K4 A0P;
    public final Context A0Q;
    public final Context A0R;
    public final C273418w A0S;
    public final Object A0T;
    public final Runnable A0U;
    public volatile int A0V;
    public volatile long A0W;
    public volatile long A0X;
    public volatile long A0Y;
    public volatile long A0Z;
    public volatile long A0a;
    public volatile long A0b;
    public volatile long A0c;
    public volatile long A0d;
    public volatile long A0e;
    public volatile long A0f;
    public volatile long A0g;
    public volatile long A0h;
    public volatile long A0i;
    public volatile long A0j;
    public volatile String A0k;
    public volatile boolean A0l;
    public volatile boolean A0m;
    public volatile boolean A0n;
    public volatile WeakReference A0o;
    public final C273418w A06 = C273518x.A00(67309);
    public final C273418w A0D = C273518x.A00(65663);

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A05.A06("app_state/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A0q = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("last_first_run_time");
        C24750yX.A0C(c4jcA062);
        A0p = (C28051Cd) c4jcA062;
    }

    public C1GO() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0Q = contextA00;
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0F = C273318u.A01(contextA002, 32979);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0R = contextA003;
        this.A0C = C27791Ba.A00(contextA003, 65619);
        this.A05 = C273518x.A00(16424);
        this.A0J = C273518x.A00(16426);
        this.A0H = C27791Ba.A00(contextA003, 131201);
        this.A0S = C273518x.A00(65750);
        this.A09 = C273518x.A00(131160);
        this.A0I = C273518x.A00(131194);
        this.A0A = C273518x.A00(16414);
        this.A0E = C273518x.A00(16833);
        this.A0B = C273518x.A00(65727);
        this.A07 = C273518x.A00(65782);
        this.A08 = C273518x.A00(16567);
        this.A0P = AnonymousClass016.A00(C0RG.A0C, C1GY.A00);
        this.A0G = C273518x.A00(67678);
        this.A0T = new Object();
        this.A0L = new Runnable() { // from class: X.1IG
            public static final String __redex_internal_original_name = "AppStateManager$clearAppBackgroundReasonRunnable$1";

            public C1IG() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C28051Cd c28051Cd = C1GO.A0q;
            }
        };
        this.A04 = new C1II(this);
        this.A0M = new Runnable() { // from class: X.1IJ
            public static final String __redex_internal_original_name = "AppStateManager$idleTimer$1";

            public C1IJ() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C1GO c1go = this.A00;
                C28051Cd c28051Cd = C1GO.A0q;
                c1go.A02 = null;
                if (c1go.A0n) {
                    return;
                }
                c1go.A0h = C273418w.A00(c1go.A09) - LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                c1go.A0g = C1GO.A00(c1go).now() - LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                C1BN.A09();
                C273418w.A0G(c1go.A0G);
                ((C467123s) C273418w.A0D(c1go.A07)).A00("app_backgrounded");
                ((C49Y) C273418w.A0D(c1go.A0C)).Cus("com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
            }
        };
        this.A03 = new C4CV() { // from class: X.1IO
            public C1IO() {
                super("AppStateManager-EnteredAppDelayed");
            }

            @Override // p000X.C4CV
            public boolean A00() {
                C1GO c1go = this.A00;
                C28051Cd c28051Cd = C1GO.A0q;
                if (((Boolean) c1go.A0P.getValue()).booleanValue()) {
                    if (((C30041Ly) C273418w.A0D(c1go.A08)).A04() || !C1GO.A07(c1go)) {
                        return true;
                    }
                } else if (!C1GO.A07(c1go) || ((C30041Ly) c1go.A08.A00.get()).A04()) {
                    return true;
                }
                C1BN.A09();
                C02M.A05("AppStateManager.announceAppEntry", -1908026792);
                try {
                    if (c1go.A0k == null) {
                        synchronized (c1go.A0K) {
                            if (c1go.A0k == null) {
                                c1go.A0k = C18O.A0e();
                            }
                        }
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c1go.A0k);
                    sbA0k.append('.');
                    sbA0k.append(c1go.A09());
                    c1go.A01 = sbA0k.toString();
                    c1go.A0c = C273418w.A00(c1go.A09);
                    ((C467123s) C273418w.A0D(c1go.A07)).A00("app_foregrounded_immediate");
                    ((C49Y) C273418w.A0D(c1go.A0C)).Cus("com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
                    C02M.A00(523681219);
                    return false;
                } catch (Throwable th) {
                    C02M.A00(-1086640941);
                    throw th;
                }
            }
        };
        this.A0U = new Runnable() { // from class: X.1IS
            public static final String __redex_internal_original_name = "AppStateManager$handleUserEnteredAppOnUIThread$1";

            public C1IS() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MessageQueue messageQueueMyQueue = Looper.myQueue();
                C1GO c1go = this.A00;
                C28051Cd c28051Cd = C1GO.A0q;
                messageQueueMyQueue.addIdleHandler(c1go.A03);
            }
        };
        this.A0N = new Runnable() { // from class: X.1IU
            public static final String __redex_internal_original_name = "AppStateManager$nextUpgradeInitRunnable$1";

            public C1IU() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C1GO c1go = this.A00;
                C28051Cd c28051Cd = C1GO.A0q;
                InterfaceC163497kY interfaceC163497kY = (InterfaceC163497kY) c1go.A0F.A00.get();
                if (interfaceC163497kY == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C45X c45xBlS = interfaceC163497kY.BlS();
                if (c45xBlS != null) {
                    c45xBlS.init();
                }
            }
        };
        this.A0W = Long.MIN_VALUE;
        this.A0O = new LinkedList();
        this.A0K = new Object();
    }

    public static final C0Js A00(C1GO c1go) {
        return (C0Js) c1go.A0S.A00.get();
    }

    public static final void A01(C1GO c1go) {
        c1go.A0G.A00.get();
        ((C467123s) c1go.A07.A00.get()).A00("app_foregrounded");
        ((C1CI) c1go.A05.A00.get()).A06(c1go.A0U);
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c5, code lost:
    
        p000X.C24750yX.A08();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00cc, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C1GO c1go) {
        InterfaceC163497kY interfaceC163497kY;
        if (c1go.A0W == Long.MIN_VALUE) {
            synchronized (c1go.A0T) {
                if (c1go.A0W == Long.MIN_VALUE) {
                    C0M4 c0m4 = c1go.A0D.A00;
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                    C28051Cd c28051Cd = A0p;
                    long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
                    String packageName = c1go.A0Q.getPackageName();
                    try {
                        try {
                            PackageInfo packageInfo = ((PackageManager) c1go.A0I.A00.get()).getPackageInfo(packageName, 0);
                            long jMax = Math.max(packageInfo.firstInstallTime, packageInfo.lastUpdateTime);
                            c1go.A0W = Math.max(jMax, jAxM);
                            if (jMax > jAxM) {
                                C36872Heh c36872Heh = new C36872Heh(new C1J5(jMax == packageInfo.firstInstallTime, jMax == packageInfo.lastUpdateTime), 34);
                                while (true) {
                                    AtomicReference atomicReference = C1J1.A01;
                                    Object obj = atomicReference.get();
                                    if (obj == null) {
                                        break;
                                    }
                                    if (C1GT.A00(atomicReference, obj, c36872Heh.invoke(obj))) {
                                        C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
                                        c48cEdit.CkB(c28051Cd, jMax);
                                        c48cEdit.commit();
                                        if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                            C0M4 c0m42 = c1go.A0F.A00;
                                            if (((InterfaceC163497kY) c0m42.get()) != null) {
                                                if (((InterfaceC163497kY) c0m42.get()) != null && (interfaceC163497kY = (InterfaceC163497kY) c0m42.get()) != null) {
                                                    int iBj3 = interfaceC163497kY.Bj3();
                                                    for (int i = 0; i < iBj3; i++) {
                                                        ((ExecutorService) c1go.A0A.A00.get()).execute(c1go.A0N);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e) {
                            C18960nH.A0L("AppStateManager", "Can't find our own package name : %s", e, packageName);
                        }
                        if (BreakpadManager.isActive()) {
                            BreakpadManager.setCustomData("is_first_run_after_upgrade", String.valueOf(A05()), new Object[0]);
                        }
                    } catch (RuntimeException e2) {
                        if (!(e2.getCause() instanceof DeadObjectException)) {
                            throw e2;
                        }
                        C18960nH.A0R("AppStateManager", e2, "PackageManager connection lost");
                    }
                }
            }
        }
    }

    public static final void A03(C1GO c1go) {
        boolean zA0L;
        synchronized (c1go) {
            zA0L = c1go.A0L();
            c1go.A0V++;
        }
        ScheduledFuture scheduledFuture = c1go.A02;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c1go.A02 = null;
        } else if (!zA0L) {
            A01(c1go);
            c1go.A0d = A00(c1go).now();
            c1go.A0e = ((InterfaceC17960lN) c1go.A09.A00.get()).now();
        }
        if (c1go.A0V > 1) {
            C273418w.A06(c1go.A0B).DBI("AppStateManager_activity_increase", AbstractC10760Rg.A0V("Count: ", c1go.A0V));
        }
        c1go.A0l = true;
        long jNow = A00(c1go).now();
        c1go.A0b = jNow;
        AbstractC32191Yk.A02 = jNow;
    }

    public static final boolean A04() {
        Object obj = C1J1.A01.get();
        C24750yX.A0C(obj);
        C24750yX.A0G(C0RG.A0C, 0);
        C1J5 c1j5 = ((C1J1) obj).A00;
        if (c1j5 == null) {
            C1J2 c1j2 = C1J2.A00;
            C18960nH.A0E("AppState", AbstractC10760Rg.A0Z("Returning default for ", "firstRunInfo"));
            c1j5 = (C1J5) c1j2.invoke();
        }
        return c1j5.A00;
    }

    public static final boolean A05() {
        Object obj = C1J1.A01.get();
        C24750yX.A0C(obj);
        C24750yX.A0G(C0RG.A0C, 0);
        C1J5 c1j5 = ((C1J1) obj).A00;
        if (c1j5 == null) {
            C1J2 c1j2 = C1J2.A00;
            C18960nH.A0E("AppState", AbstractC10760Rg.A0Z("Returning default for ", "firstRunInfo"));
            c1j5 = (C1J5) c1j2.invoke();
        }
        return c1j5.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A06(Activity activity) {
        if (!(activity instanceof InterfaceC466923q)) {
            return true;
        }
        C0M4 c0m4 = ((InCallActivity) ((InterfaceC466923q) activity)).A04;
        if (c0m4 != null) {
            return ((C8JL) c0m4.get()).A01;
        }
        throw AnonymousClass001.A0O();
    }

    public static final boolean A07(C1GO c1go) {
        int i;
        C02M.A05("AppStateManager.hasLoaded", -1395460167);
        try {
            if ((((C57832iR) c1go.A0E.A00.get()).A01) || !c1go.A0J()) {
                i = -130847255;
            } else {
                z = A00(c1go).now() - c1go.A0Y >= 60000;
                i = -1949156092;
            }
            C02M.A00(i);
            return z;
        } catch (Throwable th) {
            C02M.A00(586638896);
            throw th;
        }
    }

    public final long A08() {
        return A00(this).now() - this.A0X;
    }

    public final long A09() {
        return A00(this).now() - this.A0Y;
    }

    public final long A0A() {
        return Math.min(A00(this).now() - this.A0a, A00(this).now() - this.A0i);
    }

    public final long A0B() {
        return A00(this).now() - this.A0d;
    }

    @Deprecated(message = "this method might return null even if activity is active as it does not support\n        multiple active activities running at the same time. Consider switching to\n        [com.facebook.common.appstate.AppStateManager#getLatestActiveActivity()] instead")
    public final Activity A0C() {
        WeakReference weakReference = this.A0o;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313183983704925L)) {
            Activity activityA0D = A0D();
            if (weakReference == null && activityA0D != null) {
                C273418w.A06(this.A0B).DBI("AppStateManager_incorrect_active_activity", "null returned while other active activity");
            }
        }
        return activity;
    }

    public final synchronized Activity A0D() {
        Activity activity;
        while (true) {
            LinkedList linkedList = this.A0O;
            if (linkedList.isEmpty()) {
                return null;
            }
            WeakReference weakReference = (WeakReference) linkedList.getLast();
            if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
                return activity;
            }
            linkedList.removeLast();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0016, code lost:
    
        if (A08() > 4000) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TriState A0E() {
        if (this.A0X != 0) {
            if (this.A0Z != 0) {
                if (this.A0Z - this.A0X <= 4000) {
                    return TriState.NO;
                }
            }
            return TriState.YES;
        }
        return TriState.UNSET;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0025, code lost:
    
        r1.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0F(Activity activity) {
        C24750yX.A0G(activity, 0);
        this.A0o = null;
        synchronized (this) {
            Iterator itDescendingIterator = this.A0O.descendingIterator();
            while (true) {
                if (!itDescendingIterator.hasNext()) {
                    break;
                } else if (activity.equals(((WeakReference) itDescendingIterator.next()).get())) {
                    break;
                }
            }
        }
        if (A06(activity)) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313183983573852L)) {
                this.A02 = ((ScheduledExecutorService) this.A0J.A00.get()).schedule(this.A0M, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                if (this.A0V != 1) {
                    C273418w.A06(this.A0B).DBI("AppStateManager_activity_decrease", AbstractC10760Rg.A0V("Count: ", this.A0V));
                }
                if (this.A0V > 0) {
                    this.A0V--;
                }
                if (this.A0V == 0 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313183983573852L)) {
                    this.A02 = ((ScheduledExecutorService) C273418w.A0D(this.A0J)).schedule(this.A0M, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                }
            }
            this.A0a = A00(this).now();
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313183983573852L) || this.A0V == 0) {
                this.A0l = false;
            }
        }
    }

    public final void A0G(Activity activity) {
        C24750yX.A0G(activity, 0);
        this.A0o = new WeakReference(activity);
        synchronized (this) {
            this.A0O.add(new WeakReference(activity));
        }
        if (A06(activity)) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            A03(this);
        }
    }

    public final void A0H(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (A06(activity)) {
            ((C1CI) this.A05.A00.get()).A01();
            this.A0f = A00(this).now();
        }
    }

    public final boolean A0I() {
        return !A0L() && A0A() > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
    }

    public final boolean A0J() {
        boolean z;
        C02M.A05("AppStateManager.<get-isUserInApp>", -937251062);
        try {
            if (A0L()) {
                C02M.A05("AppStateManager.<get-isLockScreenUp>", 1628914708);
                try {
                    boolean zInKeyguardRestrictedInputMode = ((KeyguardManager) this.A0H.A00.get()).inKeyguardRestrictedInputMode();
                    C02M.A00(-185536800);
                    if (zInKeyguardRestrictedInputMode) {
                        if (!A0L() || A09() >= 4000) {
                            z = false;
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    C02M.A00(-547876775);
                    throw th;
                }
            } else {
                if (!A0L()) {
                }
                z = false;
            }
            C02M.A00(-863749170);
            return z;
        } catch (Throwable th2) {
            C02M.A00(-2028189445);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0K() {
        boolean z;
        C02M.A05("AppStateManager.<get-isUserInAppAndNotHiding>", -609728794);
        try {
            if (!this.A0m) {
                z = A0J();
            }
            C02M.A00(1984492885);
            return z;
        } catch (Throwable th) {
            C02M.A00(-2041338628);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A0L() {
        boolean z;
        C02M.A05("AppStateManager.anyWindowsActive", -25985879);
        try {
            if (this.A00 <= 0) {
                z = this.A0V > 0;
            }
            C02M.A00(903428658);
        } catch (Throwable th) {
            C02M.A00(-481814843);
            throw th;
        }
        return z;
    }

    public final boolean A0M(long j) {
        return A09() < 4000 || A00(this).now() - this.A0f <= j;
    }
}
