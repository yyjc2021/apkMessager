package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.41S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C41S implements C4Z4 {
    public C4Z3 A00;
    public final Object A01 = new Object();
    public final Executor A02;

    public C41S(C4Z3 c4z3, Executor executor) {
        this.A02 = executor;
        this.A00 = c4z3;
    }

    @Override // p000X.C4Z4
    public final void DO4(AnonymousClass416 anonymousClass416) {
        if (anonymousClass416.A05) {
            synchronized (this.A01) {
            }
            this.A02.execute(new Runnable() { // from class: X.4Xl
                public static final String __redex_internal_original_name = "zzg";

                @Override // java.lang.Runnable
                public final void run() {
                    C41S c41s = this.A00;
                    synchronized (c41s.A01) {
                        c41s.A00.BtE();
                    }
                }
            });
        }
    }
}
