package p000X;

import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Riq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C55496Riq extends C5MT {
    public static C55496Riq A03;
    public static final long A04;
    public static final long A05;
    public long A00;
    public C55496Riq A01;
    public boolean A02;

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        A04 = millis;
        A05 = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006f A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0019, B:12:0x001d, B:13:0x002c, B:16:0x0036, B:23:0x004d, B:25:0x0053, B:26:0x0059, B:28:0x005d, B:30:0x0064, B:31:0x0067, B:33:0x006f, B:24:0x004f, B:21:0x0047, B:22:0x004c), top: B:41:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07() {
        long jA00;
        C55496Riq c55496Riq;
        C55496Riq c55496Riq2;
        if (this.A02) {
            throw AnonymousClass001.A0P("Unbalanced enter/exit");
        }
        long jMin = super.A00;
        boolean zA06 = A06();
        if (jMin != 0 || zA06) {
            this.A02 = true;
            synchronized (C55496Riq.class) {
                if (A03 == null) {
                    A03 = new C55496Riq();
                    new C55191RcD().start();
                }
                long jNanoTime = System.nanoTime();
                if (jMin == 0 || !zA06) {
                    if (jMin == 0) {
                        if (!zA06) {
                            throw new AssertionError();
                        }
                        jA00 = A00();
                    }
                    this.A00 = jA00;
                    long j = jA00 - jNanoTime;
                    c55496Riq = A03;
                    while (true) {
                        c55496Riq2 = c55496Riq.A01;
                        if (c55496Riq2 == null || j < c55496Riq2.A00 - jNanoTime) {
                            break;
                        } else {
                            c55496Riq = c55496Riq.A01;
                        }
                    }
                    this.A01 = c55496Riq.A01;
                    c55496Riq.A01 = this;
                    if (c55496Riq == c55496Riq) {
                        C55496Riq.class.notify();
                    }
                } else {
                    jMin = Math.min(jMin, A00() - jNanoTime);
                }
                jA00 = jMin + jNanoTime;
                this.A00 = jA00;
                long j2 = jA00 - jNanoTime;
                c55496Riq = A03;
                while (true) {
                    c55496Riq2 = c55496Riq.A01;
                    if (c55496Riq2 == null) {
                        break;
                    }
                    break;
                    break;
                    c55496Riq = c55496Riq.A01;
                }
                this.A01 = c55496Riq.A01;
                c55496Riq.A01 = this;
                if (c55496Riq == c55496Riq) {
                }
            }
        }
    }

    public final void A08() throws SocketTimeoutException {
        if (A09()) {
            throw new SocketTimeoutException("timeout");
        }
    }

    public final boolean A09() {
        if (!this.A02) {
            return false;
        }
        this.A02 = false;
        synchronized (C55496Riq.class) {
            C55496Riq c55496Riq = A03;
            while (c55496Riq != null) {
                C55496Riq c55496Riq2 = c55496Riq.A01;
                if (c55496Riq2 == this) {
                    c55496Riq.A01 = this.A01;
                    this.A01 = null;
                    return false;
                }
                c55496Riq = c55496Riq2;
            }
            return true;
        }
    }
}
