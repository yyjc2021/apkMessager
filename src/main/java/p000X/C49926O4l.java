package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.carriersignal.CarrierSignalPingURL;

/* renamed from: X.O4l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49926O4l implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CarrierSignalPingURL A01;
    public final /* synthetic */ C48636NDo A02;
    public final /* synthetic */ C1079655a A03;

    public C49926O4l(FbUserSession fbUserSession, CarrierSignalPingURL carrierSignalPingURL, C48636NDo c48636NDo, C1079655a c1079655a) {
        this.A03 = c1079655a;
        this.A00 = fbUserSession;
        this.A02 = c48636NDo;
        this.A01 = carrierSignalPingURL;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:24:0x003b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // p000X.C4LW
    public void onFailure(java.lang.Throwable r9) {
        /*
            r8 = this;
            r5 = 0
            X.NDo r4 = r8.A02     // Catch: java.lang.Throwable -> L2c
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L2c
            long r2 = r4.A00     // Catch: java.lang.Throwable -> L29
            r0 = 1
            long r2 = r2 + r0
            r4.A00 = r2     // Catch: java.lang.Throwable -> L29
            p000X.C48636NDo.A00(r4)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
            X.55a r2 = r8.A03     // Catch: java.lang.Throwable -> L2c
            com.facebook.zero.carriersignal.CarrierSignalPingURL r3 = r8.A01     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = r9.getMessage()     // Catch: java.lang.Throwable -> L2c
            r6 = r5
            r7 = r5
            r2.A01(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2c
            monitor-enter(r2)
            java.util.HashMap r1 = r2.A0B     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r3.key     // Catch: java.lang.Throwable -> L26
            p000X.AbstractC93734aB.A1U(r0, r1, r5)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            return
        L26:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            throw r3
        L29:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L29
            throw r0     // Catch: java.lang.Throwable -> L2c
        L2c:
            r3 = move-exception
            X.55a r2 = r8.A03
            monitor-enter(r2)
            java.util.HashMap r1 = r2.A0B     // Catch: java.lang.Throwable -> L3b
            com.facebook.zero.carriersignal.CarrierSignalPingURL r0 = r8.A01     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r0.key     // Catch: java.lang.Throwable -> L3b
            p000X.AbstractC93734aB.A1U(r0, r1, r5)     // Catch: java.lang.Throwable -> L3b
        L39:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r3 = move-exception
            goto L39
        L3d:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C49926O4l.onFailure(java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00b9
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(java.lang.Object r13) {
        /*
            r12 = this;
            org.apache.http.HttpResponse r13 = (org.apache.http.HttpResponse) r13
            r4 = 0
            X.55a r6 = r12.A03     // Catch: java.lang.Throwable -> Laa
            java.lang.String r1 = p000X.C1079655a.A00(r13)     // Catch: java.lang.Throwable -> Laa
            com.facebook.auth.usersession.FbUserSession r2 = r12.A00     // Catch: java.lang.Throwable -> Laa
            r11 = 0
            if (r1 == 0) goto L72
            java.lang.String r0 = "for (;;);"
            boolean r0 = r1.startsWith(r0)     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto L1c
            r0 = 9
            java.lang.String r1 = r1.substring(r0)     // Catch: java.lang.Throwable -> Laa
        L1c:
            boolean r0 = p000X.AbstractC29281Ij.A09(r1)     // Catch: java.lang.Throwable -> Laa
            if (r0 != 0) goto L72
            X.1kY r0 = p000X.C37991kY.A00()     // Catch: java.io.IOException -> L6a java.lang.Throwable -> Laa
            X.1kx r1 = r0.A0F(r1)     // Catch: java.io.IOException -> L6a java.lang.Throwable -> Laa
            if (r1 == 0) goto L72
            r0 = 471(0x1d7, float:6.6E-43)
            java.lang.String r0 = p000X.AbstractC93724aA.A00(r0)     // Catch: java.io.IOException -> L6a java.lang.Throwable -> Laa
            X.1kx r0 = r1.A0G(r0)     // Catch: java.io.IOException -> L6a java.lang.Throwable -> Laa
            if (r0 == 0) goto L72
            boolean r0 = r0.A0R()     // Catch: java.io.IOException -> L6a java.lang.Throwable -> Laa
            if (r0 == 0) goto L72
            r11 = 1
            X.0M4 r0 = r6.A05     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r1 = r0.get()     // Catch: java.lang.Throwable -> Laa
            X.1sF r1 = (p000X.C41771sF) r1     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = "zero_carrier_signal_state_changed"
            r1.A0K(r2, r0)     // Catch: java.lang.Throwable -> Laa
            X.NDo r3 = r12.A02     // Catch: java.lang.Throwable -> Laa
            monitor-enter(r3)     // Catch: java.lang.Throwable -> Laa
            boolean r0 = r3.A03     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L63
            X.55a r0 = r3.A06     // Catch: java.lang.Throwable -> L67
            X.0M4 r0 = r0.A03     // Catch: java.lang.Throwable -> L67
            X.0NH r2 = p000X.C18N.A0I(r0)     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = "CarrierSignalController"
            java.lang.String r0 = "multiple-pings-changed-state"
            r2.DBI(r1, r0)     // Catch: java.lang.Throwable -> L67
        L63:
            r3.A03 = r11     // Catch: java.lang.Throwable -> L67
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Laa
            goto L72
        L67:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
            goto La9
        L6a:
            r2 = move-exception
            java.lang.String r1 = "CarrierSignalController"
            java.lang.String r0 = "Error parsing carrier-signal ping response"
            p000X.C18960nH.A0H(r1, r0, r2)     // Catch: java.lang.Throwable -> Laa
        L72:
            if (r13 == 0) goto L75
            goto L77
        L75:
            r9 = 0
            goto L85
        L77:
            org.apache.http.StatusLine r0 = r13.getStatusLine()     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto L75
            org.apache.http.StatusLine r0 = r13.getStatusLine()     // Catch: java.lang.Throwable -> Laa
            int r9 = r0.getStatusCode()     // Catch: java.lang.Throwable -> Laa
        L85:
            com.facebook.zero.carriersignal.CarrierSignalPingURL r7 = r12.A01     // Catch: java.lang.Throwable -> Laa
            r10 = 1
            r8 = 0
            r6.A01(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Laa
            X.NDo r5 = r12.A02     // Catch: java.lang.Throwable -> Laa
            monitor-enter(r5)     // Catch: java.lang.Throwable -> Laa
            long r2 = r5.A02     // Catch: java.lang.Throwable -> La7
            r0 = 1
            long r2 = r2 + r0
            r5.A02 = r2     // Catch: java.lang.Throwable -> La7
            p000X.C48636NDo.A00(r5)     // Catch: java.lang.Throwable -> La7
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Laa
            monitor-enter(r6)
            java.util.HashMap r1 = r6.A0B     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = r7.key     // Catch: java.lang.Throwable -> La4
            p000X.AbstractC93734aB.A1U(r0, r1, r4)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La4
            return
        La4:
            r3 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La4
            throw r3
        La7:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La7
        La9:
            throw r0     // Catch: java.lang.Throwable -> Laa
        Laa:
            r3 = move-exception
            X.55a r2 = r12.A03
            monitor-enter(r2)
            java.util.HashMap r1 = r2.A0B     // Catch: java.lang.Throwable -> Lb9
            com.facebook.zero.carriersignal.CarrierSignalPingURL r0 = r12.A01     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r0 = r0.key     // Catch: java.lang.Throwable -> Lb9
            p000X.AbstractC93734aB.A1U(r0, r1, r4)     // Catch: java.lang.Throwable -> Lb9
        Lb7:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb9
            goto Lbb
        Lb9:
            r3 = move-exception
            goto Lb7
        Lbb:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C49926O4l.onSuccess(java.lang.Object):void");
    }
}
