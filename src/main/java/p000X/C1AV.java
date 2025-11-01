package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1AV */
/* loaded from: classes2.dex */
public final class C1AV {
    public static final C28161Cw A02 = new C28161Cw(C1AV.class);
    public C1E8 A00;
    public boolean A01;

    public static void A00(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger loggerA00 = A02.A00();
            Level level = Level.SEVERE;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AnonymousClass000.A00(36));
            sbA0k.append(runnable);
            loggerA00.log(level, AnonymousClass001.A0Z(executor, " with executor ", sbA0k), (Throwable) e);
        }
    }

    public void A01() {
        synchronized (this) {
            if (this.A01) {
                return;
            }
            this.A01 = true;
            C1E8 c1e8 = this.A00;
            C1E8 c1e82 = null;
            this.A00 = null;
            while (c1e8 != null) {
                C1E8 c1e83 = c1e8.A00;
                c1e8.A00 = c1e82;
                c1e82 = c1e8;
                c1e8 = c1e83;
            }
            while (c1e82 != null) {
                A00(c1e82.A01, c1e82.A02);
                c1e82 = c1e82.A00;
            }
        }
    }

    public void A02(Runnable runnable, Executor executor) {
        if (runnable == null) {
            Preconditions.checkNotNull(runnable, "Runnable was null.");
        } else {
            if (executor != null) {
                synchronized (this) {
                    if (this.A01) {
                        A00(runnable, executor);
                        return;
                    } else {
                        this.A00 = new C1E8(this.A00, runnable, executor);
                        return;
                    }
                }
            }
            Preconditions.checkNotNull(executor, "Executor was null.");
        }
        throw C0RU.createAndThrow();
    }
}
