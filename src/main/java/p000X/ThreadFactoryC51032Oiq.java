package p000X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.Oiq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ThreadFactoryC51032Oiq implements ThreadFactory {

    /* renamed from: $t */
    public final int f3076$t;
    public final String A00;

    public ThreadFactoryC51032Oiq(String str, int i) {
        this.f3076$t = i;
        this.A00 = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.A00);
    }
}
