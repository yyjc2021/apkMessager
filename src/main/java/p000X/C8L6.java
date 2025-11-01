package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8L6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8L6 {
    public static ThreadPoolExecutor A00 = A00();
    public static final ThreadPoolExecutor A04 = A00();
    public static final HashSet A02 = new HashSet();
    public static final HashSet A03 = new HashSet();
    public static final Handler A01 = new Handler(Looper.getMainLooper());

    /* JADX WARN: Type inference failed for: r0v1, types: [X.8L7] */
    public static synchronized C8L7 A00() {
        final TimeUnit timeUnit;
        final LinkedBlockingQueue linkedBlockingQueue;
        timeUnit = TimeUnit.MILLISECONDS;
        linkedBlockingQueue = new LinkedBlockingQueue();
        return new ThreadPoolExecutor(linkedBlockingQueue, timeUnit) { // from class: X.8L7
            @Override // java.util.concurrent.ThreadPoolExecutor
            public void finalize() {
                int iA03 = C0DX.A03(494881383);
                super.finalize();
                shutdown();
                C0DX.A09(1243706552, iA03);
            }
        };
    }

    public static synchronized void A01(final InterfaceC22097Aff interfaceC22097Aff, final FutureTask futureTask) {
        Runnable runnable = new Runnable() { // from class: X.8L8
            public static final String __redex_internal_original_name = "ThreadUtil$1";

            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:37:0x0073
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r5 = this;
                    java.util.concurrent.FutureTask r4 = r2     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    java.lang.Object r3 = r4.get()     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    X.Aff r2 = r1     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    java.util.concurrent.ThreadPoolExecutor r0 = p000X.C8L6.A04     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    if (r2 == 0) goto L20
                    boolean r0 = r2 instanceof p000X.InterfaceC22302AjP     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    if (r0 == 0) goto L16
                    r0 = r2
                    X.AjP r0 = (p000X.InterfaceC22302AjP) r0     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    r0.CYP()     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                L16:
                    X.990 r1 = new X.990     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    r1.<init>()     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    android.os.Handler r0 = p000X.C8L6.A01     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                    r0.post(r1)     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L61 java.util.concurrent.CancellationException -> L76
                L20:
                    java.lang.Class<X.8L6> r1 = p000X.C8L6.class
                    monitor-enter(r1)
                    java.util.HashSet r0 = p000X.C8L6.A02     // Catch: java.lang.Throwable -> L2f
                    r0.remove(r4)     // Catch: java.lang.Throwable -> L2f
                    java.util.HashSet r0 = p000X.C8L6.A03     // Catch: java.lang.Throwable -> L2f
                    r0.remove(r5)     // Catch: java.lang.Throwable -> L2f
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
                    return
                L2f:
                    r3 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
                    throw r3
                L32:
                    r3 = move-exception
                    X.Aff r2 = r1     // Catch: java.lang.Throwable -> L61
                    java.util.concurrent.ThreadPoolExecutor r0 = p000X.C8L6.A04     // Catch: java.lang.Throwable -> L61
                    if (r2 == 0) goto L4d
                    boolean r0 = r2 instanceof p000X.InterfaceC22302AjP     // Catch: java.lang.Throwable -> L61
                    if (r0 == 0) goto L43
                    r0 = r2
                    X.AjP r0 = (p000X.InterfaceC22302AjP) r0     // Catch: java.lang.Throwable -> L61
                    r0.C3r(r3)     // Catch: java.lang.Throwable -> L61
                L43:
                    X.ARZ r1 = new X.ARZ     // Catch: java.lang.Throwable -> L61
                    r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L61
                    android.os.Handler r0 = p000X.C8L6.A01     // Catch: java.lang.Throwable -> L61
                    r0.post(r1)     // Catch: java.lang.Throwable -> L61
                L4d:
                    java.lang.Class<X.8L6> r2 = p000X.C8L6.class
                    monitor-enter(r2)
                    java.util.HashSet r1 = p000X.C8L6.A02     // Catch: java.lang.Throwable -> L5e
                    java.util.concurrent.FutureTask r0 = r2     // Catch: java.lang.Throwable -> L5e
                    r1.remove(r0)     // Catch: java.lang.Throwable -> L5e
                    java.util.HashSet r0 = p000X.C8L6.A03     // Catch: java.lang.Throwable -> L5e
                    r0.remove(r5)     // Catch: java.lang.Throwable -> L5e
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
                    return
                L5e:
                    r3 = move-exception
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
                    throw r3
                L61:
                    r3 = move-exception
                    java.lang.Class<X.8L6> r2 = p000X.C8L6.class
                    monitor-enter(r2)
                    java.util.HashSet r1 = p000X.C8L6.A02     // Catch: java.lang.Throwable -> L73
                    java.util.concurrent.FutureTask r0 = r2     // Catch: java.lang.Throwable -> L73
                    r1.remove(r0)     // Catch: java.lang.Throwable -> L73
                    java.util.HashSet r0 = p000X.C8L6.A03     // Catch: java.lang.Throwable -> L73
                    r0.remove(r5)     // Catch: java.lang.Throwable -> L73
                L71:
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L73
                    goto L75
                L73:
                    r3 = move-exception
                    goto L71
                L75:
                    throw r3
                L76:
                    java.lang.Class<X.8L6> r2 = p000X.C8L6.class
                    monitor-enter(r2)
                    java.util.HashSet r1 = p000X.C8L6.A02     // Catch: java.lang.Throwable -> L87
                    java.util.concurrent.FutureTask r0 = r2     // Catch: java.lang.Throwable -> L87
                    r1.remove(r0)     // Catch: java.lang.Throwable -> L87
                    java.util.HashSet r0 = p000X.C8L6.A03     // Catch: java.lang.Throwable -> L87
                    r0.remove(r5)     // Catch: java.lang.Throwable -> L87
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L87
                    return
                L87:
                    r3 = move-exception
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L87
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: p000X.C8L8.run():void");
            }
        };
        A03.add(runnable);
        A04.execute(runnable);
    }

    public static synchronized void A02(InterfaceC22097Aff interfaceC22097Aff, FutureTask futureTask) {
        A01(interfaceC22097Aff, futureTask);
        A02.add(futureTask);
        A00.execute(futureTask);
    }
}
