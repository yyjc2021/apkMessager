package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.2aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53822aW {
    public static final int A01;
    public static final int A02;
    public static final C53822aW A03 = new C53822aW();
    public final Executor A00 = new ExecutorC53832aX();

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        A01 = iAvailableProcessors + 1;
        A02 = (iAvailableProcessors * 2) + 1;
    }
}
