package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Supplier;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.P5l */
/* loaded from: classes10.dex */
public final class C51832P5l extends AbstractC52879Puz implements InterfaceC164417m8 {
    public HeroPlayerSetting A00;
    public C6NL A01;
    public C55504RjV A02;
    public final InterfaceC55596RlJ A03;
    public final C133166Nr A04;

    /* JADX WARN: Code restructure failed: missing block: B:205:0x0216, code lost:
    
        r4 = r4.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x021c, code lost:
    
        if (r4.isEmpty() != false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x021e, code lost:
    
        r3 = r5.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0224, code lost:
    
        if (r3.isEmpty() != false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x022a, code lost:
    
        if (p000X.AbstractC54000QlN.A01(r4) == null) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0230, code lost:
    
        if (p000X.AbstractC54000QlN.A01(r3) == null) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0232, code lost:
    
        r44.Bbj();
        A00(r49, r58, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0238, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0010 A[PHI: r33
      0x0010: PHI (r33v7 boolean) = (r33v0 boolean), (r33v8 boolean) binds: [B:132:0x000e, B:130:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0016 A[PHI: r33
      0x0016: PHI (r33v6 boolean) = (r33v0 boolean), (r33v7 boolean) binds: [B:132:0x000e, B:134:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x001a A[PHI: r33 r34
      0x001a: PHI (r33v1 boolean) = (r33v6 boolean), (r33v7 boolean) binds: [B:136:0x0018, B:134:0x0014] A[DONT_GENERATE, DONT_INLINE]
      0x001a: PHI (r34v0 boolean) = (r34v5 boolean), (r34v6 boolean) binds: [B:136:0x0018, B:134:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0020 A[PHI: r33 r34
      0x0020: PHI (r33v5 boolean) = (r33v1 boolean), (r33v6 boolean) binds: [B:138:0x001e, B:136:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r34v4 boolean) = (r34v0 boolean), (r34v5 boolean) binds: [B:138:0x001e, B:136:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0024 A[PHI: r33 r34 r35
      0x0024: PHI (r33v4 boolean) = (r33v1 boolean), (r33v5 boolean) binds: [B:138:0x001e, B:140:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r34v3 boolean) = (r34v0 boolean), (r34v4 boolean) binds: [B:138:0x001e, B:140:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r35v3 boolean) = (r35v0 boolean), (r35v4 boolean) binds: [B:138:0x001e, B:140:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x002a A[PHI: r33 r34 r35
      0x002a: PHI (r33v2 boolean) = (r33v4 boolean), (r33v5 boolean) binds: [B:142:0x0028, B:140:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r34v1 boolean) = (r34v3 boolean), (r34v4 boolean) binds: [B:142:0x0028, B:140:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r35v1 boolean) = (r35v3 boolean), (r35v4 boolean) binds: [B:142:0x0028, B:140:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C51832P5l(Context context, Uri uri, Handler handler, C115915ck c115915ck, InterfaceC119595kQ interfaceC119595kQ, VpsEventCallback vpsEventCallback, C139526g2 c139526g2, C115925cl c115925cl, HeroPlayerSetting heroPlayerSetting, C6NL c6nl, Supplier supplier, String str, Map map, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, int i, int i2, boolean z, boolean z2, boolean z3) throws NumberFormatException {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        int i4;
        int i5 = i;
        if (c6nl != null) {
            z4 = true;
            if (!c6nl.A0T) {
                z4 = false;
                if (c6nl != null) {
                    z5 = true;
                    if (!c6nl.A0U) {
                        z5 = false;
                        if (c6nl != null) {
                            z6 = true;
                            if (!c6nl.A0V) {
                                z6 = false;
                                if (c6nl != null) {
                                    z7 = c6nl.A0Q;
                                }
                            }
                        }
                    }
                }
            }
        }
        int i6 = heroPlayerSetting.forceOneSemanticsWaveHandling;
        this.A0M = C0RG.A0j;
        this.A0G = AnonymousClass001.A0S();
        this.A0J = AbstractC50863Ofy.A18(0);
        this.A0N = true;
        this.A0L = z2;
        C139576g7 c139576g7 = new C139576g7(null, null, vpsEventCallback, EnumC132956Mw.LIVE_MANIFEST, new C6K4(), c139526g2, null, supplier, null, str, AbstractC152207Ac.A00.A02(), null, null, atomicBoolean, atomicBoolean2, -1, i6, false, false, false, z4, z5, z6, heroPlayerSetting.disableTigonBandwidthLogging, heroPlayerSetting.enableVrlQplLoggingEvents, z7);
        this.A0A = c139576g7;
        c139576g7.A0r = heroPlayerSetting.showDebugStats;
        C54245Qyx c54245Qyx = new C54245Qyx();
        c54245Qyx.A01 = c139576g7;
        c54245Qyx.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c54245Qyx;
        this.A05 = context;
        this.A0C = c139526g2;
        this.A0H = str;
        this.A06 = uri;
        this.A0K = z;
        super.A00 = i <= 0 ? heroPlayerSetting.liveDashEdgeLatencyMs : i5;
        C24750yX.A0G(map, 0);
        if (map.containsKey("dash.live_num_segments_prefetch")) {
            String strA0c = AnonymousClass001.A0c("dash.live_num_segments_prefetch", map);
            C24750yX.A0F(strA0c);
            i3 = Integer.parseInt(strA0c);
        } else {
            i3 = 3;
        }
        super.A04 = i3;
        this.A0F = c115925cl;
        this.A0I = null;
        this.A0B = vpsEventCallback;
        this.A07 = handler;
        if (map.containsKey("dash.live_prefetch_max_retries")) {
            String strA0c2 = AnonymousClass001.A0c("dash.live_prefetch_max_retries", map);
            C24750yX.A0F(strA0c2);
            i4 = Integer.parseInt(strA0c2);
        } else {
            i4 = 0;
        }
        super.A01 = i4;
        this.A08 = c115915ck;
        super.A03 = i2;
        this.A09 = interfaceC119595kQ;
        super.A02 = heroPlayerSetting.forceOneSemanticsWaveHandling;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = heroPlayerSetting;
        String str2 = c139526g2.A08;
        QXX qxxA0Z = null;
        this.A02 = new PM5(null, heroPlayerSetting, str2, true);
        this.A03 = new C54235Qyn(c139526g2, this.A0D, heroPlayerSetting.userAgent, this.A00.predictedLiveDashManifestReadTimeoutMs, false);
        this.A04 = new C133166Nr("Loader:ManifestFetcher");
        if (c6nl != null) {
            if (!TextUtils.isEmpty(str2)) {
                int size = c6nl.A0P.size();
                for (int i7 = 0; i7 < size; i7++) {
                    Iterator it = C6NL.A01(c6nl, i7).iterator();
                    while (it.hasNext()) {
                        Iterator it2 = AbstractC50863Ofy.A0Z(it).A0D.iterator();
                        while (it2.hasNext()) {
                            AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it2);
                            if (abstractC54000QlNA0b instanceof PM6) {
                                C53607QRo c53607QRo = abstractC54000QlNA0b.A04;
                                String str3 = ((PM6) abstractC54000QlNA0b).A01;
                                if (c53607QRo != null && str3 != null && !str3.isEmpty()) {
                                    Uri uriA00 = c53607QRo.A00(abstractC54000QlNA0b.A08());
                                    try {
                                        byte[] bArrDecode = Base64.decode(str3, 0);
                                        this.A08.A00(uriA00, str2, bArrDecode, bArrDecode.length);
                                        AbstractC103564sq.A02("Exo2DashLiveManifestFetcher", "Added inline for %s, uri=%s", str2, uriA00);
                                    } catch (IllegalArgumentException e) {
                                        AbstractC93734aB.A1X("Invalid inline binary is given for %s, uri=%s", "Exo2DashLiveManifestFetcher", e, new Object[]{str2, uriA00});
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c6nl.A01;
            AbstractC103564sq.A02("Exo2DashLiveManifestFetcher", "Availability end time is %d, current time is %d", AbstractC93754aD.A1a(j, jCurrentTimeMillis));
            if (!z3 && jCurrentTimeMillis <= j + 300000 && c6nl.A0P.size() > 0) {
                Iterator it3 = C6NL.A01(c6nl, 0).iterator();
                QXX qxx = null;
                loop3: while (true) {
                    QXX qxx2 = qxxA0Z;
                    while (true) {
                        if (it3.hasNext()) {
                            qxxA0Z = AbstractC50863Ofy.A0Z(it3);
                            List list = qxxA0Z.A0D;
                            if (!list.isEmpty() && AbstractC54000QlN.A00(list, 0).A0X != null) {
                                if (qxx != null || !AbstractC54000QlN.A00(list, 0).A0X.startsWith("video/")) {
                                    if (qxx2 != null) {
                                        if (qxx != null) {
                                            break loop3;
                                        }
                                    } else {
                                        if (AbstractC54000QlN.A00(list, 0).A0X.startsWith("audio/")) {
                                            break;
                                        }
                                    }
                                } else {
                                    qxx = qxxA0Z;
                                }
                            }
                        } else if (qxx != null && qxx2 != null) {
                            break loop3;
                        }
                    }
                }
            }
            AbstractC103564sq.A02("Exo2DashLiveManifestFetcher", "Manifest is too old, skip it: %s", this.A06);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x01a2 A[LOOP:1: B:205:0x019e->B:207:0x01a2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01de A[PHI: r0 r1 r6 r8 r11
      0x01de: PHI (r0v56 X.QKT) = (r0v24 X.QKT), (r0v70 X.QKT) binds: [B:219:0x01dc, B:203:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r1v19 java.util.List) = (r1v4 java.util.List), (r1v27 java.util.List) binds: [B:219:0x01dc, B:203:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r6v9 java.util.List) = (r6v1 java.util.List), (r6v12 java.util.List) binds: [B:219:0x01dc, B:203:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r8v9 X.QKT) = (r8v3 X.QKT), (r8v12 X.QKT) binds: [B:219:0x01dc, B:203:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r11v8 X.QlN) = (r11v3 X.QlN), (r11v12 X.QlN) binds: [B:219:0x01dc, B:203:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(C6NL c6nl, boolean z, boolean z2) {
        List listEmptyList;
        List list;
        List list2;
        QKT qktA01;
        QKT qktA012;
        AbstractC54000QlN abstractC54000QlNA02;
        C155857Sj c155857Sj;
        Iterator it;
        C52796PtW c52796PtW;
        C52796PtW c52796PtW2;
        String str;
        boolean zA02;
        AbstractC103564sq.A02("Exo2DashLiveManifestFetcher", "Process single manifest, uri=%s", this.A06);
        synchronized (this) {
            this.A01 = c6nl;
        }
        A02(C0RG.A01);
        InterfaceC55814RqA interfaceC55814RqA = this.A0E;
        if (interfaceC55814RqA != null) {
            interfaceC55814RqA.CUb(c6nl);
        } else if (this.A0K && z) {
            if (c6nl.A0P.size() < 1 || C6NL.A01(c6nl, 0).isEmpty()) {
                listEmptyList = Collections.emptyList();
            } else {
                C115925cl c115925cl = this.A0F;
                C139526g2 c139526g2 = this.A0C;
                HeroPlayerSetting heroPlayerSetting = this.A00;
                C54011Qlm c54011Qlm = new C54011Qlm();
                c54011Qlm.A01 = c6nl;
                c54011Qlm.A00 = heroPlayerSetting;
                int i = super.A00;
                int i2 = super.A04;
                VpsEventCallback vpsEventCallback = this.A0B;
                String str2 = this.A0H;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C116065d4 c116065d4 = c115925cl.A03;
                C115315be c115315be = c115925cl.A06;
                if (c115315be.shouldUseFreshAbrEvaluatorPerLivePrefetch) {
                    C116015cw c116015cw = new C116015cw();
                    c116015cw.A05 = c139526g2.A04;
                    c116015cw.A06 = c139526g2.A05;
                    C115825ca c115825ca = c115925cl.A05;
                    AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be, c115825ca, c115925cl.A0I, c116015cw, true, true);
                    c116065d4 = new C116065d4(c115925cl.A0G, new C116035cz(c115925cl.A07, abrContextAwareConfiguration), null, new C116015cw(), c115925cl.A02, null, abrContextAwareConfiguration, null, c115825ca, c115315be.forceUpdateFormatListIfFormatSizeChanged);
                }
                String str3 = c139526g2.A08;
                Context context = c115925cl.A0G;
                boolean z3 = c115925cl.A0E;
                C115915ck c115915ck = c115925cl.A0H;
                BlockingQueue blockingQueue = c115925cl.A0J;
                blockingQueue.size();
                C6NL c6nl2 = c54011Qlm.A01;
                Iterator it2 = C6NL.A01(c6nl2, 0).iterator();
                AbstractC54000QlN abstractC54000QlNA022 = null;
                abstractC54000QlNA022 = null;
                QKT qkt = null;
                QXX qxx = null;
                QXX qxx2 = null;
                while (it2.hasNext()) {
                    QXX qxxA0Z = AbstractC50863Ofy.A0Z(it2);
                    List list3 = qxxA0Z.A0D;
                    if (qxx == null && !list3.isEmpty()) {
                        String str4 = AbstractC54000QlN.A00(list3, 0).A0X;
                        AnonymousClass066.A00(str4);
                        if (str4.startsWith("video/")) {
                            qxx = qxxA0Z;
                        }
                    }
                    if (qxx2 != null) {
                        if (qxx != null) {
                            break;
                        }
                    } else if (!list3.isEmpty() && AbstractC54000QlN.A00(list3, 0).A0X.startsWith("audio/")) {
                        qxx2 = qxxA0Z;
                    }
                }
                if (z3) {
                    C7QL c7qlA01 = C6N8.A01(context, C6KA.A00, new R9M(vpsEventCallback, c54011Qlm, str3), new R9W(vpsEventCallback, c54011Qlm, str3), c6nl2, false, c54011Qlm.A00.onlyCheckForDecoderSupport, false, false);
                    if (c7qlA01 != null) {
                        list = c7qlA01.A01;
                        list2 = c7qlA01.A00;
                        qktA01 = C54011Qlm.A01(c116065d4, c54011Qlm, str3, list);
                        qktA012 = C54011Qlm.A01(c116065d4, c54011Qlm, str3, list2);
                        abstractC54000QlNA02 = qktA01 == null ? null : C54011Qlm.A02(qktA01.A03, list);
                        if (qktA012 != null) {
                            abstractC54000QlNA022 = C54011Qlm.A02(qktA012.A03, list2);
                        }
                        EnumC132956Mw enumC132956Mw = EnumC132956Mw.LIVE_VIDEO;
                        C54011Qlm.A04(c115915ck, enumC132956Mw, abstractC54000QlNA02, str3, arrayListA0t);
                        EnumC132956Mw enumC132956Mw2 = EnumC132956Mw.LIVE_AUDIO;
                        C54011Qlm.A04(c115915ck, enumC132956Mw2, abstractC54000QlNA022, str3, arrayListA0t);
                        long j = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        int iA00 = C54011Qlm.A00(c6nl2, abstractC54000QlNA02, j);
                        int iA002 = C54011Qlm.A00(c6nl2, abstractC54000QlNA022, j);
                        AbstractC103564sq.A02("Exo2DashManifestWrapper", "Using align prefetch: %d", AnonymousClass001.A1Z(iA00));
                        int i3 = 0;
                        for (int i4 = 0; i4 < i2; i4++) {
                            C54011Qlm.A03(c115915ck, enumC132956Mw, c54011Qlm, abstractC54000QlNA02, str3, arrayListA0t, iA00 + i4);
                            i3++;
                            C54011Qlm.A03(c115915ck, enumC132956Mw2, c54011Qlm, abstractC54000QlNA022, str3, arrayListA0t, iA002 + i4);
                        }
                        if (qktA01 != null) {
                            qktA01.A04 = C6N8.A00(abstractC54000QlNA02, list, i3, c116065d4.A0F.getMaxWidthToPrefetch());
                        }
                        qkt = qktA01;
                    }
                    c155857Sj = qkt.A04;
                    C52796PtW c52796PtW3 = null;
                    if (c155857Sj != null && c155857Sj.A00 > 0) {
                        InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
                        boolean z4 = c139526g2.A0A;
                        boolean z5 = c115925cl.A04.abrSetting.usePlaybackCsvqm;
                        C24750yX.A0G(interfaceC111315Jt, 2);
                        c52796PtW2 = new C52796PtW();
                        c52796PtW2.A01 = interfaceC111315Jt;
                        c52796PtW2.A05 = str3;
                        c52796PtW2.A03 = vpsEventCallback;
                        c52796PtW2.A08 = true;
                        c52796PtW2.A07 = z4;
                        c52796PtW2.A06 = true;
                        c52796PtW2.A09 = z5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        blockingQueue.size();
                        c116065d4.A0F.getMaxWidthToPrefetch();
                        synchronized (c52796PtW2) {
                            SystemClock.elapsedRealtime();
                            c52796PtW2.A00 = null;
                            c52796PtW2.A04 = c155857Sj;
                        }
                        AbstractC54000QlN abstractC54000QlN = c155857Sj.A07;
                        long j2 = abstractC54000QlN != null ? abstractC54000QlN.A01 : -1L;
                        long j3 = abstractC54000QlN.A00;
                        C132756Mc c132756Mc = c155857Sj.A01;
                        C132756Mc[] c132756McArr = c155857Sj.A08;
                        C132756Mc c132756Mc2 = c155857Sj.A03;
                        C132756Mc c132756Mc3 = c155857Sj.A04;
                        int iA06 = c132756McArr == null ? 0 : c116065d4.A08.A06(c132756McArr);
                        LinkedList linkedListA11 = C18N.A11();
                        String str5 = c139526g2.A04;
                        C115825ca c115825ca2 = c115925cl.A05;
                        if (c115825ca2 == null) {
                            str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            zA02 = false;
                        } else {
                            str = c115825ca2.A01;
                            if (str == null) {
                                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            }
                            zA02 = c115825ca2.A02();
                        }
                        C53605QRf c53605QRf = new C53605QRf(c132756Mc, c132756Mc2, c132756Mc3, str5, str, null, null, null, null, linkedListA11, c132756McArr, 1.0f, iA06, -1L, j2, -1L, j3, zA02);
                        c52796PtW2.A02 = c53605QRf;
                        int i5 = qkt.A00;
                        long j4 = qkt.A01;
                        long j5 = qkt.A02;
                        long j6 = c132756Mc.A05;
                        c53605QRf.A03(C6PB.A00(c132756Mc).A07, i5, j4, j5, j6, j6);
                        for (Object obj : qkt.A06) {
                            C53605QRf c53605QRf2 = c52796PtW2.A02;
                            C24750yX.A0G(obj, 0);
                            c53605QRf2.A0M.add(obj);
                        }
                        c52796PtW3 = c52796PtW2;
                    }
                    if (!arrayListA0t.isEmpty()) {
                        int i6 = 0;
                        if (c115925cl.A0K.compareAndSet(false, true)) {
                            c115925cl.A09 = Executors.newFixedThreadPool(2);
                            do {
                                c115925cl.A09.execute(new RWO(c115925cl, i6));
                                i6++;
                            } while (i6 < 2);
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        C52689Prh c52689Prh = (C52689Prh) it.next();
                        if (c52689Prh.A05 == EnumC132956Mw.LIVE_VIDEO) {
                            c52796PtW = c52796PtW3;
                            if (c52689Prh.A07) {
                                c52796PtW = null;
                            }
                        }
                        C52792PtS c52792PtS = new C52792PtS();
                        c52792PtS.A05 = this;
                        c52792PtS.A04 = c139526g2;
                        c52792PtS.A02 = vpsEventCallback;
                        c52792PtS.A00 = 3;
                        c52792PtS.A06 = C0RG.A00;
                        c52792PtS.A07 = str2;
                        c52792PtS.A01 = c52796PtW;
                        c52792PtS.A03 = c52689Prh;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC22359AkK.A1T(c52792PtS, arrayListA0t2);
                    }
                    blockingQueue.addAll(arrayListA0t2);
                    listEmptyList = arrayListA0t2;
                } else {
                    list = qxx == null ? null : qxx.A0D;
                    list2 = qxx2 == null ? null : qxx2.A0D;
                    qktA01 = qxx == null ? null : C54011Qlm.A01(c116065d4, c54011Qlm, str3, list);
                    qktA012 = qxx2 == null ? null : C54011Qlm.A01(c116065d4, c54011Qlm, str3, list2);
                    abstractC54000QlNA02 = qktA01 != null ? C54011Qlm.A02(qktA01.A03, list) : null;
                    if (qktA012 != null) {
                    }
                    EnumC132956Mw enumC132956Mw3 = EnumC132956Mw.LIVE_VIDEO;
                    C54011Qlm.A04(c115915ck, enumC132956Mw3, abstractC54000QlNA02, str3, arrayListA0t);
                    EnumC132956Mw enumC132956Mw22 = EnumC132956Mw.LIVE_AUDIO;
                    C54011Qlm.A04(c115915ck, enumC132956Mw22, abstractC54000QlNA022, str3, arrayListA0t);
                    long j7 = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    int iA003 = C54011Qlm.A00(c6nl2, abstractC54000QlNA02, j7);
                    int iA0022 = C54011Qlm.A00(c6nl2, abstractC54000QlNA022, j7);
                    AbstractC103564sq.A02("Exo2DashManifestWrapper", "Using align prefetch: %d", AnonymousClass001.A1Z(iA003));
                    int i32 = 0;
                    while (i4 < i2) {
                    }
                    if (qktA01 != null) {
                    }
                    qkt = qktA01;
                    c155857Sj = qkt.A04;
                    C52796PtW c52796PtW32 = null;
                    if (c155857Sj != null) {
                        InterfaceC111315Jt interfaceC111315Jt2 = InterfaceC111315Jt.A00;
                        boolean z42 = c139526g2.A0A;
                        boolean z52 = c115925cl.A04.abrSetting.usePlaybackCsvqm;
                        C24750yX.A0G(interfaceC111315Jt2, 2);
                        c52796PtW2 = new C52796PtW();
                        c52796PtW2.A01 = interfaceC111315Jt2;
                        c52796PtW2.A05 = str3;
                        c52796PtW2.A03 = vpsEventCallback;
                        c52796PtW2.A08 = true;
                        c52796PtW2.A07 = z42;
                        c52796PtW2.A06 = true;
                        c52796PtW2.A09 = z52;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        blockingQueue.size();
                        c116065d4.A0F.getMaxWidthToPrefetch();
                        synchronized (c52796PtW2) {
                        }
                    }
                    if (!arrayListA0t.isEmpty()) {
                    }
                    ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                    it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                    }
                    blockingQueue.addAll(arrayListA0t22);
                    listEmptyList = arrayListA0t22;
                }
            }
            this.A0I = listEmptyList;
        }
        VpsEventCallback vpsEventCallback2 = this.A0B;
        if (vpsEventCallback2 == null || !z2) {
            return;
        }
        vpsEventCallback2.ADL(C50923Oh5.A00(this.A0C.A08, c6nl.A0N, 0, c6nl.A00, true));
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) {
        C6NL c6nl = (C6NL) ((R0F) interfaceC163397kO).A04;
        this.A09.Bbj();
        A00(c6nl, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x009b A[PHI: r5
      0x009b: PHI (r5v1 int) = (r5v2 int), (r5v2 int), (r5v2 int), (r5v6 int) binds: [B:104:0x00c3, B:106:0x00cb, B:108:0x00d1, B:92:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ab  */
    @Override // p000X.InterfaceC164417m8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) throws NumberFormatException, UnsupportedEncodingException {
        int i2;
        InterfaceC55814RqA interfaceC55814RqA;
        VpsEventCallback vpsEventCallback;
        if (this.A0E != null && (((iOException instanceof OlL) && i <= this.A00.retryCountsForStartPlayManifestFetch) || ((iOException instanceof C127345zI) && ((C127345zI) iOException).responseCode == 503 && i <= this.A00.retryCountsForStartPlayManifest503))) {
            return new C133176Ns(0, AbstractC50863Ofy.A09(AbstractC22355AkG.A04(i - 1) + 500, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
        }
        String message = iOException.getMessage();
        Uri uri = this.A06;
        AbstractC103564sq.A02("BaseManifestFetcher", "Single dash manifest request error: %s, uri=%s ", message, uri);
        boolean z = iOException instanceof C127345zI;
        if (z) {
            C127345zI c127345zI = (C127345zI) iOException;
            i2 = c127345zI.responseCode;
            if (i2 != 410 && i2 != 417) {
                if (C158077bC.A02(c127345zI.headerFields, super.A02)) {
                    if (C158077bC.A00(c127345zI.headerFields, c127345zI.responseCode, this.A0J.get()) == -9223372036854775807L) {
                    }
                    A02(C0RG.A0C);
                    interfaceC55814RqA = this.A0E;
                    if (interfaceC55814RqA != null) {
                        interfaceC55814RqA.CUc(iOException);
                    }
                    vpsEventCallback = this.A0B;
                    if (vpsEventCallback != null) {
                        vpsEventCallback.ADL(C50923Oh5.A00(this.A0C.A08, null, i2, -1, false));
                    }
                    this.A0A.CbE(iOException);
                    return C133166Nr.A03;
                }
            }
            A02(C0RG.A0Y);
            this.A0J.set(0);
            AbstractC103564sq.A02("BaseManifestFetcher", "Stop retry loading manifest: retryCount=%d, uri=%s", Integer.valueOf(this.A0J.intValue()), uri);
            A02(C0RG.A0C);
            interfaceC55814RqA = this.A0E;
            if (interfaceC55814RqA != null) {
            }
            vpsEventCallback = this.A0B;
            if (vpsEventCallback != null) {
            }
            this.A0A.CbE(iOException);
            return C133166Nr.A03;
        }
        i2 = 0;
        int i3 = super.A01;
        if (i3 > 0) {
            AtomicInteger atomicInteger = this.A0J;
            if (atomicInteger.intValue() <= 0 || atomicInteger.decrementAndGet() < 0) {
                A02(C0RG.A0C);
                interfaceC55814RqA = this.A0E;
                if (interfaceC55814RqA != null) {
                }
                vpsEventCallback = this.A0B;
                if (vpsEventCallback != null) {
                }
                this.A0A.CbE(iOException);
            } else {
                int iMin = Math.min(i3 - atomicInteger.intValue(), 1);
                if (i2 == 503 && z) {
                    C127345zI c127345zI2 = (C127345zI) iOException;
                    if (C158077bC.A02(c127345zI2.headerFields, super.A02)) {
                        String strA01 = C158077bC.A01("Retry-After", c127345zI2.headerFields);
                        int i4 = -1;
                        if (strA01 != null) {
                            try {
                                i4 = Integer.parseInt(strA01);
                            } catch (NumberFormatException unused) {
                            }
                            if (i4 >= 0) {
                                long j3 = i4;
                                if (j3 != -9223372036854775807L && j3 != -1) {
                                    if (j3 > 15) {
                                        j3 = 15;
                                    }
                                    iMin = (int) j3;
                                }
                            }
                        }
                    }
                }
                AbstractC103564sq.A02("BaseManifestFetcher", "Retry loading manifest: retryCount=%d, retryAfterSec=%d, uri=%s", Integer.valueOf(atomicInteger.intValue()), Integer.valueOf(iMin), uri);
                A02(C0RG.A0N);
                this.A07.postDelayed(new RO5(this), iMin * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
        }
        return C133166Nr.A03;
    }

    @Override // p000X.InterfaceC164417m8
    public /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
    }
}
