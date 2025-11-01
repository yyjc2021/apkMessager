package p000X;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.lacrima.common.asl.aslnative.AppStateLoggerNative;
import com.facebook.errorreporting.lacrima.detector.lifecycle.ApplicationLifecycleDetector$ActivityCallbacks;
import com.facebook.errorreporting.lacrima.detector.lifecycle.ApplicationLifecycleDetector$ActivityCallbacksApi29;
import com.facebook.errorreporting.lacrima.detector.lifecycle.ApplicationLifecycleDetector$SplashTransition;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0u2 */
/* loaded from: classes.dex */
public final class C22800u2 implements InterfaceC21340rU, InterfaceC20260pW {
    public static final Object A0X = new ApplicationLifecycleDetector$SplashTransition();
    public C20430po A00;
    public C0qG A01;
    public WeakReference A03;
    public boolean A04;
    public boolean A05;
    public final Application A06;
    public final C12430a1 A07;
    public final InterfaceC19380ny A08;
    public final C19740oc A0A;
    public final C20650qH A0C;
    public final C20910ql A0D;
    public final C22140sq A0E;
    public final C0v3 A0K;
    public final RunnableC23440v6 A0L;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final HandlerThread A0S;
    public final C12460a5 A0T;
    public final C22370tF A0U;
    public final boolean A0V;
    public final InterfaceC20290pa A0B = new InterfaceC20290pa() { // from class: X.0tp
        public C22710tp() {
        }

        @Override // p000X.InterfaceC20290pa
        public void CJO(C15770fs c15770fs) {
            C22800u2 c22800u2 = this.A00;
            C20650qH c20650qH = c22800u2.A0C;
            if (c20650qH == null || !c15770fs.AVg()) {
                return;
            }
            Activity activity = ((AbstractC15740fp) c15770fs).A00;
            boolean z = c15770fs.A03;
            int iA03 = c22800u2.A07.A03();
            synchronized (c20650qH) {
                Integer num = z ? C0RG.A05 : C0RG.A06;
                C12460a5 c12460a5 = c20650qH.A0D;
                char cA00 = (c12460a5 == null || activity == null) ? ' ' : c12460a5.A00(C12430a1.A02(activity));
                if (iA03 > 127) {
                    iA03 = StringTreeSet.OFFSET_BASE_ENCODING;
                }
                C20650qH.A02(c20650qH, num, (byte) cA00, (byte) iA03);
            }
        }

        @Override // p000X.InterfaceC20290pa
        public void CJQ(C15770fs c15770fs) {
            C22800u2 c22800u2 = this.A00;
            C20650qH c20650qH = c22800u2.A0C;
            if (c20650qH == null || !c15770fs.AVg()) {
                return;
            }
            Activity activity = ((AbstractC15740fp) c15770fs).A00;
            boolean z = c15770fs.A03;
            int iA03 = c22800u2.A07.A03();
            synchronized (c20650qH) {
                Integer num = z ? C0RG.A03 : C0RG.A04;
                C12460a5 c12460a5 = c20650qH.A0D;
                char cA00 = (c12460a5 == null || activity == null) ? ' ' : c12460a5.A00(C12430a1.A02(activity));
                if (iA03 > 127) {
                    iA03 = StringTreeSet.OFFSET_BASE_ENCODING;
                }
                C20650qH.A02(c20650qH, num, (byte) cA00, (byte) iA03);
            }
        }
    };
    public final InterfaceC19420o2 A09 = new InterfaceC19420o2() { // from class: X.0tq
        @Override // p000X.InterfaceC19420o2
        public void CMV() {
            C20650qH c20650qH = this.A00.A0C;
            if (c20650qH != null) {
                synchronized (c20650qH) {
                    AnonymousClass001.A18(c20650qH, C0RG.A09);
                }
            }
        }

        @Override // p000X.InterfaceC19420o2
        public void CMW() {
            C20650qH c20650qH = this.A00.A0C;
            if (c20650qH != null) {
                synchronized (c20650qH) {
                    AnonymousClass001.A18(c20650qH, C0RG.A0A);
                }
            }
        }

        @Override // p000X.InterfaceC19420o2
        public void CUY() {
            C20650qH c20650qH = this.A00.A0C;
            if (c20650qH != null) {
                synchronized (c20650qH) {
                    AnonymousClass001.A18(c20650qH, C0RG.A07);
                }
            }
        }

        @Override // p000X.InterfaceC19420o2
        public void CUZ() {
            C20650qH c20650qH = this.A00.A0C;
            if (c20650qH != null) {
                synchronized (c20650qH) {
                    AnonymousClass001.A18(c20650qH, C0RG.A08);
                }
            }
        }
    };
    public Integer A02 = C0RG.A01;
    public final Object A0M = AnonymousClass001.A0S();
    public final Object A0N = AnonymousClass001.A0S();
    public volatile Handler A0W = null;
    public final C22730tr A0F = new C22730tr(this);
    public final C22740ts A0G = new C22740ts(this);
    public final C22750tt A0H = new C22750tt(this);
    public final C22760tu A0I = new C22760tu(this);
    public final C22770tv A0J = new C22770tv(this);
    public final boolean A0R = true;

