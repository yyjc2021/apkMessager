package p000X;

import android.app.ActivityThread;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.artdistract.NativeArtDistract;
import com.facebook.common.hiddenapis2.ApiExemption;
import com.facebook.fixie.fixes.memory.leak.MemoryLeakFixer;
import com.facebook.fixie.fixes.signal.AppDeathSignalService;
import com.facebook.inject.FbInjector;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.19j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C274419j extends AbstractC23580vO {
    public static C274419j A00;

    /* JADX WARN: Removed duplicated region for block: B:11:0x00f6  */
    @Override // p000X.AbstractC23580vO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A01(final C0LY c0ly, Integer num) {
        InterfaceC09380Kk[] interfaceC09380KkArr;
        if (num.intValue() != 0) {
            interfaceC09380KkArr = new InterfaceC09380Kk[]{new C114475Zq(c0ly), new C114485Zr(c0ly)};
        } else {
            interfaceC09380KkArr = new InterfaceC09380Kk[32];
            C95044cd c95044cd = new C95044cd(c0ly);
            C24750yX.A0G(c0ly, 1);
            C95144cr c95144cr = new C95144cr(c0ly);
            C95154cs c95154cs = new C95154cs(c0ly);
            C95164ct c95164ct = new C95164ct(c0ly);
            AbstractC23570vN abstractC23570vN = new AbstractC23570vN(c0ly) { // from class: X.4dH
                public final Context A00;
                public final Handler A01;
                public final boolean A02;

                /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
                {
                    boolean z;
                    super(c0ly);
                    this.A00 = ((C0K2) c0ly).A01;
                    if (AbstractC93734aB.A0T(this) != null) {
                        AbstractC93764aE.A0g();
                        z = C18N.A1X(C1CO.A08(), 36316787465924238L);
                    }
                    this.A02 = z;
                    this.A01 = c0ly.Aav();
                }

                @Override // p000X.InterfaceC09380Kk
                public String getName() {
                    return "AppDeathSignalFixer";
                }

                @Override // p000X.InterfaceC09380Kk
                public void init() {
                    if (this.A02) {
                        Context context = this.A00;
                        Handler handler = this.A01;
                        if (AppDeathSignalService.A02) {
                            return;
                        }
                        AppDeathSignalService.A02 = true;
                        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
                        C49295Nla c49295Nla = new C49295Nla();
                        c49295Nla.A02 = fbUserSessionA02;
                        c49295Nla.A00 = context;
                        c49295Nla.A01 = handler;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AppDeathSignalService.A00 = c49295Nla;
                        C19510oB.A04(c49295Nla, true);
                    }
                }
            };
            C95324dJ c95324dJ = new C95324dJ(c0ly);
            C95344dL c95344dL = new C95344dL(c0ly);
            C95384dP c95384dP = new C95384dP(c0ly);
            C95474dZ c95474dZ = new C95474dZ(c0ly);
            C95484da c95484da = new C95484da(c0ly);
            AbstractC23570vN abstractC23570vN2 = new AbstractC23570vN(c0ly) { // from class: X.4db
                public static final boolean A01;
                public static final String[] A02;
                public final boolean A00;

                static {
                    A01 = Build.VERSION.SDK_INT <= 31;
                    A02 = new String[]{"com.facebook.katana", "com.facebook.wakizashi", "com.facebook.orca", "com.instagram.android"};
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
                {
                    boolean z;
                    C0LY c0lyA0T = AbstractC93734aB.A0T(this);
                    boolean zContains = Arrays.asList(A02).contains(C17890lF.A00().A00);
                    if (!A01 || c0lyA0T == null) {
                        z = false;
                    } else {
                        AbstractC93764aE.A0g();
                        if (C18N.A1X(C1CO.A08(), 36316787464547969L)) {
                            z = true;
                            if (!zContains) {
                            }
                        }
                    }
                    this.A00 = z;
                }

                public static void hookSetProcessState(ActivityThread.ApplicationThread applicationThread, int i) {
                    C04U.A00(i);
                }

                public static void origSetProcessState(ActivityThread.ApplicationThread applicationThread, int i) {
                }

                @Override // p000X.InterfaceC09380Kk
                public String getName() {
                    return "ApplicationThreadHook";
                }

                @Override // p000X.InterfaceC09380Kk
                public void init() {
                    Object[] objArr;
                    String str;
                    C09990Nr c09990Nr;
                    Object[] objArr2;
                    String str2;
                    AbstractC93734aB.A0T(this).getClass();
                    if (this.A00) {
                        try {
                            if (ApiExemption.removeRestriction_DO_NOT_USE()) {
                                Class<?> cls = Class.forName("android.app.ActivityThread$ApplicationThread");
                                Class cls2 = Integer.TYPE;
                                Method declaredMethod = C95494db.class.getDeclaredMethod("hookSetProcessState", cls, cls2);
                                Method declaredMethod2 = C95494db.class.getDeclaredMethod("origSetProcessState", cls, cls2);
                                Object obj = AnonymousClass001.A0r(ActivityThread.class, AnonymousClass000.A00(247)).get(ActivityThread.currentActivityThread());
                                if (obj != null) {
                                    Method declaredMethod3 = obj.getClass().getDeclaredMethod("setProcessState", cls2);
                                    int i = AbstractC96084eh.A00;
                                    AnonymousClass066.A00(declaredMethod3);
                                    C96234f3 c96234f3 = new C96234f3();
                                    AnonymousClass066.A00(declaredMethod3);
                                    c96234f3.A00 = declaredMethod3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AnonymousClass066.A00(declaredMethod);
                                    C96234f3 c96234f32 = new C96234f3();
                                    AnonymousClass066.A00(declaredMethod);
                                    c96234f32.A00 = declaredMethod;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AnonymousClass066.A00(declaredMethod2);
                                    C96234f3 c96234f33 = new C96234f3();
                                    AnonymousClass066.A00(declaredMethod2);
                                    c96234f33.A00 = declaredMethod2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (AbstractC96084eh.A00 == 0) {
                                        AbstractC96084eh.A00 = -7;
                                    }
                                    Method method = c96234f32.A00;
                                    if (method == null) {
                                        objArr = new Object[]{c96234f32};
                                        str = "Hook method %s is not valid.";
                                    } else if (c96234f3.A00 == null) {
                                        objArr = new Object[]{c96234f3};
                                        str = "To hook method %s is not valid.";
                                    } else if (declaredMethod2 == null) {
                                        objArr = new Object[]{c96234f33};
                                        str = "Orig method holder method %s is not valid.";
                                    } else if (!Modifier.isStatic(method.getModifiers())) {
                                        objArr = new Object[]{c96234f32};
                                        str = "Hook method %s must be static";
                                    } else {
                                        if (Modifier.isStatic(c96234f33.A00.getModifiers())) {
                                            if (AbstractC96084eh.A01(c96234f32, c96234f3) && AbstractC96084eh.A01(c96234f3, c96234f33)) {
                                                Method method2 = c96234f32.A00;
                                                if (method2 == null) {
                                                    c09990Nr = AbstractC96084eh.A02;
                                                    objArr2 = new Object[]{c96234f32};
                                                    str2 = "hook method %s cannot get a jlr Method obj. Bailing...";
                                                } else {
                                                    Method method3 = c96234f33.A00;
                                                    if (method3 == null) {
                                                        c09990Nr = AbstractC96084eh.A02;
                                                        objArr2 = new Object[]{c96234f33};
                                                        str2 = "origMethodHolder method %s cannot get a jlr Method obj. Bailing...";
                                                    } else {
                                                        Method method4 = c96234f3.A00;
                                                        if (method4 != null) {
                                                            if (AbstractC96084eh.A00 == 0) {
                                                                throw AnonymousClass001.A0P("Must init java resolved methods before calling");
                                                            }
                                                            NativeArtDistract.hookMethod(method2, method4, method3, false);
                                                            return;
                                                        } else {
                                                            c09990Nr = AbstractC96084eh.A02;
                                                            objArr2 = new Object[]{c96234f3, "<null>"};
                                                            str2 = "Cannot hook %s because it didn't return a valid executable obj (got cls: %s)";
                                                        }
                                                    }
                                                }
                                            } else {
                                                c09990Nr = AbstractC96084eh.A02;
                                                objArr2 = new Object[]{c96234f3, c96234f32};
                                                str2 = "Cannot hook %s with %s because the methods are not of the correct type.";
                                            }
                                            c09990Nr.A08(str2, objArr2);
                                        }
                                        objArr = new Object[]{c96234f33};
                                        str = "Orig method holder %s must be static";
                                    }
                                    AbstractC96084eh.A00(str, objArr);
                                    c09990Nr = AbstractC96084eh.A02;
                                    objArr2 = new Object[]{c96234f3, c96234f32};
                                    str2 = "Cannot hook %s with %s because the methods are not of the correct type.";
                                    c09990Nr.A08(str2, objArr2);
                                }
                            }
                        } catch (Throwable th) {
                            A08(th);
                            C04U c04u = C04U.A03;
                            if (c04u == null || c04u.A00 == -1) {
                                return;
                            }
                            C04U.A00(-1);
                        }
                    }
                }
            };
            C95514dd c95514dd = new C95514dd(c0ly);
            C95524de c95524de = new C95524de(c0ly);
            C95554dh c95554dh = new C95554dh(c0ly);
            AbstractC23570vN abstractC23570vN3 = new AbstractC23570vN(c0ly) { // from class: X.4dj
                public final int A00;
                public final Context A01;
                public final Handler A02;
                public final boolean A03;
                public final boolean A04;

                /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
                {
                    int iA08;
                    super(c0ly);
                    C0LY c0lyA0T = AbstractC93734aB.A0T(this);
                    this.A03 = AnonymousClass001.A1S(c0lyA0T);
                    this.A02 = c0ly.Aav();
                    if (c0lyA0T != null) {
                        AbstractC93744aC.A17(FbInjector.A00());
                        iA08 = C18N.A08(C1CO.A08(), 36598262442299859L) >= 30 ? C18N.A08(AbstractC93764aE.A0K(), 36598262442299859L) : MapboxConstants.ANIMATION_DURATION;
                    }
                    this.A00 = iA08;
                    this.A01 = ((C0K2) c0ly).A01;
                    this.A04 = c0lyA0T != null;
                }

                @Override // p000X.InterfaceC09380Kk
                public String getName() {
                    return "PackageInfoCache";
                }

                @Override // p000X.InterfaceC09380Kk
                public void init() {
                    if (this.A03) {
                        if (this.A04) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 0);
                            C0Nt.A02 = true;
                            C0Nt.A03.clear();
                            C23940wd.A03();
                            C23940wd.A04(context.getApplicationContext(), new C07750Cc(new C10000Nu()));
                            return;
                        }
                        Handler handler = this.A02;
                        int i = this.A00;
                        C24750yX.A0G(handler, 0);
                        C0Nt.A02 = true;
                        C0Nt.A01 = handler;
                        C0Nt.A03.clear();
                        C0Nt.A00 = i;
                    }
                }
            };
            C95604dm c95604dm = new C95604dm(c0ly);
            C95664dt c95664dt = new C95664dt(new C95644dr(), c0ly);
            AbstractC23570vN abstractC23570vN4 = new AbstractC23570vN(c0ly) { // from class: X.4dz
                public static final boolean A02 = C18O.A1U(Build.VERSION.SDK_INT, 30);
                public static final String[] A03 = {"oppo", "realme", "oneplus"};
                public final Handler A00;
                public final boolean A01;

                /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
                {
                    boolean z;
                    super(c0ly);
                    boolean zContains = Arrays.asList(A03).contains(Build.BRAND.toLowerCase(Locale.US));
                    C0LY c0lyA0T = AbstractC93734aB.A0T(this);
                    if (A02 && zContains && c0lyA0T != null) {
                        AbstractC93764aE.A0g();
                        z = true;
                        if (!C18N.A1X(C1CO.A08(), 36316787466382993L)) {
                        }
                    } else {
                        z = false;
                    }
                    this.A01 = z;
                    this.A00 = c0ly.Aav();
                }

                @Override // p000X.InterfaceC09380Kk
                public String getName() {
                    return "OplusActivityManagerHook";
                }

                @Override // p000X.InterfaceC09380Kk
                public void init() {
                    if (this.A01) {
                        this.A00.post(new Runnable() { // from class: X.3WG
                            public static final String __redex_internal_original_name = "OplusActivityManagerHook$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() throws IllegalAccessException, IllegalArgumentException {
                                Field fieldA03;
                                Object obj;
                                Class clsA01;
                                Field fieldA032;
                                Object obj2;
                                Class clsA012;
                                C95724dz c95724dz = this.A00;
                                ApiExemption.removeRestriction_DO_NOT_USE();
                                C058002x c058002xA00 = C058002x.A00();
                                try {
                                    Class clsA013 = c058002xA00.A01("android.app.OplusActivityManager");
                                    if (clsA013 != null && (fieldA03 = c058002xA00.A03(clsA013, "IOplusActivityManagerSingleton")) != null && (obj = fieldA03.get(null)) != null && (clsA01 = c058002xA00.A01("android.util.Singleton")) != null && (fieldA032 = c058002xA00.A03(clsA01, "mInstance")) != null && (obj2 = fieldA032.get(obj)) != null && (clsA012 = c058002xA00.A01("android.app.IOplusActivityManager")) != null) {
                                        fieldA032.set(obj, new C03F(clsA012, obj2, "OplusActivityManager", false).A00);
                                    }
                                } catch (Throwable unused) {
                                }
                                AbstractC057302p.A01(new C51720Oyp(c95724dz, 0));
                            }
                        });
                    }
                }
            };
            C95804eB c95804eB = new C95804eB(c0ly);
            MemoryLeakFixer memoryLeakFixer = new MemoryLeakFixer(new C95644dr(), c0ly);
            C95834eF c95834eF = new C95834eF(c0ly);
            C95844eG c95844eG = new C95844eG(c0ly);
            C95864eI c95864eI = new C95864eI(c0ly);
            AbstractC23570vN abstractC23570vN5 = new AbstractC23570vN(c0ly) { // from class: X.4eV
                public final boolean A00;

                /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
                {
                    boolean z;
                    if (AbstractC93734aB.A0T(this) != null) {
                        AbstractC93764aE.A0g();
                        z = C18N.A1X(C1CO.A08(), 36316787467628191L);
                    }
                    this.A00 = z;
                }

                @Override // p000X.InterfaceC09380Kk
                public String getName() {
                    return "WatchdogInitializer";
                }

                @Override // p000X.InterfaceC09380Kk
                public void init() throws SecurityException {
                    if (this.A00) {
                        final C112815Qo c112815QoA00 = C112815Qo.A00();
                        c112815QoA00.A02 = A06();
                        c112815QoA00.A03(this.A01.Aav());
                        C0PW c0pw = C0PW.A02;
                        if (c0pw != null) {
                            c112815QoA00.A03(c0pw.A00);
                        }
                        if (AbstractC93734aB.A0T(this) != null) {
                            AbstractC93744aC.A17(FbInjector.A00());
                            if (C18N.A1X(C1CO.A08(), 36316787468938925L)) {
                                AbstractC112855Qv.A00 = true;
                            }
                            if (C18N.A1X(AbstractC93764aE.A0K(), 36316787468021412L)) {
                                C112815Qo.A08 = true;
                            }
                            if (C18N.A1X(AbstractC93764aE.A0K(), 36316787467955875L)) {
                                OGN.A0D = true;
                            }
                            if (C18N.A1X(AbstractC93764aE.A0K(), 36316787467693728L)) {
                                C112815Qo.A00().A05(C272118f.A01(16422), "SharedBackgroundExecutor");
                                C112815Qo.A00().A05(C272118f.A01(16414), "SharedNormalExecutor");
                                C112815Qo.A00().A05(C272118f.A01(16423), "SharedForegroundExecutor");
                            }
                            c112815QoA00.A00 = Math.min(60000L, Math.max(20000L, C18N.A0B(AbstractC93764aE.A0K(), 36598262445576669L)));
                            if (c112815QoA00.A03 == null) {
                                Thread thread = new Thread(new Runnable() { // from class: X.5Qw
                                    public static final String __redex_internal_original_name = "Watchdog$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() throws InterruptedException {
                                        Looper looper;
                                        C112815Qo c112815Qo = c112815QoA00;
                                        AbstractC13400bm.A00(0, -288382106);
                                        long j = c112815Qo.A00 / 2;
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        while (true) {
                                            if (C112815Qo.A08) {
                                                try {
                                                    ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
                                                    while (threadGroup.getParent() != null) {
                                                        threadGroup = threadGroup.getParent();
                                                    }
                                                    int iActiveCount = threadGroup.activeCount();
                                                    int i = iActiveCount + (iActiveCount / 2);
                                                    Thread[] threadArr = new Thread[i];
                                                    threadGroup.enumerate(threadArr);
                                                    for (int i2 = 0; i2 < i; i2++) {
                                                        Thread thread2 = threadArr[i2];
                                                        if (thread2 != null && thread2 != c112815Qo.A01 && (thread2 instanceof HandlerThread) && (looper = ((HandlerThread) thread2).getLooper()) != null) {
                                                            C112815Qo.A01(looper, c112815Qo);
                                                        }
                                                    }
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            arrayListA0t.clear();
                                            synchronized (c112815Qo.A05) {
                                                arrayListA0t.addAll(c112815Qo.A06);
                                                Iterator it = c112815Qo.A07.iterator();
                                                while (it.hasNext()) {
                                                    arrayListA0t.remove((InterfaceC165257nd) it.next());
                                                }
                                            }
                                            if (!Debug.isDebuggerConnected()) {
                                                Iterator it2 = arrayListA0t.iterator();
                                                while (it2.hasNext()) {
                                                    ((InterfaceC164107lb) it2.next()).BkW();
                                                }
                                            }
                                            long jUptimeMillis = SystemClock.uptimeMillis();
                                            for (long jUptimeMillis2 = j; jUptimeMillis2 > 0; jUptimeMillis2 -= SystemClock.uptimeMillis() - jUptimeMillis) {
                                                try {
                                                    Thread.sleep(jUptimeMillis2);
                                                } catch (InterruptedException unused2) {
                                                }
                                            }
                                            boolean zAEq = true;
                                            if (!Debug.isDebuggerConnected()) {
                                                Iterator it3 = arrayListA0t.iterator();
                                                while (it3.hasNext()) {
                                                    zAEq &= ((InterfaceC165257nd) it3.next()).AEq();
                                                }
                                            }
                                            long jUptimeMillis3 = SystemClock.uptimeMillis();
                                            for (long jUptimeMillis4 = j; jUptimeMillis4 > 0; jUptimeMillis4 -= SystemClock.uptimeMillis() - jUptimeMillis3) {
                                                try {
                                                    Thread.sleep(jUptimeMillis4);
                                                } catch (InterruptedException unused3) {
                                                }
                                            }
                                            if (!zAEq && !Debug.isDebuggerConnected()) {
                                                Iterator it4 = arrayListA0t.iterator();
                                                while (it4.hasNext()) {
                                                    ((InterfaceC165257nd) it4.next()).Cqo();
                                                }
                                            }
                                        }
                                    }
                                }, "watchdog");
                                c112815QoA00.A03 = thread;
                                thread.start();
                            }
                        }
                    }
                }
            };
            C95974eW c95974eW = new C95974eW(c0ly);
            C95984eX c95984eX = new C95984eX(c0ly);
            C95994eY c95994eY = new C95994eY(c0ly);
            if (c95994eY.A05(C19Z.class) != null) {
                C1BN.A0D(FbInjector.A00());
                boolean z = C18N.A1X(C1CO.A08(), 36316787468086949L);
                c95994eY.A00 = z;
                System.arraycopy(new InterfaceC09380Kk[]{c95044cd, c95144cr, c95154cs, c95164ct, abstractC23570vN, c95324dJ, c95344dL, c95384dP, c95474dZ, c95484da, abstractC23570vN2, c95514dd, c95524de, c95554dh, abstractC23570vN3, c95604dm, c95664dt, abstractC23570vN4, c95804eB, memoryLeakFixer, c95834eF, c95844eG, c95864eI, abstractC23570vN5, c95974eW, c95984eX, c95994eY}, 0, interfaceC09380KkArr, 0, 27);
                System.arraycopy(new InterfaceC09380Kk[]{new AbstractC23570vN(c0ly) { // from class: X.4eZ
                    public final boolean A00;
                    public final boolean A01;
                    public final boolean A02;

                    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
                    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
                    {
                        boolean z2;
                        boolean z3;
                        boolean z4;
                        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
                        if (c0lyA0T != null) {
                            AbstractC93764aE.A0g();
                            z2 = C18N.A1X(C1CO.A08(), 36316787468283559L);
                        }
                        this.A01 = z2;
                        if (c0lyA0T != null) {
                            AbstractC93764aE.A0g();
                            z3 = C18N.A1X(C1CO.A08(), 36316787468349096L);
                        }
                        this.A02 = z3;
                        if (c0lyA0T != null) {
                            AbstractC93764aE.A0g();
                            z4 = C18N.A1X(C1CO.A08(), 36316787468414633L);
                        }
                        this.A00 = z4;
                    }

                    @Override // p000X.InterfaceC09380Kk
                    public String getName() {
                        return "ApplicationThreadHook";
                    }

                    @Override // p000X.InterfaceC09380Kk
                    public void init() {
                        if (this.A01) {
                            try {
                                C7Yc c7Yc = new C7Yc();
                                Constructor constructor = c7Yc.A00;
                                if (constructor == null || c7Yc.A01 == null || c7Yc.A02 == null) {
                                    return;
                                }
                                try {
                                    MessageQueue messageQueue = (MessageQueue) constructor.newInstance(false);
                                    if (messageQueue != null) {
                                        Handler handlerA00 = AbstractC09960No.A00();
                                        boolean z2 = this.A02;
                                        boolean z3 = this.A00;
                                        C55190RcC c55190RcC = new C55190RcC("ActivityThreadHandlerMonitor");
                                        c55190RcC.A02 = c7Yc;
                                        c55190RcC.A01 = messageQueue;
                                        c55190RcC.A00 = handlerA00;
                                        c55190RcC.A03 = new QKE(handlerA00, z2, z3);
                                        if (z2) {
                                            c55190RcC.A04 = new QKE(handlerA00, false, z3);
                                        }
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c55190RcC.start();
                                    }
                                } catch (Exception unused) {
                                }
                            } catch (Throwable th) {
                                A08(th);
                            }
                        }
                    }
                }, new C96014ea(c0ly), new C96024eb(c0ly), new C96044ed(c0ly), new C96054ee(c0ly)}, 0, interfaceC09380KkArr, 27, 5);
            }
        }
        return Arrays.asList(interfaceC09380KkArr);
    }
}
