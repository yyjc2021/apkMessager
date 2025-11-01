package p000X;

import java.util.logging.Level;

/* loaded from: classes10.dex */
public final class RWZ implements Runnable, InterfaceC55779RpF {
    public static final String __redex_internal_original_name = "BackgroundPoster";
    public C54054QnB A00;
    public QPP A01;
    public volatile boolean A02;

    @Override // p000X.InterfaceC55779RpF
    public void ARe(Object obj, C52823Pu2 c52823Pu2) {
        C53682QWp c53682QWpA00 = C53682QWp.A00(obj, c52823Pu2);
        synchronized (this) {
            this.A01.A01(c53682QWpA00);
            if (!this.A02) {
                this.A02 = true;
                this.A00.A04.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        QPP qpp;
        C53682QWp c53682QWpA00;
        while (true) {
            try {
                try {
                    qpp = this.A01;
                    synchronized (qpp) {
                        try {
                            if (qpp.A00 == null) {
                                qpp.wait(1000L);
                            }
                            c53682QWpA00 = qpp.A00();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException e) {
                    this.A00.A07.Bew(Level.WARNING, AbstractC10760Rg.A0Z(Thread.currentThread().getName(), " was interruppted"), e);
                }
                if (c53682QWpA00 == null) {
                    synchronized (this) {
                        try {
                            c53682QWpA00 = qpp.A00();
                            if (c53682QWpA00 == null) {
                                break;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                this.A00.A08(c53682QWpA00);
            } finally {
                this.A02 = false;
            }
        }
    }
}
