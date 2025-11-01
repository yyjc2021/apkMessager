package p000X;

import android.app.ActivityManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.2DE */
/* loaded from: classes2.dex */
public final class C2DE implements InterfaceC90384Js {
    public final ActivityManager A00;
    public final C46T A01;
    public final C2DF A03;
    public final InterfaceC90164Io A02 = C1CO.A08();
    public final C0M4 A04 = new C271818c(32962);

    public C2DE() {
        C2DG c2dg;
        C46T c71563Qr;
        C46T c46t;
        Callable c2dh;
        final ActivityManager activityManager = (ActivityManager) C28231Dh.A01(AbstractC272018e.A00(), 131196);
        this.A00 = activityManager;
        this.A03 = new C2DF(activityManager);
        C24750yX.A0G(activityManager, 1);
        Iterator<E> it = C2DG.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                c2dg = C2DG.A03;
                break;
            } else {
                c2dg = (C2DG) it.next();
                if (c2dg.ordinal() == 0) {
                    break;
                }
            }
        }
        int iOrdinal = c2dg.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                Runtime runtime = Runtime.getRuntime();
                C24750yX.A0C(runtime);
                c2dh = new Callable(runtime) { // from class: X.2DH
                    public final Runtime A00;

                    public C2DH(Runtime runtime2) {
                        this.A00 = runtime2;
                    }

                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        Runtime runtime2 = this.A00;
                        long jMaxMemory = runtime2.maxMemory();
                        long jFreeMemory = runtime2.totalMemory() - runtime2.freeMemory();
                        Double dValueOf = Double.valueOf(-1.0d);
                        if (jMaxMemory <= 0 || jMaxMemory == Long.MAX_VALUE || jFreeMemory <= 0 || jFreeMemory == Long.MAX_VALUE) {
                            return dValueOf;
                        }
                        double d = jFreeMemory / jMaxMemory;
                        return d < 1.0d ? Double.valueOf(d) : dValueOf;
                    }
                };
            } else if (iOrdinal != 3) {
                Runtime runtime2 = Runtime.getRuntime();
                C24750yX.A0C(runtime2);
                C2DH c2dh2 = new Callable(runtime2) { // from class: X.2DH
                    public final Runtime A00;

                    public C2DH(Runtime runtime22) {
                        this.A00 = runtime22;
                    }

                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        Runtime runtime22 = this.A00;
                        long jMaxMemory = runtime22.maxMemory();
                        long jFreeMemory = runtime22.totalMemory() - runtime22.freeMemory();
                        Double dValueOf = Double.valueOf(-1.0d);
                        if (jMaxMemory <= 0 || jMaxMemory == Long.MAX_VALUE || jFreeMemory <= 0 || jFreeMemory == Long.MAX_VALUE) {
                            return dValueOf;
                        }
                        double d = jFreeMemory / jMaxMemory;
                        return d < 1.0d ? Double.valueOf(d) : dValueOf;
                    }
                };
                if (iOrdinal == 4) {
                    C2DI c2di = new C46T(c2dh2) { // from class: X.2DI
                        public final double A00;
                        public final double A01;
                        public final double A02;
                        public final double A03;
                        public final Callable A04;
                        public final boolean A05;

                        /* JADX WARN: Removed duplicated region for block: B:60:0x0060  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public C2DI(Callable c2dh22) {
                            boolean z;
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            this.A04 = c2dh22;
                            C28471Ev c28471Ev = C2DJ.A02;
                            C1DO c1do = C1DO.A09;
                            double dAkW = interfaceC90164IoA08.AkW(c28471Ev, c1do, 0.7d);
                            this.A02 = dAkW;
                            double dAkW2 = interfaceC90164IoA08.AkW(C2DJ.A00, c1do, 0.8d);
                            this.A00 = dAkW2;
                            double dAkW3 = interfaceC90164IoA08.AkW(C2DJ.A03, c1do, 0.75d);
                            this.A03 = dAkW3;
                            double dAkW4 = interfaceC90164IoA08.AkW(C2DJ.A01, c1do, 0.5d);
                            this.A01 = dAkW4;
                            if (dAkW <= 0.0d || dAkW > 1.0d || dAkW2 <= 0.0d || dAkW2 > 1.0d || dAkW3 <= 0.0d || dAkW3 > 2.0d || dAkW4 <= 0.0d) {
                                z = true;
                            } else {
                                z = false;
                                if (dAkW4 > 2.0d) {
                                }
                            }
                            this.A05 = z;
                        }

                        @Override // p000X.C46T
                        public long AeQ() {
                            return C46T.A00;
                        }

                        @Override // p000X.C46T
                        public double B1F() {
                            Double d;
                            if (this.A05) {
                                return 1.0d;
                            }
                            try {
                                d = (Double) this.A04.call();
                            } catch (Exception unused) {
                            }
                            if (d == null) {
                                C0CO.A02(d);
                                throw C0RU.createAndThrow();
                            }
                            double dDoubleValue = d.doubleValue();
                            if (this.A02 < dDoubleValue && dDoubleValue <= this.A00) {
                                return this.A03;
                            }
                            if (this.A00 < dDoubleValue && dDoubleValue < 1.0d) {
                                return this.A01;
                            }
                            return 1.0d;
                        }
                    };
                    final Callable callable = new Callable(activityManager) { // from class: X.3ac
                        public final long A00;

                        {
                            long jA00 = A00(activityManager);
                            this.A00 = (jA00 <= 0 || jA00 == Long.MAX_VALUE) ? -1L : jA00;
                        }

                        public static final long A00(ActivityManager activityManager2) {
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager2.getMemoryInfo(memoryInfo);
                            return memoryInfo.totalMem;
                        }

                        @Override // java.util.concurrent.Callable
                        public /* bridge */ /* synthetic */ Object call() {
                            long j = this.A00;
                            Double dValueOf = Double.valueOf(-1.0d);
                            if (j == -1) {
                                return dValueOf;
                            }
                            long[] jArr = new long[8];
                            AbstractC17930lJ.A02(AnonymousClass000.A00(90), jArr, C03Q.A00);
                            long j2 = jArr[3];
                            if (j2 <= 0 || j2 == Long.MAX_VALUE) {
                                return dValueOf;
                            }
                            double d = (j2 * 1024.0d) / j;
                            return d < 1.0d ? Double.valueOf(d) : dValueOf;
                        }
                    };
                    final List listAsList = Arrays.asList(Arrays.copyOf(new C46T[]{c2di, new C46T(callable) { // from class: X.3Qs
                        public final Callable A00;

                        {
                            this.A00 = callable;
                        }

                        @Override // p000X.C46T
                        public long AeQ() {
                            return 300000L;
                        }

                        @Override // p000X.C46T
                        public double B1F() throws Exception {
                            try {
                                Object objCall = this.A00.call();
                                if (objCall == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                ((Number) objCall).doubleValue();
                                return 1.0d;
                            } catch (Exception unused) {
                                return 1.0d;
                            }
                        }
                    }}, 2));
                    C24750yX.A0C(listAsList);
                    c46t = new C46T(listAsList) { // from class: X.3Qt
                        public final double A00;
                        public final long A01;
                        public final List A02;

                        {
                            this.A02 = listAsList;
                            if (listAsList.isEmpty()) {
                                throw AnonymousClass001.A0L("cacheMultipliers must not be empty");
                            }
                            Iterator it2 = listAsList.iterator();
                            if (!it2.hasNext()) {
                                throw AnonymousClass001.A14();
                            }
                            long jAeQ = ((C46T) it2.next()).AeQ();
                            while (it2.hasNext()) {
                                long jAeQ2 = ((C46T) it2.next()).AeQ();
                                if (jAeQ > jAeQ2) {
                                    jAeQ = jAeQ2;
                                }
                            }
                            this.A01 = jAeQ;
                            Iterator it3 = this.A02.iterator();
                            if (!it3.hasNext()) {
                                throw AnonymousClass001.A14();
                            }
                            double dB1F = ((C46T) it3.next()).B1F();
                            while (it3.hasNext()) {
                                dB1F = Math.min(dB1F, ((C46T) it3.next()).B1F());
                            }
                            this.A00 = dB1F;
                        }

                        @Override // p000X.C46T
                        public long AeQ() {
                            return this.A01;
                        }

                        @Override // p000X.C46T
                        public double B1F() {
                            return this.A00;
                        }
                    };
                    this.A01 = c46t;
                }
                c71563Qr = new C46T(c2dh22) { // from class: X.2DI
                    public final double A00;
                    public final double A01;
                    public final double A02;
                    public final double A03;
                    public final Callable A04;
                    public final boolean A05;

                    /* JADX WARN: Removed duplicated region for block: B:60:0x0060  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C2DI(Callable c2dh22) {
                        boolean z;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        this.A04 = c2dh22;
                        C28471Ev c28471Ev = C2DJ.A02;
                        C1DO c1do = C1DO.A09;
                        double dAkW = interfaceC90164IoA08.AkW(c28471Ev, c1do, 0.7d);
                        this.A02 = dAkW;
                        double dAkW2 = interfaceC90164IoA08.AkW(C2DJ.A00, c1do, 0.8d);
                        this.A00 = dAkW2;
                        double dAkW3 = interfaceC90164IoA08.AkW(C2DJ.A03, c1do, 0.75d);
                        this.A03 = dAkW3;
                        double dAkW4 = interfaceC90164IoA08.AkW(C2DJ.A01, c1do, 0.5d);
                        this.A01 = dAkW4;
                        if (dAkW <= 0.0d || dAkW > 1.0d || dAkW2 <= 0.0d || dAkW2 > 1.0d || dAkW3 <= 0.0d || dAkW3 > 2.0d || dAkW4 <= 0.0d) {
                            z = true;
                        } else {
                            z = false;
                            if (dAkW4 > 2.0d) {
                            }
                        }
                        this.A05 = z;
                    }

                    @Override // p000X.C46T
                    public long AeQ() {
                        return C46T.A00;
                    }

                    @Override // p000X.C46T
                    public double B1F() {
                        Double d;
                        if (this.A05) {
                            return 1.0d;
                        }
                        try {
                            d = (Double) this.A04.call();
                        } catch (Exception unused) {
                        }
                        if (d == null) {
                            C0CO.A02(d);
                            throw C0RU.createAndThrow();
                        }
                        double dDoubleValue = d.doubleValue();
                        if (this.A02 < dDoubleValue && dDoubleValue <= this.A00) {
                            return this.A03;
                        }
                        if (this.A00 < dDoubleValue && dDoubleValue < 1.0d) {
                            return this.A01;
                        }
                        return 1.0d;
                    }
                };
            } else {
                c2dh = new Callable(activityManager) { // from class: X.3ac
                    public final long A00;

                    {
                        long jA00 = A00(activityManager);
                        this.A00 = (jA00 <= 0 || jA00 == Long.MAX_VALUE) ? -1L : jA00;
                    }

                    public static final long A00(ActivityManager activityManager2) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager2.getMemoryInfo(memoryInfo);
                        return memoryInfo.totalMem;
                    }

                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        long j = this.A00;
                        Double dValueOf = Double.valueOf(-1.0d);
                        if (j == -1) {
                            return dValueOf;
                        }
                        long[] jArr = new long[8];
                        AbstractC17930lJ.A02(AnonymousClass000.A00(90), jArr, C03Q.A00);
                        long j2 = jArr[3];
                        if (j2 <= 0 || j2 == Long.MAX_VALUE) {
                            return dValueOf;
                        }
                        double d = (j2 * 1024.0d) / j;
                        return d < 1.0d ? Double.valueOf(d) : dValueOf;
                    }
                };
            }
            final Callable callable2 = c2dh;
            c71563Qr = new C46T(callable2) { // from class: X.3Qs
                public final Callable A00;

                {
                    this.A00 = callable2;
                }

                @Override // p000X.C46T
                public long AeQ() {
                    return 300000L;
                }

                @Override // p000X.C46T
                public double B1F() throws Exception {
                    try {
                        Object objCall = this.A00.call();
                        if (objCall == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ((Number) objCall).doubleValue();
                        return 1.0d;
                    } catch (Exception unused) {
                        return 1.0d;
                    }
                }
            };
        } else {
            c71563Qr = new C71563Qr();
        }
        c46t = c71563Qr;
        this.A01 = c46t;
    }

    @Override // p000X.InterfaceC90384Js
    /* renamed from: A00 */
    public C2DR get() {
        int iB1F;
        C46T c46t;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A02;
        if (mobileConfigUnsafeContext.Ac4(36313592005860783L)) {
            return ((C114525Zv) this.A04.get()).get();
        }
        C2DF c2df = this.A03;
        C2DR c2dr = new C2DR(C2DF.A01, C2DF.A00(c2df), 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        if (mobileConfigUnsafeContext.Ac4(36312621343249765L)) {
            try {
                this.A00.getMemoryInfo(new ActivityManager.MemoryInfo());
                iB1F = (int) (r1.totalMem * 0.01d);
                int i = c2dr.A02;
                if (iB1F > i) {
                    iB1F = i;
                }
                c46t = this.A01;
            } catch (NullPointerException unused) {
                return c2dr;
            }
        } else {
            int iA00 = C2DF.A00(c2df);
            double dAkK = mobileConfigUnsafeContext.AkK(37155113538158675L, 1.0d);
            c46t = this.A01;
            iB1F = (int) (iA00 * dAkK * c46t.B1F());
        }
        return new C2DR(c46t.AeQ(), iB1F, 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
