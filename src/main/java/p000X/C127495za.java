package p000X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127495za implements InterfaceC164137le {
    public static final long A0O;
    public static final long A0P;
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public int A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public List A0G;
    public boolean A0H;
    public InterfaceC19040nP A0I;
    public final InterfaceC164147lf A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final Handler A0M;
    public final InterfaceC19040nP A0N;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        A0O = timeUnit.toMillis(30L);
        A0P = timeUnit.toMillis(30L);
    }

    public C127495za(final Window window, InterfaceC164147lf interfaceC164147lf, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(interfaceC164147lf, 1);
        C24750yX.A0G(window, 2);
        this.A0J = interfaceC164147lf;
        this.A0D = 16666666L;
        this.A0B = 66666664L;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.A0M = handler;
        this.A04 = 1.0d;
        this.A0G = new ArrayList();
        final Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = new Window.OnFrameMetricsAvailableListener() { // from class: X.5zb
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                C24750yX.A0G(frameMetrics, 1);
                long metric = frameMetrics.getMetric(11) - frameMetrics.getMetric(10);
                if (metric > 0) {
                    C127495za c127495za = this.A00;
                    c127495za.A0F += TimeUnit.NANOSECONDS.toMillis(metric);
                    c127495za.A06 += Math.min(metric / c127495za.A0D, 1000.0d);
                }
                C127495za c127495za2 = this.A00;
                if (metric >= 33333333) {
                    c127495za2.A03 += Math.min(metric / 3.3333333E7d, 1000.0d);
                }
                long j = c127495za2.A0B;
                if (metric >= j) {
                    c127495za2.A02 += Math.min(metric / j, 1000.0d);
                }
                if (c127495za2.A0K) {
                    C127495za.A00(frameMetrics, c127495za2);
                }
                c127495za2.A07 += i;
            }
        };
        this.A0N = new InterfaceC19040nP(handler, onFrameMetricsAvailableListener, window) { // from class: X.5zc
            public boolean A00;
            public final Handler A01;
            public final Window.OnFrameMetricsAvailableListener A02;
            public final Window A03;

            {
                this.A01 = handler;
                this.A03 = window;
                this.A02 = onFrameMetricsAvailableListener;
            }

            @Override // p000X.InterfaceC19040nP
            public void disable() {
                if (this.A00) {
                    this.A00 = false;
                    this.A03.removeOnFrameMetricsAvailableListener(this.A02);
                }
            }

            @Override // p000X.InterfaceC19040nP
            public void enable() {
                if (this.A00) {
                    return;
                }
                this.A00 = true;
                this.A03.addOnFrameMetricsAvailableListener(this.A02, this.A01);
            }
        };
        this.A0L = z2;
        if (z2) {
            this.A04 = window.getContext().getResources().getDisplayMetrics().density;
        }
        this.A0K = Build.VERSION.SDK_INT < 31 ? false : z3;
        this.A0H = z;
        if (z) {
            Choreographer choreographer = Choreographer.getInstance();
            C24750yX.A0C(choreographer);
            this.A0I = new C58896Tec(choreographer, new C58895Teb(this));
        }
    }

    public static final void A00(FrameMetrics frameMetrics, C127495za c127495za) {
        long metric = frameMetrics.getMetric(12);
        if (metric > 0) {
            c127495za.A0A += metric;
            if (metric > 16666666) {
                c127495za.A0C += metric;
            }
        }
    }

    public static final void A01(C127495za c127495za) {
        c127495za.A0F = 0L;
        c127495za.A06 = 0.0d;
        c127495za.A03 = 0.0d;
        c127495za.A02 = 0.0d;
        c127495za.A07 = 0;
        c127495za.A0E = 0L;
        c127495za.A08 = 0L;
        if (c127495za.A0L) {
            c127495za.A05 = 0.0d;
        }
        if (c127495za.A0K) {
            c127495za.A0A = 0L;
            c127495za.A0C = 0L;
        }
        if (c127495za.A0H) {
            c127495za.A09 = 0L;
            c127495za.A01 = 0.0d;
            c127495za.A00 = 0.0d;
        }
    }

    @Override // p000X.InterfaceC164137le
    public void CS6(int i, int i2) {
        if (this.A0L) {
            this.A05 += Math.abs(i) + Math.abs(i2);
        }
    }

    @Override // p000X.InterfaceC164137le
    public void disable() {
        InterfaceC19040nP interfaceC19040nP;
        this.A08 = System.nanoTime();
        this.A0N.disable();
        if (this.A0H && (interfaceC19040nP = this.A0I) != null) {
            interfaceC19040nP.disable();
        }
        this.A0M.post(new Runnable() { // from class: X.5zf
            public static final String __redex_internal_original_name = "FrameMetricsFramePerformanceLogger$disable$2";

            /* JADX WARN: Removed duplicated region for block: B:32:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                double d;
                long millis;
                boolean z;
                InterfaceC164147lf interfaceC164147lf;
                C127545zg c127545zg;
                C127495za c127495za = this.A00;
                double d2 = c127495za.A0F;
                long j = C127495za.A0O;
                double d3 = j;
                long jMin = (long) Math.min(d2, d3);
                if (jMin < 0) {
                    jMin = 0;
                }
                double dMin = Math.min(c127495za.A06, 10000.0d);
                double dMin2 = Math.min(c127495za.A03, 10000.0d);
                double dMin3 = Math.min(c127495za.A02, 10000.0d);
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jMin2 = (long) Math.min(timeUnit.toMillis(c127495za.A08 - c127495za.A0E), C127495za.A0P);
                if (jMin2 < 0) {
                    jMin2 = 0;
                }
                boolean z2 = c127495za.A0L;
                if (z2) {
                    double d4 = c127495za.A04;
                    d = d4 != 0.0d ? c127495za.A05 / d4 : 0.0d;
                }
                if (c127495za.A0K) {
                    long j2 = c127495za.A0A;
                    if (j2 > 0) {
                        millis = timeUnit.toMillis(j2);
                        long millis2 = timeUnit.toMillis(c127495za.A0C);
                        if (millis > j) {
                            millis = j;
                        }
                        z = true;
                        if (millis2 <= j) {
                            j = millis2;
                        }
                    } else {
                        millis = 0;
                        z = false;
                        j = 0;
                    }
                }
                if (c127495za.A0H) {
                    long jMin3 = (long) Math.min(c127495za.A09, d3);
                    if (jMin3 < 0) {
                        jMin3 = 0;
                    }
                    double dMin4 = Math.min(c127495za.A01, 10000.0d);
                    double dMin5 = Math.min(c127495za.A00, 10000.0d);
                    interfaceC164147lf = c127495za.A0J;
                    c127545zg = new C127545zg(c127495za.A0G, dMin, dMin2, dMin3, d, dMin4, dMin5, c127495za.A07, jMin2, jMin, millis, j, jMin3, z2, z);
                } else {
                    interfaceC164147lf = c127495za.A0J;
                    c127545zg = new C127545zg(c127495za.A0G, dMin, dMin2, dMin3, d, c127495za.A07, jMin2, jMin, millis, j, z2, z);
                }
                interfaceC164147lf.CPQ(c127545zg);
                interfaceC164147lf.C0j();
                C127495za.A01(c127495za);
            }
        });
    }

    @Override // p000X.InterfaceC164137le
    public void enable() {
        InterfaceC19040nP interfaceC19040nP;
        A01(this);
        this.A0E = System.nanoTime();
        this.A0N.enable();
        this.A0J.C2n();
        if (!this.A0H || (interfaceC19040nP = this.A0I) == null) {
            return;
        }
        interfaceC19040nP.enable();
    }
}
