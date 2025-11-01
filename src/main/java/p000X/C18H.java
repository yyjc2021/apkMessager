package p000X;

import android.app.Application;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.common.asl.aslnative.AppStateLoggerNative;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;

/* renamed from: X.18H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18H implements InterfaceC20950qp {

    /* renamed from: $t */
    public final int f83$t;
    public final Object A00;

    public C18H(Object obj, int i) {
        this.f83$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC20950qp
    public EnumC20980qs B1U() {
        switch (this.f83$t) {
            case 0:
                return EnumC20980qs.A09;
            case 1:
                return EnumC20980qs.A0h;
            case 2:
                return EnumC20980qs.A0v;
            case 3:
                return EnumC20980qs.A0q;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC20950qp
    public Integer BOa() {
        switch (this.f83$t) {
            case 0:
            case 1:
                return C0RG.A01;
            case 2:
                return C0RG.A0N;
            case 3:
                return C0RG.A0C;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC20950qp
    public void BTN(final C21070r1 c21070r1) {
        int i;
        int i2;
        final String str;
        switch (this.f83$t) {
            case 0:
                EnumC22360tE enumC22360tE = C0v3.A0A;
                if (enumC22360tE == EnumC22360tE.A04) {
                    str = "anr";
                } else if (enumC22360tE == EnumC22360tE.A0N) {
                    str = "native_crash";
                } else if (enumC22360tE != EnumC22360tE.A0W) {
                    return;
                } else {
                    str = "ufad";
                }
                ExecutorService executorServiceA01 = C20570q8.A01();
                final C24320xZ c24320xZ = (C24320xZ) this.A00;
                executorServiceA01.execute(new Runnable() { // from class: X.0F6
                    public static final String __redex_internal_original_name = "BlackBoxConfig$1$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        C0F7.A00(c21070r1, str);
                    }
                });
                return;
            case 1:
                if (!BreakpadManager.isActive()) {
                    C18960nH.A0F("lacrima", "Breakpad was not active when NativeAslConfig.libInit called.");
                }
                AbstractC11170Te.A02("AppStateLoggerNative.initializeNativeCrashReporting", 1803144814);
                try {
                    C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                    synchronized (AnonymousClass003.class) {
                        File fileA02 = c0v3A0D.A05;
                        if (fileA02 == null) {
                            fileA02 = c0v3A0D.A02();
                        }
                        boolean z = AnonymousClass003.A00 ? AnonymousClass003.A01 : false;
                        boolean zA1N = AnonymousClass001.A1N(c21070r1.A07() ? 1 : 0);
                        if (!AppStateLoggerNative.sAppStateLoggerNativeInited) {
                            String path = AnonymousClass001.A0F(fileA02, "native_state.txt").getPath();
                            String path2 = AnonymousClass001.A0F(fileA02, "anr_state.txt").getPath();
                            String path3 = AnonymousClass001.A0F(fileA02, "dump_state.txt").getPath();
                            C20050pB.loadLibrary("appstatelogger2");
                            AbstractC11170Te.A02("registerWithNativeCrashHandler", 1201023782);
                            try {
                                AppStateLoggerNative.registerWithNativeCrashHandler(path, path2, path3, "", false);
                                AbstractC11170Te.A00(-1614600094);
                                AbstractC11170Te.A02("registerStreamWithBreakpad", -899159286);
                                try {
                                    AppStateLoggerNative.registerStreamWithBreakpad();
                                    AbstractC11170Te.A00(1338176473);
                                    AbstractC11170Te.A02("registerOomHandler", -1905257659);
                                    try {
                                        AppStateLoggerNative.registerOomHandler();
                                        AbstractC11170Te.A00(-2147142813);
                                        if (zA1N) {
                                            AbstractC11170Te.A02("registerSelfSigkill", 125594497);
                                            try {
                                                AppStateLoggerNative.sSelfSignalFunctionsSuccessfullyHooked = AppStateLoggerNative.registerSelfSigkillHandlers();
                                                if (C17000jT.A01() != null) {
                                                    Runnable runnable = new Runnable() { // from class: X.008
                                                        public static final String __redex_internal_original_name = "AppStateLoggerNative$1";

                                                        @Override // java.lang.Runnable
                                                        public void run() {
                                                            AppStateLoggerNative.selfSigkillWithoutUpdatingAppStateLogStatus();
                                                        }
                                                    };
                                                    C17000jT.A04 = runnable;
                                                    synchronized (C00B.class) {
                                                        try {
                                                            C00B.A00 = runnable;
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                    C17000jT.A03(new InterfaceC17040jX() { // from class: X.00E
                                                        @Override // p000X.InterfaceC17040jX
                                                        public void BR5(Thread thread, Throwable th2) {
                                                            AppStateLoggerNative.disableSelfSigkillHandlers();
                                                        }
                                                    }, 100);
                                                }
                                                if (C19510oB.A04 != null) {
                                                    ReportFieldString reportFieldString = AbstractC19630oQ.A9w;
                                                    synchronized (AppStateLoggerNative.class) {
                                                        try {
                                                            i2 = AppStateLoggerNative.sSelfSignalFunctionsSuccessfullyHooked;
                                                        } finally {
                                                        }
                                                    }
                                                    C20800qY.A00.A02(reportFieldString, EnumC20320pd.CRITICAL_REPORT, Integer.toString(i2));
                                                }
                                                AbstractC11170Te.A00(513980915);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                i = -672223899;
                                                AbstractC11170Te.A00(i);
                                                throw th;
                                            }
                                        }
                                        synchronized (AppStateLoggerNative.class) {
                                            try {
                                                AppStateLoggerNative.appInForeground(z, z);
                                                AppStateLoggerNative.sAppStateLoggerNativeInited = true;
                                            } finally {
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i = 568220524;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = 2046067049;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i = 424821497;
                            }
                        }
                    }
                    AbstractC11170Te.A00(1552781847);
                    return;
                } catch (Throwable th6) {
                    AbstractC11170Te.A00(-1055772912);
                    throw th6;
                }
            case 2:
                C22890uC.A01 = true;
                return;
            case 3:
                C24750yX.A0G(c21070r1, 0);
                Application application = ((C22200sw) this.A00).A00;
                C19740oc c19740ocA0B = AnonymousClass001.A0B(c21070r1);
                C24750yX.A0C(c19740ocA0B);
                C0v3 c0v3 = c19740ocA0B.A02;
                File fileA022 = c0v3.A05;
                if (fileA022 == null) {
                    fileA022 = c0v3.A02();
                }
                C04f c04fA00 = C04f.A00();
                Lock lock = c04fA00.A05;
                lock.lock();
                try {
                    c04fA00.A00 = fileA022;
                    Iterator it = c04fA00.A04.keySet().iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        ((C05S) it.next()).BU5(fileA022, String.valueOf(i3));
                        i3++;
                    }
                    lock.unlock();
                    String str2 = c0v3.A07;
                    C24750yX.A0C(str2);
                    File[] fileArrA05 = c0v3.A05(str2);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (File file : fileArrA05) {
                        if (!C24750yX.areEqual(file.getAbsolutePath(), fileA022.getAbsolutePath())) {
                            arrayListA0t.add(file);
                        }
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        File file2 = (File) it2.next();
                        C20390pk c20390pkA00 = C20390pk.A00(application.getApplicationContext(), c0v3, file2, false);
                        String strA02 = c20390pkA00.A02();
                        Integer num = c20390pkA00.A04() ? C0RG.A01 : C0RG.A00;
                        boolean z2 = c20390pkA00.A06;
                        String name = file2.getName();
                        arrayListA1R.add(new C060204i(file2, num, strA02, name.substring(name.indexOf(45) + 1), z2));
                    }
                    try {
                        C04f c04fA002 = C04f.A00();
                        C060204i[] c060204iArr = (C060204i[]) arrayListA1R.toArray(new C060204i[0]);
                        c04fA002.A02((C060204i[]) Arrays.copyOf(c060204iArr, c060204iArr.length));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                } catch (Throwable th7) {
                    lock.unlock();
                    throw th7;
                }
            default:
                return;
        }
    }
}
