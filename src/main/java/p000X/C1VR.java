package p000X;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1VR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1VR extends C0RQ implements Function0 {
    public static final C1VR A00 = new C1VR();

    public C1VR() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: X.3ai
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "TunnelExecutor");
            }
        });
    }
}
