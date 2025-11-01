package p000X;

import java.io.IOException;
import java.lang.Thread;

/* renamed from: X.RWd */
/* loaded from: classes10.dex */
public final class C54995RWd implements Thread.UncaughtExceptionHandler {

    /* renamed from: $t */
    public final int f3206$t;
    public final Object A00;

    public C54995RWd(Object obj, int i) {
        this.f3206$t = i;
        this.A00 = obj;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        switch (this.f3206$t) {
            case 0:
                C54033Qme c54033Qme = (C54033Qme) this.A00;
                C24750yX.A0F(th);
                C54033Qme.A03(c54033Qme, th);
                break;
            case 1:
                RBW rbw = (RBW) this.A00;
                C24750yX.A0F(th);
                RBW.A0H(rbw, th);
                break;
            default:
                ((QK8) this.A00).A03.A00(new IOException("uncaughtException for backup", th));
                break;
        }
    }
}
