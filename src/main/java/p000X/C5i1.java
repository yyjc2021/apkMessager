package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.5i1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5i1 implements C4Z4 {
    public InterfaceC163287kC A00;
    public final Object A01 = new Object();
    public final Executor A02;

    public C5i1(InterfaceC163287kC interfaceC163287kC, Executor executor) {
        this.A02 = executor;
        this.A00 = interfaceC163287kC;
    }

    @Override // p000X.C4Z4
    public final void DO4(final AnonymousClass416 anonymousClass416) {
        if (anonymousClass416.A0F()) {
            synchronized (this.A01) {
            }
            this.A02.execute(new Runnable() { // from class: X.5i2
                public static final String __redex_internal_original_name = "zzm";

                @Override // java.lang.Runnable
                public final void run() {
                    C5i1 c5i1 = this.A00;
                    synchronized (c5i1.A01) {
                        c5i1.A00.onSuccess(anonymousClass416.A05());
                    }
                }
            });
        }
    }
}
