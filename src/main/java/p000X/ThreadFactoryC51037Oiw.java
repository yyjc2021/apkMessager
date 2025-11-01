package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.Oiw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ThreadFactoryC51037Oiw implements ThreadFactory {

    /* renamed from: $t */
    public final int f3077$t;
    public final String A00;

    @NeverInline
    public ThreadFactoryC51037Oiw(String str, int i) {
        this.f3077$t = i;
        if (i != 0) {
            this.A00 = str;
        } else {
            this.A00 = str;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread;
        int i;
        switch (this.f3077$t) {
            case 0:
                thread = new Thread(runnable, this.A00);
                i = 10;
                break;
            case 1:
                thread = new Thread(runnable, this.A00);
                i = 3;
                break;
            default:
                return new C6O6(runnable, this.A00, Integer.MIN_VALUE);
        }
        thread.setPriority(i);
        return thread;
    }
}
