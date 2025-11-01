package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;

/* renamed from: X.6O2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6O2 extends Handler implements Runnable {
    public static final String __redex_internal_original_name = "Loader$LoadTask";
    public int A00;
    public IOException A01;
    public InterfaceC164417m8 A02;
    public Thread A03;
    public boolean A04;
    public final int A05;
    public final long A06;
    public final InterfaceC163397kO A07;
    public volatile boolean A08;
    public final /* synthetic */ C133166Nr A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6O2(Looper looper, InterfaceC164417m8 interfaceC164417m8, InterfaceC163397kO interfaceC163397kO, C133166Nr c133166Nr, int i, long j) {
        super(looper);
        this.A09 = c133166Nr;
        this.A07 = interfaceC163397kO;
        this.A02 = interfaceC164417m8;
        this.A05 = i;
        this.A06 = j;
    }

    public static void A00(C6O2 c6o2) {
        SystemClock.elapsedRealtime();
        InterfaceC164417m8 interfaceC164417m8 = c6o2.A02;
        if (interfaceC164417m8 != null) {
            interfaceC164417m8.CCg(c6o2.A07, c6o2.A00);
            c6o2.A01 = null;
            C133166Nr c133166Nr = c6o2.A09;
            InterfaceExecutorC165587oO interfaceExecutorC165587oO = c133166Nr.A02;
            C6O2 c6o22 = c133166Nr.A00;
            if (c6o22 != null) {
                interfaceExecutorC165587oO.execute(c6o22);
                return;
            }
            AbstractC116205dI.A01(c6o22);
        } else {
            AbstractC116205dI.A01(interfaceC164417m8);
        }
        throw C0RU.createAndThrow();
    }

    public void A01(boolean z) {
        this.A08 = z;
        this.A01 = null;
        if (hasMessages(1)) {
            this.A04 = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
                return;
            }
        } else {
            synchronized (this) {
                this.A04 = true;
                this.A07.AEA();
                Thread thread = this.A03;
                if (thread != null) {
                    thread.interrupt();
                }
            }
            if (!z) {
                return;
            }
        }
        this.A09.A00 = null;
        SystemClock.elapsedRealtime();
        InterfaceC164417m8 interfaceC164417m8 = this.A02;
        if (interfaceC164417m8 == null) {
            AbstractC116205dI.A01(interfaceC164417m8);
            throw C0RU.createAndThrow();
        }
        interfaceC164417m8.CC4(this.A07, true);
        this.A02 = null;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        if (this.A08) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i == 4) {
                throw ((Throwable) message.obj);
            }
            C133166Nr c133166Nr = this.A09;
            c133166Nr.A00 = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.A06;
            InterfaceC164417m8 interfaceC164417m8 = this.A02;
            if (interfaceC164417m8 == null) {
                AbstractC116205dI.A01(interfaceC164417m8);
            } else {
                if (this.A04) {
                    interfaceC164417m8.CC4(this.A07, false);
                    return;
                }
                if (i == 2) {
                    try {
                        interfaceC164417m8.CC6(this.A07, jElapsedRealtime, j);
                        return;
                    } catch (RuntimeException e) {
                        AbstractC116545dq.A05("LoadTask", "Unexpected exception handling load completed", e);
                        c133166Nr.A01 = new C52139Pcn(e);
                        return;
                    }
                }
                if (i != 3) {
                    return;
                }
                IOException iOException = (IOException) message.obj;
                this.A01 = iOException;
                int i2 = this.A00 + 1;
                this.A00 = i2;
                C133176Ns c133176NsCCE = interfaceC164417m8.CCE(this.A07, iOException, i2, jElapsedRealtime, j);
                int i3 = c133176NsCCE.A00;
                if (i3 == 3) {
                    c133166Nr.A01 = this.A01;
                    return;
                }
                if (i3 == 2) {
                    return;
                }
                if (i3 == 1) {
                    this.A00 = 1;
                }
                long jMin = c133176NsCCE.A01;
                if (jMin == -9223372036854775807L) {
                    jMin = Math.min((this.A00 - 1) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 5000);
                }
                if (c133166Nr.A00 == null) {
                    c133166Nr.A00 = this;
                    if (jMin > 0) {
                        sendEmptyMessageDelayed(1, jMin);
                        return;
                    }
                } else {
                    AbstractC116205dI.A06(false);
                }
            }
            throw C0RU.createAndThrow();
        }
        A00(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        try {
            synchronized (this) {
                try {
                    z = this.A04;
                    this.A03 = Thread.currentThread();
                } finally {
                }
            }
            if (!z) {
                InterfaceC163397kO interfaceC163397kO = this.A07;
                AbstractC115865ce.A01(AbstractC10760Rg.A0Z("load:", interfaceC163397kO.getClass().getSimpleName()));
                try {
                    interfaceC163397kO.Bds();
                    AbstractC115865ce.A00();
                } catch (Throwable th) {
                    AbstractC115865ce.A00();
                    throw th;
                }
            }
            synchronized (this) {
                try {
                    this.A03 = null;
                    Thread.interrupted();
                } finally {
                }
            }
            if (this.A08) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.A08) {
                return;
            }
            AbstractC93734aB.A1I(this, e, 3);
        } catch (Exception e2) {
            if (this.A08) {
                return;
            }
            AbstractC116545dq.A05("LoadTask", "Unexpected exception loading stream", e2);
            AbstractC93734aB.A1I(this, new C52139Pcn(e2), 3);
        } catch (OutOfMemoryError e3) {
            if (this.A08) {
                return;
            }
            AbstractC116545dq.A05("LoadTask", "OutOfMemory error loading stream", e3);
            AbstractC93734aB.A1I(this, new C52139Pcn(e3), 3);
        } catch (Error e4) {
            if (!this.A08) {
                AbstractC116545dq.A05("LoadTask", "Unexpected error loading stream", e4);
                AbstractC93734aB.A1I(this, e4, 4);
            }
            throw e4;
        }
    }
}
