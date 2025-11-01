package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.19q */
/* loaded from: classes2.dex */
public final class C19q implements ThreadFactory {
    public final int A00;
    public final String A01;
    public final AtomicInteger A02;

    public C19q(String str, int i) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = i;
        this.A02 = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.A01;
        C1CE c1ce = C1CE.$redex_init_class;
        C1CF c1cf = new Runnable() { // from class: X.1CF
            public static final String __redex_internal_original_name = "NamedThreadFactory$newThread$wrapperRunnable$1";
            public final /* synthetic */ Runnable A01;

            public C1CF(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC24410xi.A00();
                try {
                    AbstractC13400bm.A00(this.A00.A00, -398888975);
                } catch (Throwable unused) {
                }
                Runnable runnable2 = runnable;
                if (runnable2 == null) {
                    throw AnonymousClass001.A0O();
                }
                runnable2.run();
            }
        };
        String strA0V = AbstractC10760Rg.A0V(str, this.A02.getAndIncrement());
        C24750yX.A0G(strA0V, 2);
        return new C1CG(c1cf, strA0V);
    }
}
