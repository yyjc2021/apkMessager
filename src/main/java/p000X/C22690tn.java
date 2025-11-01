package p000X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.HashMap;

/* renamed from: X.0tn */
/* loaded from: classes.dex */
public final class C22690tn implements InterfaceC21340rU {
    public static final InterfaceC22030sf A07 = new InterfaceC22030sf() { // from class: X.0tk
    };
    public InterfaceC22030sf A00;
    public C24300xX A01;
    public int A02;
    public boolean A03;
    public final C19740oc A04;
    public final InterfaceC22030sf A05;
    public final C0v3 A06;
    public byte[] mOomReservation;

    /* JADX WARN: Removed duplicated region for block: B:69:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Thread thread, Throwable th) {
        Throwable thA00;
        this.mOomReservation = null;
        long jA06 = AnonymousClass001.A06();
        C0v3 c0v3 = this.A06;
        C20430po c20430poA01 = c0v3.A01();
        c20430poA01.A0D(th instanceof C17010jU ? EnumC20420pn.A0C : EnumC20420pn.A0B);
        C20380pj c20380pj = new C20380pj(c20430poA01.A01.A01);
        int i = 1;
        boolean z = false;
        if (!AbstractC23020uP.A04 && !AbstractC20400pl.A00(c20380pj.A08())) {
            if (this.A03) {
                return;
            }
            i = this.A02;
            if (i <= 0) {
                i = 0;
            }
        }
        C19700oY c19700oY = new C19700oY(th);
        if (i > 0) {
            try {
                C19700oY.A02(AbstractC19630oQ.A1E, c19700oY, i);
            } catch (Throwable th2) {
                th = th2;
                thA00 = null;
                AbstractC23000uN.A00().C3q("JavaDetect", th, null);
                c19700oY.A0A(AbstractC19630oQ.A6Z, th.getMessage());
                C19740oc c19740oc = this.A04;
                EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                c19740oc.A0E(enumC20320pd, this);
                c19740oc.A08(c19700oY, enumC20320pd, this);
                c19740oc.A0E = true;
                if (!z) {
                }
                if (thA00 != null) {
                }
                EnumC20320pd enumC20320pd2 = EnumC20320pd.LARGE_REPORT;
                c19740oc.A0E(enumC20320pd2, this);
                c19740oc.A08(c19700oY, enumC20320pd2, this);
                c19740oc.A0F = true;
                if (z) {
                }
                c19740oc.A0D(enumC20320pd2, this);
            }
        }
        C19700oY.A02(AbstractC19630oQ.A3P, c19700oY, jA06);
        c19700oY.A0A(AbstractC19630oQ.A5J, "exception");
        thA00 = A00(c19700oY, thread, th);
        try {
            C19700oY.A02(AbstractC19630oQ.A2m, c19700oY, SystemClock.uptimeMillis() - c0v3.A02);
            z = thA00 instanceof OutOfMemoryError;
        } catch (Throwable th3) {
            th = th3;
            AbstractC23000uN.A00().C3q("JavaDetect", th, null);
            c19700oY.A0A(AbstractC19630oQ.A6Z, th.getMessage());
            C19740oc c19740oc2 = this.A04;
            EnumC20320pd enumC20320pd3 = EnumC20320pd.CRITICAL_REPORT;
            c19740oc2.A0E(enumC20320pd3, this);
            c19740oc2.A08(c19700oY, enumC20320pd3, this);
            c19740oc2.A0E = true;
            if (!z) {
            }
            if (thA00 != null) {
            }
            EnumC20320pd enumC20320pd22 = EnumC20320pd.LARGE_REPORT;
            c19740oc2.A0E(enumC20320pd22, this);
            c19740oc2.A08(c19700oY, enumC20320pd22, this);
            c19740oc2.A0F = true;
            if (z) {
            }
            c19740oc2.A0D(enumC20320pd22, this);
        }
        C19740oc c19740oc22 = this.A04;
        EnumC20320pd enumC20320pd32 = EnumC20320pd.CRITICAL_REPORT;
        c19740oc22.A0E(enumC20320pd32, this);
        c19740oc22.A08(c19700oY, enumC20320pd32, this);
        c19740oc22.A0E = true;
        if (!z) {
            c19740oc22.A0D(enumC20320pd32, this);
        }
        if (thA00 != null) {
            c19700oY.A0A(AbstractC19630oQ.A6k, C0EL.A00(C0EL.A01(thA00), 20000));
        }
        EnumC20320pd enumC20320pd222 = EnumC20320pd.LARGE_REPORT;
        c19740oc22.A0E(enumC20320pd222, this);
        c19740oc22.A08(c19700oY, enumC20320pd222, this);
        c19740oc22.A0F = true;
        if (z) {
            c19740oc22.A0D(enumC20320pd32, this);
        }
        c19740oc22.A0D(enumC20320pd222, this);
    }

    public static Throwable A00(C19700oY c19700oY, Thread thread, Throwable th) {
        String strA01;
        PrintWriter printWriter;
        String strA0Z = "No stack trace";
        try {
            StringWriter stringWriter = C0EL.A01;
            synchronized (C0EL.class) {
                if (C0EL.A01 == null || (printWriter = C0EL.A00) == null) {
                    strA01 = C0EL.A01(th);
                } else {
                    th.printStackTrace(printWriter);
                    C0EL.A00.close();
                    strA01 = C0EL.A01.toString();
                    C0EL.A00 = null;
                    C0EL.A01 = null;
                }
            }
            if (strA01.length() >= 10 || !TextUtils.isEmpty(strA01.trim())) {
                strA0Z = C0EL.A00(strA01, 20000);
            } else {
                C18960nH.A0F("lacrima", "No stack trace");
            }
        } catch (Throwable th2) {
            strA0Z = AbstractC10760Rg.A0Z(th.toString(), ": truncated trace");
            AbstractC23000uN.A00().C3q("JavaDetectorStacktrace", th2, null);
        }
        c19700oY.A0A(AbstractC19630oQ.A6n, strA0Z);
        c19700oY.A0A(AbstractC19630oQ.A6p, AnonymousClass001.A0Y(th));
        c19700oY.A0A(AbstractC19630oQ.A6q, th.getMessage());
        c19700oY.A0A(AbstractC19630oQ.A6r, thread == null ? XplatRemoteAsset.UNKNOWN : String.valueOf(thread.getName()));
        while (th.getCause() != null) {
            th = th.getCause();
        }
        c19700oY.A0A(AbstractC19630oQ.A6i, AnonymousClass001.A0Y(th));
        c19700oY.A0A(AbstractC19630oQ.A6j, th.getMessage());
        return th;
    }

    public static void A01(InterfaceC13230bV interfaceC13230bV, C19740oc c19740oc, EnumC20320pd enumC20320pd) {
        InterfaceC21340rU interfaceC21340rUA06 = c19740oc.A06(C22690tn.class);
        if (interfaceC21340rUA06 != null) {
            c19740oc.A07(interfaceC13230bV, enumC20320pd, interfaceC21340rUA06);
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC19750od.A01(enumC20320pd, interfaceC13230bV.B1V(), mapA0w);
        AbstractC23000uN.A00().C3q("JavaCrashDetector.addExtraCollector", AnonymousClass001.A0T("Unable to add extra collector to JavaCrashDetector"), mapA0w);
        C18960nH.A0F("lacrima", "Cannot find registered detector");
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0G;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        AbstractC23000uN.A00().CaA("JavaCrashDetector");
        if (C17000jT.A01() != null) {
            C17000jT.A03(new InterfaceC17040jX() { // from class: X.0tl
                @Override // p000X.InterfaceC17040jX
                public void BR5(Thread thread, Throwable th) {
                    C22690tn c22690tn = this.A00;
                    C24750yX.A0G(th, 0);
                    c22690tn.A02(thread, th);
                }
            }, 100);
        } else {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0tm
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    C22690tn c22690tn = this.A00;
                    C24750yX.A0G(th, 0);
                    c22690tn.A02(thread, th);
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
        this.mOomReservation = new byte[65536];
    }

    public C22690tn(C19740oc c19740oc, InterfaceC22030sf interfaceC22030sf, InterfaceC22030sf interfaceC22030sf2, C0v3 c0v3, C24300xX c24300xX, int i, boolean z) {
        this.A06 = c0v3;
        this.A04 = c19740oc;
        this.A03 = z;
        this.A02 = i;
        this.A01 = c24300xX;
        this.A00 = interfaceC22030sf;
        this.A05 = interfaceC22030sf2;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
