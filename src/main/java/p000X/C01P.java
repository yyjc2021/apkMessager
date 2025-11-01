package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.Choreographer;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.logger.MultiBufferLogger;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.01P */
/* loaded from: classes.dex */
public final class C01P extends AbstractC24870yj {
    public static final int A0C = ProvidersRegistry.A00.A02("frames");
    public final InterfaceC09610Ls A00;
    public final Runnable A01;
    public final AtomicBoolean A02;
    public final Context A03;
    public final Handler A04;
    public final Runnable A05;
    public final Runnable A06;
    public volatile double A07;
    public volatile int A08;
    public volatile long A09;
    public volatile long A0A;
    public volatile InterfaceC19040nP A0B;

    public C01P(Context context) {
        super(null, null);
        this.A06 = new Runnable() { // from class: X.01R
            public static final String __redex_internal_original_name = "FramesProvider$1";

            public C01R() {
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC19040nP interfaceC19040nP;
                C01P c01p = this.A00;
                int i = C01P.A0C;
                if (c01p.A0B == null) {
                    c01p.A0B = new C19070nS(Choreographer.getInstance(), c01p.A00);
                }
                if (!c01p.A02.get() || c01p.A0A == -1 || (interfaceC19040nP = c01p.A0B) == null) {
                    return;
                }
                interfaceC19040nP.enable();
            }
        };
        this.A05 = new Runnable() { // from class: X.01S
            public static final String __redex_internal_original_name = "FramesProvider$2";

            public C01S() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C01P.A01(this.A00);
            }
        };
        this.A01 = new Runnable() { // from class: X.01T
            public static final String __redex_internal_original_name = "FramesProvider$3";

            public C01T() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C01P c01p = this.A00;
                int i = C01P.A0C;
                long j = c01p.A0A;
                if (!c01p.A02.get() || j == -1) {
                    return;
                }
                c01p.A02("ScrollPerf.FrameEnded");
            }
        };
        this.A02 = new AtomicBoolean(false);
        this.A0A = -1L;
        this.A0B = null;
        this.A08 = 0;
        this.A07 = 0.0d;
        this.A09 = 0L;
        this.A03 = context;
        this.A04 = new Handler(Looper.getMainLooper());
        this.A00 = new InterfaceC09610Ls() { // from class: X.01U
            public C01U() {
            }

            @Override // p000X.InterfaceC09610Ls
            public void C6z(long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                if (j > 0) {
                    C01P c01p = this.A00;
                    int i = C01P.A0C;
                    if (!c01p.A02.get() || c01p.A0A == -1) {
                        return;
                    }
                    C19030nO c19030nO = C19030nO.A04;
                    if (c19030nO == null) {
                        c19030nO = new C19030nO();
                        C19030nO.A04 = c19030nO;
                    }
                    c19030nO.A01(c01p.A01);
                    long jMax = Math.max(1L, j);
                    long jRound = Math.round((jMax * 1.0d) / c01p.A0A) - 1;
                    c01p.A08 = (int) (c01p.A08 + jRound);
                    double d = jRound;
                    if (d >= 4.0d) {
                        c01p.A07 += d / 4.0d;
                    }
                    c01p.A09 += jMax;
                    if (jRound >= 1) {
                        c01p.getLogger().writeStandardEntry(6, 44, 0L, 0, 8126498, 0, jRound);
                        c01p.A02("ScrollPerf.FrameDropped");
                        if (d >= 4.0d) {
                            c01p.A02("ScrollPerf.LargeFrameDropped");
                        }
                    }
                    c01p.A02("ScrollPerf.FrameStarted");
                }
            }
        };
    }

    static {
        TimeUnit.NANOSECONDS.convert(1L, TimeUnit.MILLISECONDS);
    }

    public static void A01(C01P c01p) {
        InterfaceC19040nP interfaceC19040nP = c01p.A0B;
        if (interfaceC19040nP != null) {
            c01p.A00(8126532, c01p.A0A);
            c01p.A00(8126533, c01p.A08);
            c01p.A00(8126534, c01p.A09);
            String strValueOf = String.valueOf(c01p.A07);
            MultiBufferLogger logger = c01p.getLogger();
            logger.writeBytesEntry(0, 57, logger.writeBytesEntry(0, 56, logger.writeStandardEntry(6, 52, 0L, 0, 8126535, 0, 0L), "4_frame_drop_uncapped"), strValueOf);
            interfaceC19040nP.disable();
        }
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A0C;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (this.A02.get()) {
            return A0C;
        }
        return 0;
    }

    @Override // p000X.AbstractC24870yj
    public boolean requiresSynchronousCallbacks() {
        return true;
    }

    private void A00(int i, long j) {
        getLogger().writeStandardEntry(6, 52, 0L, 0, i, 0, j);
    }

    public void A02(String str) {
        MultiBufferLogger logger = getLogger();
        logger.writeBytesEntry(1, 83, logger.writeStandardEntry(6, 21, 0L, 0, 0, 0, 0L), str);
        logger.writeStandardEntry(6, 22, 0L, 0, 0, 0, 0L);
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int i;
        int iA03 = C0DX.A03(365365400);
        InterfaceC19040nP interfaceC19040nP = this.A0B;
        if (this.A02.getAndSet(false)) {
            if (interfaceC19040nP == null) {
                this.A04.post(this.A05);
            } else {
                A01(this);
            }
            i = 793906493;
        } else {
            i = -536166528;
        }
        C0DX.A09(i, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        InterfaceC19040nP interfaceC19040nP;
        int i;
        int iA03 = C0DX.A03(2007067407);
        AtomicBoolean atomicBoolean = this.A02;
        if (atomicBoolean.getAndSet(true)) {
            i = 923728031;
        } else {
            if (this.A0A == -1) {
                C19090nU c19090nU = C19090nU.A01;
                if (c19090nU == null) {
                    c19090nU = new C19090nU();
                    C19090nU.A01 = c19090nU;
                }
                this.A0A = c19090nU.A00(this.A03);
            }
            if (this.A0B != null) {
                if (atomicBoolean.get() && this.A0A != -1 && (interfaceC19040nP = this.A0B) != null) {
                    interfaceC19040nP.enable();
                }
                i = 1410611369;
            } else if (Process.myTid() == Process.myPid()) {
                if (this.A0B == null) {
                    this.A0B = new C19070nS(Choreographer.getInstance(), this.A00);
                }
                if (atomicBoolean.get()) {
                    interfaceC19040nP.enable();
                }
                i = 1410611369;
            } else {
                this.A04.post(this.A06);
                i = 1410611369;
            }
        }
        C0DX.A09(i, iA03);
    }
}
