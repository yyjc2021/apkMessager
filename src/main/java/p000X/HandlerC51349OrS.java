package p000X;

import android.os.Handler;
import java.util.List;

/* renamed from: X.OrS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51349OrS extends Handler {
    public Object A00;
    public List A01;

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:10:0x0025
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // android.os.Handler
    public void dispatchMessage(android.os.Message r5) {
        /*
            r4 = this;
            super.dispatchMessage(r5)     // Catch: java.lang.Exception -> L4
            goto L28
        L4:
            r3 = move-exception
            java.lang.String r1 = "EglThread"
            java.lang.String r0 = "Exception on EglThread"
            org.webrtc.Logging.m495e(r1, r0, r3)
            java.lang.Object r2 = r4.A00
            monitor-enter(r2)
            java.util.List r0 = r4.A01     // Catch: java.lang.Throwable -> L25
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L25
        L15:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L26
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L25
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L25
            r0.run()     // Catch: java.lang.Throwable -> L25
            goto L15
        L25:
            r3 = move-exception
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L25
            throw r3
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.HandlerC51349OrS.dispatchMessage(android.os.Message):void");
    }
}
