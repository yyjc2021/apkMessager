package p000X;

import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.ListenableWorkerImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class OEO implements Runnable {
    public static final String __redex_internal_original_name = "ListenableWorkerImpl$1";
    public final /* synthetic */ IWorkManagerImplCallback A00;
    public final /* synthetic */ ListenableWorkerImpl A01;
    public final /* synthetic */ ListenableFuture A02;
    public final /* synthetic */ String A03;

    public OEO(IWorkManagerImplCallback iWorkManagerImplCallback, ListenableWorkerImpl listenableWorkerImpl, ListenableFuture listenableFuture, String str) {
        this.A01 = listenableWorkerImpl;
        this.A02 = listenableFuture;
        this.A00 = iWorkManagerImplCallback;
        this.A03 = str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:94:0x006c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.lang.Runnable
    public void run() {
        /*
            r4 = this;
            com.google.common.util.concurrent.ListenableFuture r0 = r4.A02     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            java.lang.Object r0 = r0.get()     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            X.MWH r0 = (p000X.MWH) r0     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            androidx.work.multiprocess.parcelable.ParcelableResult r1 = new androidx.work.multiprocess.parcelable.ParcelableResult     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            r1.<init>()     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            r1.A00 = r0     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            r0 = 0
            redex.C$StoreFenceHelper.DUMMY_VOLATILE = r0
            byte[] r1 = p000X.N4E.A01(r1)     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            androidx.work.multiprocess.IWorkManagerImplCallback r0 = r4.A00     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            p000X.OGK.A01(r0, r1)     // Catch: java.util.concurrent.CancellationException -> L2c java.lang.Throwable -> L46 java.lang.Throwable -> L46 java.lang.Throwable -> L5d
            java.lang.Object r2 = androidx.work.multiprocess.ListenableWorkerImpl.A07
            monitor-enter(r2)
            androidx.work.multiprocess.ListenableWorkerImpl r0 = r4.A01     // Catch: java.lang.Throwable -> L29
            java.util.Map r1 = r0.A05     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = r4.A03     // Catch: java.lang.Throwable -> L29
            r1.remove(r0)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            return
        L29:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            throw r3
        L2c:
            r1 = move-exception
            p000X.C101804pE.A01()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = r4.A03     // Catch: java.lang.Throwable -> L5d
            androidx.work.multiprocess.IWorkManagerImplCallback r0 = r4.A00     // Catch: java.lang.Throwable -> L5d
            p000X.OGK.A00(r0, r1)     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r1 = androidx.work.multiprocess.ListenableWorkerImpl.A07
            monitor-enter(r1)
            androidx.work.multiprocess.ListenableWorkerImpl r0 = r4.A01     // Catch: java.lang.Throwable -> L43
            java.util.Map r0 = r0.A05     // Catch: java.lang.Throwable -> L43
            r0.remove(r2)     // Catch: java.lang.Throwable -> L43
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            return
        L43:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            throw r3
        L46:
            r1 = move-exception
            androidx.work.multiprocess.IWorkManagerImplCallback r0 = r4.A00     // Catch: java.lang.Throwable -> L5d
            p000X.OGK.A00(r0, r1)     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r2 = androidx.work.multiprocess.ListenableWorkerImpl.A07
            monitor-enter(r2)
            androidx.work.multiprocess.ListenableWorkerImpl r0 = r4.A01     // Catch: java.lang.Throwable -> L5a
            java.util.Map r1 = r0.A05     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = r4.A03     // Catch: java.lang.Throwable -> L5a
            r1.remove(r0)     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5a
            return
        L5a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5a
            throw r3
        L5d:
            r3 = move-exception
            java.lang.Object r2 = androidx.work.multiprocess.ListenableWorkerImpl.A07
            monitor-enter(r2)
            androidx.work.multiprocess.ListenableWorkerImpl r0 = r4.A01     // Catch: java.lang.Throwable -> L6c
            java.util.Map r1 = r0.A05     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = r4.A03     // Catch: java.lang.Throwable -> L6c
            r1.remove(r0)     // Catch: java.lang.Throwable -> L6c
        L6a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6c
            goto L6e
        L6c:
            r3 = move-exception
            goto L6a
        L6e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.OEO.run():void");
    }
}