    public static void A01(Activity activity, C22800u2 c22800u2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (c22800u2.A04) {
            return;
        }
        if (activity != null) {
            C0v3 c0v3 = c22800u2.A0K;
            File fileA02 = c0v3.A05;
            if (fileA02 == null) {
                fileA02 = c0v3.A02();
            }
            try {
                FileWriter fileWriter = new FileWriter(AnonymousClass001.A0F(fileA02, "first_intent.txt"), false);
                try {
                    fileWriter.write(activity.getIntent().toString());
                    fileWriter.close();
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        C20430po c20430po = c22800u2.A00;
        if (c20430po != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - c22800u2.A0K.A02;
            synchronized (c20430po.A02) {
                C20430po.A05(c20430po, Long.toString(jUptimeMillis), 167, 10, false);
                c20430po.A01.A00.put(178, (byte) 48);
                C20430po.A02(c20430po);
            }
            C20910ql c20910ql = c22800u2.A0D;
            if (c20910ql != null) {
                c20910ql.A01(2);
            }
        }
        c22800u2.A04 = true;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        synchronized (this.A0N) {
            if (this.A05) {
                return;
            }
            this.A05 = true;
            C0v3 c0v3 = this.A0K;
            C20430po c20430poA01 = c0v3.A03;
            if (c20430poA01 == null) {
                c20430poA01 = c0v3.A01();
            }
            this.A00 = c20430poA01;
            c20430poA01.A0D(EnumC20420pn.A0A);
            C20650qH c20650qH = this.A0C;
            if (c20650qH != null) {
                synchronized (c20650qH) {
                    C20700qN c20700qN = c20650qH.A06;
                    if (c20700qN != null && !c20650qH.A0C) {
                        c20650qH.A0C = true;
                        c20650qH.A0B = true;
                        try {
                            c20650qH.A05 = c20700qN.A0A();
                        } catch (Exception e) {
                            AbstractC23000uN.A00().C3q("AppLiftcycleStart", e, null);
                            C20650qH.A01(c20650qH, e, "Exception on start");
                        }
                        short s = c20650qH.A0J;
                        if (s > 0) {
                            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                            c20650qH.A09 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                            A04(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
                            long j = s;
                            c20650qH.A0A = c20650qH.A09.scheduleWithFixedDelay(c20650qH.A0I, j, j, TimeUnit.MILLISECONDS);
                        }
                        RunnableC23440v6 runnableC23440v6 = c20650qH.A0H;
                        C20600qB c20600qB = c20650qH.A0E;
                        synchronized (runnableC23440v6.A03) {
                            runnableC23440v6.A01 = c20600qB;
                        }
                        AbstractC12520aD.A04.add(c20650qH.A0F);
                    }
                }
            }
            Application.ActivityLifecycleCallbacks applicationLifecycleDetector$ActivityCallbacksApi29 = Build.VERSION.SDK_INT >= 29 ? new ApplicationLifecycleDetector$ActivityCallbacksApi29(this) : new ApplicationLifecycleDetector$ActivityCallbacks(this);
            C22790tx c22790tx = new C22790tx(this);
            this.A06.registerActivityLifecycleCallbacks(applicationLifecycleDetector$ActivityCallbacksApi29);
            synchronized (AbstractC12450a4.A02) {
                AbstractC12450a4.A00 = c22790tx;
            }
            InterfaceC19380ny interfaceC19380ny = this.A08;
            if (interfaceC19380ny != null && this.A00 != null) {
                Integer numAf2 = interfaceC19380ny.Af2();
                this.A02 = numAf2;
                this.A00.A06(AbstractC19370nx.A00(numAf2));
                Integer num = this.A02;
                if (num == C0RG.A01 || num == C0RG.A0Y || num == C0RG.A0C) {
                    interfaceC19380ny.CxN(this.A0F);
                }
            }
            if (this.A0R) {
                C12430a1 c12430a1 = this.A07;
                C22750tt c22750tt = this.A0H;
                synchronized (c12430a1.A08) {
                    c12430a1.A02 = c22750tt;
                }
            }
            C12430a1 c12430a12 = this.A07;
            C22740ts c22740ts = this.A0G;
            Object obj = c12430a12.A08;
            synchronized (obj) {
                c12430a12.A01 = c22740ts;
            }
            if (this.A0Q) {
                C22770tv c22770tv = this.A0J;
                synchronized (obj) {
                    c12430a12.A04 = c22770tv;
                }
            }
            if (this.A0P) {
                C22760tu c22760tu = this.A0I;
                synchronized (obj) {
                    c12430a12.A03 = c22760tu;
                }
            }
        }
    }

    public static void A00() {
        synchronized (A0X) {
        }
    }

    public static void A02(Activity activity, C22800u2 c22800u2, Integer num) {
        boolean zIsFinishing;
        if (activity != null) {
            zIsFinishing = activity.isFinishing();
        } else {
            activity = null;
            zIsFinishing = false;
        }
        c22800u2.A05(activity, num, null, zIsFinishing);
    }

    public static void A03(InterfaceC13230bV interfaceC13230bV, C19740oc c19740oc, EnumC20320pd enumC20320pd) {
        InterfaceC21340rU interfaceC21340rUA06 = c19740oc.A06(C22800u2.class);
        if (interfaceC21340rUA06 != null) {
            c19740oc.A07(interfaceC13230bV, enumC20320pd, interfaceC21340rUA06);
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC19750od.A01(enumC20320pd, interfaceC13230bV.B1V(), mapA0w);
        AbstractC23000uN.A00().C3q("ApplicationLifecycleDetector.addExtraCollector", AnonymousClass001.A0T("Unable to add extra collector to ApplicationLifecycleDetector"), mapA0w);
        C18960nH.A0F("lacrima", "Cannot find registered detector");
    }

    public static void A04(ScheduledExecutorService scheduledExecutorService) {
        if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) scheduledExecutorService).setRemoveOnCancelPolicy(true);
        }
    }

    public void A05(Activity activity, Integer num, String str, boolean z) {
        C12430a1 c12430a1;
        C067007p c067007p;
        boolean zA01;
        boolean z2;
        boolean zA00;
        int i;
        C12460a5 c12460a5;
        Object obj;
        C067007p c067007p2;
        if (this.A00 == null) {
            C18960nH.A0F("lacrima", "ApplicationLifecycleDetector.start() wasn't called?");
            return;
        }
        C19740oc c19740oc = this.A0A;
        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
        if (c19740oc.A0E) {
            return;
        }
        EnumC20320pd enumC20320pd2 = EnumC20320pd.LARGE_REPORT;
        if (c19740oc.A0F) {
            return;
        }
        if (this.A0E != null && AppStateLoggerNative.sAppStateLoggerNativeInited && AppStateLoggerNative.isShuttingDownNative()) {
            return;
        }
        synchronized (this) {
            c12430a1 = this.A07;
            synchronized (c12430a1) {
                Integer num2 = c12430a1.A06 ? C0RG.A15 : C0RG.A02;
                c067007p = new C067007p();
                c067007p.A00 = num2;
                c067007p.A02 = null;
                c067007p.A04 = false;
                c067007p.A03 = false;
                c067007p.A01 = null;
                WeakReference weakReference = c12430a1.A05;
                if (weakReference == null || (obj = weakReference.get()) == null || (c067007p2 = (C067007p) c12430a1.A0A.get(obj)) == null) {
                    Iterator itA10 = AnonymousClass001.A10(c12430a1.A0A);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        if (((C067007p) entryA13.getValue()).A00.compareTo(c067007p.A00) < 0) {
                            c067007p.A01 = entryA13.getKey();
                            c067007p.A00 = ((C067007p) entryA13.getValue()).A00;
                            c067007p.A02 = C12430a1.A02(c067007p.A01);
                            c067007p.A04 = ((C067007p) entryA13.getValue()).A04;
                            c067007p.A03 = ((C067007p) entryA13.getValue()).A03;
                            c067007p.A05 = ((C067007p) entryA13.getValue()).A05;
                        }
                    }
                } else {
                    c067007p.A01 = obj;
                    c067007p.A00 = c067007p2.A00;
                    c067007p.A02 = C12430a1.A02(obj);
                    c067007p.A04 = c067007p2.A04;
                    c067007p.A03 = c067007p2.A03;
                    c067007p.A05 = c067007p2.A05;
                }
            }
        }
        String str2 = c067007p.A02;
        char cA00 = (str2 == null || (c12460a5 = this.A0T) == null) ? ' ' : c12460a5.A00(str2);
        this.A03 = new WeakReference(c067007p.A01);
        if (activity == null) {
            zA01 = false;
            z2 = false;
            zA00 = false;
        } else if (this.A0V) {
            if (this.A0W != null) {
                this.A0W.post(new Runnable() { // from class: X.07r
                    public static final String __redex_internal_original_name = "ApplicationLifecycleDetector$$ExternalSyntheticLambda0";
                    public final /* synthetic */ Activity A00;
                    public final /* synthetic */ C22800u2 A01;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C22800u2 c22800u2 = c22800u2;
                        Activity activity2 = activity;
                        if (c22800u2.A00 != null) {
                            boolean zA002 = AbstractC067707x.A00(activity2);
                            boolean zA012 = AbstractC067707x.A01(activity2);
                            C20430po c20430po = c22800u2.A00;
                            synchronized (c20430po.A02) {
                                MappedByteBuffer mappedByteBuffer = c20430po.A01.A00;
                                mappedByteBuffer.put(1985, (byte) (zA002 ? 49 : 48));
                                mappedByteBuffer.put(1986, (byte) (zA012 ? 49 : 48));
                            }
                        }
                    }

                    public /* synthetic */ RunnableC067207r(Activity activity2, C22800u2 this) {
                        c22800u2 = this;
                        activity = activity2;
                    }
                });
            }
            zA01 = false;
            z2 = false;
            zA00 = false;
        } else {
            zA00 = AbstractC067707x.A00(activity2);
            zA01 = AbstractC067707x.A01(activity2);
            z2 = true;
        }
        C20430po c20430po = this.A00;
        Integer num3 = c067007p.A00;
        char cA002 = AbstractC12420a0.A00(num);
        synchronized (c12430a1) {
            i = c12430a1.A00;
        }
        C20430po.A03(c20430po, num3, Integer.valueOf(i), Integer.valueOf(c12430a1.A03()), str, cA00, cA002, z, false, z2, zA00, zA01);
        if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01) || num.equals(C0RG.A00)) {
            boolean zA002 = AbstractC20400pl.A00(C0a6.A00(c067007p.A00));
            C20650qH c20650qH = this.A0C;
            if (c20650qH != null) {
                c20650qH.C6g(zA002);
            }
            C0qG c0qG = this.A01;
            if (c0qG != null) {
                c0qG.C6g(zA002);
            }
        }
        C19700oY c19700oY = new C19700oY(null);
        c19740oc.A09(c19700oY, enumC20320pd, this);
        c19740oc.A09(c19700oY, enumC20320pd2, this);
    }

    public void A06(boolean z) {
        synchronized (this.A0N) {
            if (this.A05) {
                C20650qH c20650qH = this.A0C;
                if (c20650qH != null) {
                    synchronized (c20650qH) {
                        AnonymousClass001.A18(c20650qH, z ? C0RG.A0Y : C0RG.A0j);
                    }
                }
                C20430po c20430po = this.A00;
                if (c20430po != null) {
                    c20430po.A0E(Boolean.valueOf(!z));
                }
            }
        }
    }

    @Override // p000X.InterfaceC20260pW
    public void CMY(int i) {
        C20650qH c20650qH = this.A0C;
        if (c20650qH != null) {
            synchronized (c20650qH) {
                if (i > 126) {
                    i = StringTreeSet.OFFSET_BASE_ENCODING;
                }
                C20650qH.A02(c20650qH, C0RG.A0B, (byte) i);
            }
        }
    }

    @Override // p000X.InterfaceC21340rU
    public C22370tF getLimiter() {
        return this.A0U;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A05;
    }

    @Override // p000X.InterfaceC21340rU
    public int getHealthEventSamplingRate() {
        return 1000000;
    }

    public C22800u2(Application application, C12430a1 c12430a1, C12460a5 c12460a5, InterfaceC19380ny interfaceC19380ny, C19740oc c19740oc, C0qG c0qG, InterfaceC20660qI interfaceC20660qI, C20910ql c20910ql, C22140sq c22140sq, C22370tF c22370tF, C0v3 c0v3, RunnableC23440v6 runnableC23440v6, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A06 = application;
        this.A0K = c0v3;
        this.A0A = c19740oc;
        this.A07 = c12430a1;
        this.A0T = c12460a5;
        this.A01 = c0qG;
        this.A08 = interfaceC19380ny;
        this.A0L = runnableC23440v6;
        this.A0E = c22140sq;
        this.A0O = z;
        this.A0D = c20910ql;
        this.A0U = c22370tF;
        this.A0V = z2;
        if (z2) {
            HandlerThread handlerThread = new HandlerThread() { // from class: X.0tw
                public static final String __redex_internal_original_name = "ApplicationLifecycleDetector$8";

                {
                    super("AsyncQueryMultiWindow");
                }

                @Override // android.os.HandlerThread
                public void onLooperPrepared() {
                    Looper looper = getLooper();
                    if (looper != null) {
                        this.A00.A0W = new Handler(looper);
                    }
                }
            };
            this.A0S = handlerThread;
            handlerThread.start();
        }
        File file = c0v3.A05;
        this.A0C = new C20650qH(c12460a5, interfaceC20660qI, runnableC23440v6, file == null ? c0v3.A02() : file, i);
        this.A0P = z3;
        this.A0Q = z4;
    }
}
