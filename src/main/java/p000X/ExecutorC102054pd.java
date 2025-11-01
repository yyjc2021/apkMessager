package p000X;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: X.4pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ExecutorC102054pd implements Executor {
    public Runnable A00;
    public final Executor A03;
    public final ArrayDeque A02 = new ArrayDeque();
    public final Object A01 = new Object();

    public ExecutorC102054pd(Executor executor) {
        this.A03 = executor;
    }

    public void A00() {
        Runnable runnable = (Runnable) this.A02.poll();
        this.A00 = runnable;
        if (runnable != null) {
            this.A03.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        synchronized (this.A01) {
            this.A02.add(new Runnable(this, command) { // from class: X.4rD
                public static final String __redex_internal_original_name = "SerialExecutorImpl$Task";
                public final ExecutorC102054pd A00;
                public final Runnable A01;

                {
                    this.A00 = this;
                    this.A01 = command;
                }

                /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:17:0x001d
                    	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
                    	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                    	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                    	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                    */
                @Override // java.lang.Runnable
                public void run() {
                    /*
                        r3 = this;
                        java.lang.Runnable r0 = r3.A01     // Catch: java.lang.Throwable -> L12
                        r0.run()     // Catch: java.lang.Throwable -> L12
                        X.4pd r1 = r3.A00
                        java.lang.Object r0 = r1.A01
                        monitor-enter(r0)
                        r1.A00()     // Catch: java.lang.Throwable -> Lf
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                        return
                    Lf:
                        r2 = move-exception
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
                        throw r2
                    L12:
                        r2 = move-exception
                        X.4pd r1 = r3.A00
                        java.lang.Object r0 = r1.A01
                        monitor-enter(r0)
                        r1.A00()     // Catch: java.lang.Throwable -> L1d
                    L1b:
                        monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                        goto L1f
                    L1d:
                        r2 = move-exception
                        goto L1b
                    L1f:
                        throw r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p000X.RunnableC102874rD.run():void");
                }
            });
            if (this.A00 == null) {
                A00();
            }
        }
    }
}
