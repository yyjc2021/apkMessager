package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Pwn */
/* loaded from: classes10.dex */
public abstract class AbstractC52985Pwn {
    /* JADX WARN: Removed duplicated region for block: B:110:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01dc A[LOOP:1: B:162:0x01d6->B:164:0x01dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C132756Mc c132756Mc, InterfaceC111315Jt interfaceC111315Jt, C53605QRf c53605QRf, VpsEventCallback vpsEventCallback, String str, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        String str2;
        String str3;
        C52639Pql c52639Pql;
        int i;
        long j2;
        long j3;
        C132756Mc c132756Mc2;
        int i2;
        int i3;
        int i4;
        String str4;
        C132756Mc c132756Mc3;
        int i5;
        String str5;
        C132756Mc c132756Mc4;
        int i6;
        String str6;
        int length;
        int i7;
        Iterator itA12;
        C24750yX.A0G(interfaceC111315Jt, 3);
        if (c132756Mc != null) {
            c53605QRf.A04 = c132756Mc;
        }
        C132756Mc c132756Mc5 = c53605QRf.A04;
        if (c132756Mc5 != null || (c132756Mc5 = c53605QRf.A0G) != null) {
            str2 = C6PB.A00(c132756Mc5).A07;
            str3 = str2;
            if (str2 == null || str2.length() == 0) {
            }
            Map map = c53605QRf.A0O;
            c52639Pql = !map.containsKey(str3) ? (C52639Pql) map.get(str3) : null;
            if (str2 != null || str2.length() == 0) {
                str2 = "default";
            }
            Map map2 = c53605QRf.A0N;
            C52639Pql c52639Pql2 = !map2.containsKey(str2) ? (C52639Pql) map2.get(str2) : null;
            if (c52639Pql == null) {
                i = c52639Pql.A00;
                j2 = c52639Pql.A01;
                j3 = c52639Pql.A02;
            } else {
                i = -1;
                j2 = -1;
                j3 = -1;
            }
            long j4 = c52639Pql2 == null ? c52639Pql2.A02 : -1L;
            c132756Mc2 = c53605QRf.A04;
            if (c132756Mc2 == null) {
                i2 = c132756Mc2.A05;
                C6PB c6pbA00 = C6PB.A00(c132756Mc2);
                i4 = c6pbA00.A01;
                C52639Pql c52639Pql3 = (C52639Pql) map.get(c6pbA00.A07);
                if (c52639Pql3 != null) {
                    int i8 = (int) c52639Pql3.A04;
                    i3 = i8;
                    if (i8 <= 0) {
                        i3 = i2;
                    }
                    str4 = C6PB.A00(c132756Mc2).A07;
                }
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                str4 = null;
            }
            C132756Mc c132756Mc6 = c53605QRf.A04;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j5 = c53605QRf.A0D;
            long j6 = c53605QRf.A0C;
            long j7 = c53605QRf.A0F;
            long j8 = c53605QRf.A0E;
            long j9 = c53605QRf.A02;
            long j10 = c53605QRf.A03;
            long j11 = c53605QRf.A01;
            c132756Mc3 = c53605QRf.A0G;
            if (c132756Mc3 != null) {
                i5 = 0;
                str5 = null;
            } else {
                i5 = c132756Mc3.A05;
                str5 = C6PB.A00(c132756Mc3).A07;
            }
            C132756Mc c132756Mc7 = c53605QRf.A0H;
            String str7 = c132756Mc7 != null ? null : C6PB.A00(c132756Mc7).A07;
            c132756Mc4 = c53605QRf.A0I;
            if (c132756Mc4 != null) {
                i6 = 0;
                str6 = null;
            } else {
                i6 = c132756Mc4.A05;
                str6 = C6PB.A00(c132756Mc4).A07;
            }
            C132756Mc[] c132756McArr = c53605QRf.A0Q;
            length = c132756McArr.length;
            C6PD[] c6pdArr = new C6PD[length];
            for (i7 = 0; i7 < length; i7++) {
                C6PB c6pbA002 = C6PB.A00(c132756McArr[i7]);
                C24750yX.A0C(c6pbA002);
                C132756Mc c132756Mc8 = c132756McArr[i7];
                if (c132756Mc8 != null) {
                    String str8 = c132756Mc8.A0Y;
                    String str9 = c132756Mc8.A0X;
                    int i9 = c132756Mc8.A0Q;
                    int i10 = c132756Mc8.A0D;
                    c6pdArr[i7] = new C6PD(str8, str9, c132756Mc8.A0a, c132756Mc8.A0W, c6pbA002.A07, c6pbA002.A05, c6pbA002.A06, c6pbA002.A04, c6pbA002.A08, c6pbA002.A02, str9, c6pbA002.A09, c132756Mc8.A01, i9, i10, c132756Mc8.A06, c132756Mc8.A0L, c132756Mc8.A05, c6pbA002.A01, c132756Mc8.A0J, c6pbA002.A0J, c6pbA002.A0K, c6pbA002.A0G, c6pbA002.A0F, c6pbA002.A0E, c6pbA002.A0D, c6pbA002.A0C, c6pbA002.A0B, c6pbA002.A0L, c6pbA002.A0I);
                }
            }
            String strA01 = c53605QRf.A01();
            String strA03 = C24750yX.A03(c53605QRf.A0L);
            int i11 = c132756Mc4 != null ? 0 : c132756Mc4.A0Q;
            String strA00 = c53605QRf.A00();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AbstractC52984Pwm.A00((C52639Pql) entryA13.getValue(), AnonymousClass001.A0j(entryA13), sbA0k);
            }
            String strA032 = C24750yX.A03(sbA0k);
            int i12 = c132756Mc3 != null ? 0 : c132756Mc3.A0Q;
            int i13 = c132756Mc6 == null ? c132756Mc6.A0Q : 0;
            String str10 = c132756Mc3 == null ? c132756Mc3.A0Y : null;
            C132756Mc c132756Mc9 = c53605QRf.A04;
            String str11 = c132756Mc9 == null ? c132756Mc9.A0Y : null;
            int i14 = c53605QRf.A0B;
            float fA00 = c132756Mc != null ? 0.0f : MosScoreCalculation.A00(c132756Mc, i14, z5);
            String str12 = c53605QRf.A0K;
            String str13 = c53605QRf.A0J;
            boolean z6 = c53605QRf.A0P;
            C132756Mc c132756Mc10 = c53605QRf.A04;
            String str14 = c132756Mc10 != null ? null : C6PB.A00(c132756Mc10).A02;
            String str15 = c53605QRf.A09;
            String str16 = c53605QRf.A07;
            String str17 = c53605QRf.A08;
            String str18 = c53605QRf.A0A;
            float f = c53605QRf.A00;
            P5M p5m = new P5M(EnumC132206Jy.A02);
            p5m.timeMs = jCurrentTimeMillis;
            p5m.isLive = z;
            p5m.isLatencySensitiveBroadcast = z2;
            p5m.videoId = str;
            p5m.playerId = j;
            p5m.videoPositionMs = j5;
            p5m.bufferDurationMs = j6;
            p5m.segmentStartMs = j7;
            p5m.segmentDurationMs = j8;
            p5m.bandwidthEstimate = j2;
            p5m.serverBandwidthBpsAggressive = j11;
            p5m.serverBandwidthBpsMean = j10;
            p5m.serverBandwidthBpsConservative = j9;
            p5m.clientBandwidthBps = j4;
            p5m.currentBitrate = i5;
            p5m.currentQualityLabel = str5;
            p5m.nextBitrate = i2;
            p5m.nextQualityLabel = str4;
            p5m.highestFormatQualityLabelFromManifest = str7;
            p5m.constraintFormatBitrate = i6;
            p5m.constraintFormatQualityLabel = str6;
            p5m.formats = c6pdArr;
            p5m.decisionReasons = strA01;
            p5m.decisionReasonDetails = strA03;
            p5m.constraintWidth = i11;
            p5m.constraintReasons = strA00;
            p5m.formatBandwidthEstimates = strA032;
            p5m.currentWidth = i12;
            p5m.nextWidth = i13;
            p5m.currentFormatId = str10;
            p5m.nextFormatId = str11;
            p5m.isAudioAbrDecision = z3;
            p5m.isPrefetch = z4;
            p5m.isBufferFalling = false;
            p5m.bandwidthConfidencePct = i;
            p5m.bandwidthEstimateConfBased = j3;
            p5m.minViewportDimension = i14;
            p5m.formatMos = fA00;
            p5m.playerOrigin = str12;
            p5m.dataConnectionQuality = str13;
            p5m.isWifi = z6;
            p5m.fbEncodingTag = str14;
            p5m.fbTagsetUsed = str15;
            p5m.fbManifestExperiment = str16;
            p5m.fbManifestTimestamp = str17;
            p5m.maxNextBitrate = i4;
            p5m.nextEffectiveBitrate = i3;
            p5m.vpSessionId = str18;
            p5m.playbackSpeed = f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(p5m);
        }
        str2 = null;
        str3 = "default";
        Map map3 = c53605QRf.A0O;
        if (!map3.containsKey(str3)) {
        }
        if (str2 != null) {
            str2 = "default";
        }
        Map map22 = c53605QRf.A0N;
        if (!map22.containsKey(str2)) {
        }
        if (c52639Pql == null) {
        }
        if (c52639Pql2 == null) {
        }
        c132756Mc2 = c53605QRf.A04;
        if (c132756Mc2 == null) {
        }
        C132756Mc c132756Mc62 = c53605QRf.A04;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j52 = c53605QRf.A0D;
        long j62 = c53605QRf.A0C;
        long j72 = c53605QRf.A0F;
        long j82 = c53605QRf.A0E;
        long j92 = c53605QRf.A02;
        long j102 = c53605QRf.A03;
        long j112 = c53605QRf.A01;
        c132756Mc3 = c53605QRf.A0G;
        if (c132756Mc3 != null) {
        }
        C132756Mc c132756Mc72 = c53605QRf.A0H;
        if (c132756Mc72 != null) {
        }
        c132756Mc4 = c53605QRf.A0I;
        if (c132756Mc4 != null) {
        }
        C132756Mc[] c132756McArr2 = c53605QRf.A0Q;
        length = c132756McArr2.length;
        C6PD[] c6pdArr2 = new C6PD[length];
        while (i7 < length) {
        }
        String strA012 = c53605QRf.A01();
        String strA033 = C24750yX.A03(c53605QRf.A0L);
        if (c132756Mc4 != null) {
        }
        String strA002 = c53605QRf.A00();
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        itA12 = AnonymousClass001.A12(map3);
        while (itA12.hasNext()) {
        }
        String strA0322 = C24750yX.A03(sbA0k2);
        if (c132756Mc3 != null) {
        }
        if (c132756Mc62 == null) {
        }
        if (c132756Mc3 == null) {
        }
        C132756Mc c132756Mc92 = c53605QRf.A04;
        if (c132756Mc92 == null) {
        }
        int i142 = c53605QRf.A0B;
        if (c132756Mc != null) {
        }
        String str122 = c53605QRf.A0K;
        String str132 = c53605QRf.A0J;
        boolean z62 = c53605QRf.A0P;
        C132756Mc c132756Mc102 = c53605QRf.A04;
        if (c132756Mc102 != null) {
        }
        String str152 = c53605QRf.A09;
        String str162 = c53605QRf.A07;
        String str172 = c53605QRf.A08;
        String str182 = c53605QRf.A0A;
        float f2 = c53605QRf.A00;
        P5M p5m2 = new P5M(EnumC132206Jy.A02);
        p5m2.timeMs = jCurrentTimeMillis2;
        p5m2.isLive = z;
        p5m2.isLatencySensitiveBroadcast = z2;
        p5m2.videoId = str;
        p5m2.playerId = j;
        p5m2.videoPositionMs = j52;
        p5m2.bufferDurationMs = j62;
        p5m2.segmentStartMs = j72;
        p5m2.segmentDurationMs = j82;
        p5m2.bandwidthEstimate = j2;
        p5m2.serverBandwidthBpsAggressive = j112;
        p5m2.serverBandwidthBpsMean = j102;
        p5m2.serverBandwidthBpsConservative = j92;
        p5m2.clientBandwidthBps = j4;
        p5m2.currentBitrate = i5;
        p5m2.currentQualityLabel = str5;
        p5m2.nextBitrate = i2;
        p5m2.nextQualityLabel = str4;
        p5m2.highestFormatQualityLabelFromManifest = str7;
        p5m2.constraintFormatBitrate = i6;
        p5m2.constraintFormatQualityLabel = str6;
        p5m2.formats = c6pdArr2;
        p5m2.decisionReasons = strA012;
        p5m2.decisionReasonDetails = strA033;
        p5m2.constraintWidth = i11;
        p5m2.constraintReasons = strA002;
        p5m2.formatBandwidthEstimates = strA0322;
        p5m2.currentWidth = i12;
        p5m2.nextWidth = i13;
        p5m2.currentFormatId = str10;
        p5m2.nextFormatId = str11;
        p5m2.isAudioAbrDecision = z3;
        p5m2.isPrefetch = z4;
        p5m2.isBufferFalling = false;
        p5m2.bandwidthConfidencePct = i;
        p5m2.bandwidthEstimateConfBased = j3;
        p5m2.minViewportDimension = i142;
        p5m2.formatMos = fA00;
        p5m2.playerOrigin = str122;
        p5m2.dataConnectionQuality = str132;
        p5m2.isWifi = z62;
        p5m2.fbEncodingTag = str14;
        p5m2.fbTagsetUsed = str152;
        p5m2.fbManifestExperiment = str162;
        p5m2.fbManifestTimestamp = str172;
        p5m2.maxNextBitrate = i4;
        p5m2.nextEffectiveBitrate = i3;
        p5m2.vpSessionId = str182;
        p5m2.playbackSpeed = f2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        vpsEventCallback.ADL(p5m2);
    }
}
