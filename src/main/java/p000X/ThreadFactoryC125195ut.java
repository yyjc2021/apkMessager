package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ThreadFactoryC125195ut implements ThreadFactory {
    public int A00;
    public final String A01;
    public final AtomicInteger A02 = new AtomicInteger(1);

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[PHI: r0
      0x0018: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:3:0x000d, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThreadFactoryC125195ut(int i, String str) {
        int i2 = 19;
        if (i <= 19) {
            i2 = -19;
            if (i >= -19) {
                this.A00 = i;
            } else {
                this.A00 = i2;
            }
        }
        this.A01 = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        return new Thread(new Runnable() { // from class: X.8Qu
            public static final String __redex_internal_original_name = "WebrtcCustomThread$newThread$wrapperRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC13400bm.A00(this.A00.A00, -388972228);
                runnable.run();
            }
        }, AbstractC10760Rg.A0P(this.A01, '-', this.A02.getAndIncrement()));
    }
}
