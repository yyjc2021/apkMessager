package p000X;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.Executors;

/* renamed from: X.6Nr */
/* loaded from: classes4.dex */
public final class C133166Nr implements InterfaceC55611RlY {
    public static final C133176Ns A03 = new C133176Ns(2, -9223372036854775807L);
    public static final C133176Ns A04 = new C133176Ns(3, -9223372036854775807L);
    public C6O2 A00;
    public IOException A01;
    public final InterfaceExecutorC165587oO A02;

    public C133166Nr(String str) {
        this(new C133156Nq(new C50939OhL(2), Executors.newSingleThreadExecutor(new ThreadFactoryC51032Oiq(AbstractC10760Rg.A0Z("ExoPlayer:Loader:", str), 0))));
    }

    public void A00() {
        C6O2 c6o2 = this.A00;
        AbstractC116205dI.A02(c6o2);
        c6o2.A01(false);
    }

    public void A01(InterfaceC164417m8 interfaceC164417m8, InterfaceC163397kO interfaceC163397kO, int i) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.A01 = null;
            C6O2 c6o2 = new C6O2(looperMyLooper, interfaceC164417m8, interfaceC163397kO, this, i, SystemClock.elapsedRealtime());
            C133166Nr c133166Nr = c6o2.A09;
            if (c133166Nr.A00 == null) {
                c133166Nr.A00 = c6o2;
                C6O2.A00(c6o2);
                return;
            }
            AbstractC116205dI.A06(false);
        } else {
            AbstractC116205dI.A02(looperMyLooper);
        }
        throw C0RU.createAndThrow();
    }

    public void A02(final InterfaceC161817hj interfaceC161817hj) {
        C6O2 c6o2 = this.A00;
        if (c6o2 != null) {
            c6o2.A01(true);
        }
        if (interfaceC161817hj != null) {
            this.A02.execute(new Runnable(interfaceC161817hj) { // from class: X.6Pu
                public static final String __redex_internal_original_name = "Loader$ReleaseTask";
                public final InterfaceC161817hj A00;

                {
                    this.A00 = interfaceC161817hj;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.A00.CD0();
                }
            });
        }
        C133156Nq c133156Nq = (C133156Nq) this.A02;
        c133156Nq.A00.accept(c133156Nq.A01);
    }

    @Override // p000X.InterfaceC55611RlY
    public void Bji() {
        IOException iOException = this.A01;
        if (iOException != null) {
            throw iOException;
        }
        C6O2 c6o2 = this.A00;
        if (c6o2 != null) {
            int i = c6o2.A05;
            IOException iOException2 = c6o2.A01;
            if (iOException2 != null && c6o2.A00 > i) {
                throw iOException2;
            }
        }
    }

    public C133166Nr(InterfaceExecutorC165587oO interfaceExecutorC165587oO) {
        this.A02 = interfaceExecutorC165587oO;
    }
}
