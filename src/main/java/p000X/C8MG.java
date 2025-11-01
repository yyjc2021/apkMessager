package p000X;

import android.content.Context;

/* renamed from: X.8MG */
/* loaded from: classes5.dex */
public final class C8MG {
    public final C8MJ A00 = new C8MJ((C8MH) C1Y5.A00("com_facebook_messaging_rtc_plugins_interfaces_activity_RtcInCallActivityClassProviderInterfaceSpec", "All", new Object[0]));

    public C8ML A00(Context context, C8MK c8mk, String str) {
        C24750yX.A0G(context, 1);
        C8ML c8ml = new C8ML(context, this, c8mk, str);
        c8ml.A00 = 268435456 | c8ml.A00;
        return c8ml;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:123:0x00b5
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Unreachable blocks removed: 6, instructions: 7 */
    public java.lang.Class A01() {
        /*
            r8 = this;
            X.8MJ r0 = r8.A00
            X.8MH r0 = r0.A00
            X.8MI r3 = r0.A00
            java.util.concurrent.atomic.AtomicInteger r7 = p000X.C1Y5.A04
            r7.getAndIncrement()
            X.1YE r4 = r3.A02
            java.lang.String r0 = "messaging.rtc.activity.RtcInCallActivityClassProviderInterfaceSpec"
            java.lang.String r5 = "getInCallActivityClass"
            r4.A05(r0, r5)
            java.lang.Object r0 = r3.A00     // Catch: java.lang.Throwable -> Lcd
            r6 = 1
            if (r0 != 0) goto L91
            r7.getAndIncrement()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r1 = "com.facebook.messaging.rtc.plugins.activity.mobile.RtcActivityMobileKillSwitch"
            java.lang.String r0 = "messaging.rtc.activity.mobile.impl.RtcInCallActivityClassProviderImpl"
            r4.A02(r0)     // Catch: java.lang.Throwable -> Lcd
            X.4H2 r0 = r3.A01     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            java.lang.Boolean r0 = r0.BZU(r1)     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            if (r0 == 0) goto L30
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            goto L5e
        L30:
            int r2 = p000X.C1Y5.A00     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            int r1 = p000X.C8MM.A00     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            if (r1 != r2) goto L3f
            java.lang.Boolean r0 = p000X.C8MM.A01     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            if (r0 == 0) goto L3f
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            goto L5e
        L3f:
            java.lang.Boolean r0 = p000X.C8MM.A01     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            if (r0 == 0) goto L45
            if (r1 == r2) goto L58
        L45:
            r7.getAndIncrement()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            java.lang.String r0 = "messaging.rtc.activity.mobile.RtcActivityMobileKillSwitch"
            r4.A03(r0)     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L69 java.lang.Throwable -> L6b
            p000X.C8MM.A01 = r0     // Catch: java.lang.Exception -> L69 java.lang.Throwable -> L6b
            p000X.C8MM.A00 = r2     // Catch: java.lang.Exception -> L69 java.lang.Throwable -> L6b
            r4.A01()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
        L58:
            java.lang.Boolean r0 = p000X.C8MM.A01     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
        L5e:
            if (r0 == 0) goto L61
            goto L64
        L61:
            java.lang.Object r0 = p000X.C1Y5.A03     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            goto L66
        L64:
            java.lang.Object r0 = p000X.C1Y5.A02     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
        L66:
            r3.A00 = r0     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            goto L83
        L69:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L6b
        L6b:
            r0 = move-exception
            r4.A01()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L76
        L70:
            r1 = move-exception
            java.lang.Object r0 = p000X.C1Y5.A03     // Catch: java.lang.Throwable -> L76
            r3.A00 = r0     // Catch: java.lang.Throwable -> L76
            throw r1     // Catch: java.lang.Throwable -> L76
        L76:
            r3 = move-exception
            long r1 = r4.A00     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.facebook.systrace.Systrace.A0F(r1)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lc4
            r0 = -1763805368(0xffffffff96de7748, float:-3.5941311E-25)
            goto Lc1
        L83:
            long r1 = r4.A00     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.facebook.systrace.Systrace.A0F(r1)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L91
            r0 = -1763805368(0xffffffff96de7748, float:-3.5941311E-25)
            p000X.C0CT.A00(r1, r0)     // Catch: java.lang.Throwable -> Lcd
        L91:
            java.lang.Object r1 = r3.A00     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r0 = p000X.C1Y5.A03     // Catch: java.lang.Throwable -> Lcd
            if (r1 == r0) goto Lc5
            r7.getAndIncrement()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "messaging.rtc.activity.mobile.impl.RtcInCallActivityClassProviderImpl"
            r4.A04(r0, r5)     // Catch: java.lang.Throwable -> Lcd
            java.lang.Class<com.facebook.messaging.rtc.incall.activity.InCallActivity> r3 = com.facebook.messaging.rtc.incall.activity.InCallActivity.class
            long r1 = r4.A00     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.facebook.systrace.Systrace.A0F(r1)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Laf
            r0 = 820237276(0x30e3d3dc, float:1.6576638E-9)
            p000X.C0CT.A00(r1, r0)     // Catch: java.lang.Throwable -> Lcd
        Laf:
            r4.A00()
            return r3
        Lb3:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            r3 = move-exception
            long r1 = r4.A00     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = com.facebook.systrace.Systrace.A0F(r1)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lc4
            r0 = 820237276(0x30e3d3dc, float:1.6576638E-9)
        Lc1:
            p000X.C0CT.A00(r1, r0)     // Catch: java.lang.Throwable -> Lcd
        Lc4:
            throw r3     // Catch: java.lang.Throwable -> Lcd
        Lc5:
            r4.A00()
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0O()
            throw r0
        Lcd:
            r0 = move-exception
            r4.A00()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C8MG.A01():java.lang.Class");
    }
}
