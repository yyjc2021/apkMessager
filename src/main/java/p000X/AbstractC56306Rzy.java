package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.Rzy */
/* loaded from: classes11.dex */
public abstract class AbstractC56306Rzy {
    public static final S01 A03 = A00(new CallableC56307Rzz());
    public static final S01 A00 = A00(new S04());
    public static final S01 A01 = A00(new S09());
    public static final S01 A04 = S0E.A00;
    public static final S01 A02 = A00(new S0F());

    public static S01 A00(Callable callable) {
        try {
            S01 s01 = (S01) callable.call();
            if (s01 != null) {
                return s01;
            }
            throw AnonymousClass001.A0R("Scheduler Callable result can't be null");
        } catch (Throwable th) {
            Throwable th2 = TKI.A00;
            if ((th instanceof Error) || (th instanceof RuntimeException)) {
                throw th;
            }
            throw new RuntimeException(th);
        }
    }
}
