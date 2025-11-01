package p000X;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.traffic.constants.BweAnnotationRequestType;
import com.facebook.traffic.knob.DebugStrOptions;
import com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckEndEvent;
import com.facebook.video.heroplayer.ipc.FirstDataSegmentCacheCheckStartEvent;
import com.facebook.video.heroplayer.ipc.HttpTransferRequestedEvent;
import com.google.common.base.Supplier;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.6g7 */
/* loaded from: classes4.dex */
public final class C139576g7 implements InterfaceC165187nV {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public long A0N;
    public long A0O;
    public long A0P;
    public long A0Q;
    public long A0R;
    public EnumC139586g8 A0S;
    public EnumC132956Mw A0T;
    public IOException A0U;
    public Long A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public int A0s;
    public int A0t;
    public int A0u;
    public int A0v;
    public long A0w;
    public long A0x;
    public Long A0y;
    public String A0z;
    public String A10;
    public String A11;
    public boolean A12;
    public final InterfaceC56114RwE A13;
    public final InterfaceC56114RwE A14;
    public final InterfaceC55707Rn8 A15;
    public final boolean A16;
    public final int A17;
    public final int A18;
    public final InterfaceC111315Jt A19;
    public final VpsEventCallback A1A;
    public final EnumC115975cr A1B;
    public final InterfaceC165427nw A1C;
    public final Supplier A1D;
    public final String A1E;
    public final String A1F;
    public final String A1G;
    public final String A1H;
    public final String A1I;
    public final String A1J;
    public final String A1K;
    public final AtomicBoolean A1L;
    public final AtomicBoolean A1M;
    public final boolean A1N;
    public final boolean A1O;
    public final boolean A1P;

    public C139576g7(InterfaceC56114RwE interfaceC56114RwE, InterfaceC56114RwE interfaceC56114RwE2, VpsEventCallback vpsEventCallback, EnumC132956Mw enumC132956Mw, InterfaceC55707Rn8 interfaceC55707Rn8, C139526g2 c139526g2, InterfaceC165427nw interfaceC165427nw, Supplier supplier, String str, String str2, String str3, String str4, String str5, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C24750yX.A0G(c139526g2, 1);
        C24750yX.A0G(str2, 7);
        C24750yX.A0G(atomicBoolean, 8);
        C24750yX.A0G(atomicBoolean2, 9);
        C24750yX.A0G(interfaceC55707Rn8, 27);
        this.A1D = supplier;
        this.A1H = str;
        this.A18 = i;
        this.A1A = vpsEventCallback;
        this.A0o = z;
        this.A1I = str2;
        this.A1L = atomicBoolean;
        this.A1M = atomicBoolean2;
        this.A1G = str3;
        InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
        C24750yX.A0D(interfaceC111315Jt);
        this.A19 = interfaceC111315Jt;
        String str6 = c139526g2.A08;
        C24750yX.A0C(str6);
        this.A1J = str6;
        String str7 = c139526g2.A04;
        this.A0d = str7 == null ? "" : str7;
        this.A0e = c139526g2.A05;
        this.A05 = -1;
        this.A0R = -1L;
        this.A0F = -1L;
        this.A0G = -1L;
        this.A0H = -1L;
        this.A0I = -1L;
        this.A0v = -2;
        this.A13 = interfaceC56114RwE;
        this.A14 = interfaceC56114RwE2;
        this.A0S = EnumC139586g8.NOT_APPLY;
        this.A0T = enumC132956Mw;
        this.A1O = z2;
        this.A1P = z3;
        this.A0q = z4;
        this.A1C = interfaceC165427nw;
        this.A0j = z5;
        this.A0k = z6;
        this.A0m = z7;
        this.A16 = z8;
        this.A1N = z9;
        this.A1E = str4;
        this.A1F = c139526g2.A02.name();
        this.A17 = i2;
        this.A1K = str5;
        this.A15 = interfaceC55707Rn8;
        this.A1B = c139526g2.A00;
    }

    private final HashMap A00() {
        HashMap map = new HashMap();
        String str = this.A0h;
        if (str == null) {
            str = "<null>";
        }
        map.put("url", str);
        map.put("predicted_number", Integer.valueOf(this.A04));
        map.put("tigon_transaction_id", Integer.valueOf(this.A0u));
        return map;
    }

    public static final Map A01(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            AbstractC93754aD.A1Q((Map.Entry) itA12.next(), linkedHashMap);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C03S.A00(linkedHashMap.size()));
        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) itA10.next();
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC93734aB.A1a(arrayListA1R, it);
            }
            linkedHashMap2.put(key, arrayListA1R);
        }
        return C05A.A0A(linkedHashMap2);
    }

    private final void A02() throws UnsupportedEncodingException {
        Number number;
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null) {
            IOException iOException = this.A0U;
            EnumC132956Mw enumC132956Mw = this.A0T;
            String message = iOException != null ? iOException.getMessage() : "";
            long j = this.A0O;
            String str = this.A1J;
            Supplier supplier = this.A1D;
            long jLongValue = 0;
            if (supplier.get() != null && (number = (Number) supplier.get()) != null) {
                jLongValue = number.longValue();
            }
            String strA00 = C5M8.A00(this.A0h);
            boolean z = this.A0o;
            String str2 = this.A1I;
            int i = this.A09;
            EnumC139586g8 enumC139586g8 = this.A0S;
            boolean z2 = this.A1L.get();
            boolean z3 = this.A1M.get();
            String str3 = this.A0d;
            String str4 = str3;
            if (str3 == null) {
                str4 = "";
            }
            long j2 = this.A0B;
            long j3 = this.A0C;
            if (enumC132956Mw == null) {
                enumC132956Mw = EnumC132956Mw.UNKNOWN;
            }
            int i2 = enumC132956Mw.value;
            long j4 = this.A0K;
            int i3 = this.A08;
            String str5 = this.A1G;
            String str6 = this.A0g;
            String str7 = str6;
            if (str6 == null) {
                str7 = "";
            }
            int i4 = this.A06;
            long j5 = this.A0A;
            boolean z4 = this.A0l;
            int i5 = this.A00;
            long j6 = this.A0L;
            long j7 = this.A0M;
            boolean z5 = this.A1O;
            boolean z6 = this.A1P;
            boolean z7 = this.A0q;
            String str8 = this.A0X;
            String str9 = str8 != null ? str8 : "";
            long j8 = this.A0Q;
            long j9 = this.A0F;
            long j10 = this.A0G;
            long j11 = this.A0H;
            int i6 = this.A01;
            long j12 = this.A0E;
            String str10 = this.A0e;
            boolean z8 = this.A0j;
            boolean z9 = this.A0k;
            boolean z10 = this.A0p;
            boolean z11 = this.A0i;
            boolean z12 = this.A0m;
            boolean z13 = this.A12;
            boolean z14 = this.A0n;
            int i7 = this.A07;
            int i8 = this.A04;
            long j13 = this.A0I;
            String str11 = this.A1E;
            long j14 = this.A0w;
            String str12 = this.A1F;
            int i9 = this.A0t;
            long j15 = this.A0D;
            int i10 = this.A03;
            int i11 = this.A05;
            String str13 = this.A0a;
            String str14 = this.A0b;
            String str15 = this.A0Z;
            String str16 = this.A0c;
            String str17 = this.A1H;
            int i12 = this.A18;
            String str18 = this.A1K;
            int i13 = this.A0s;
            HttpTransferRequestedEvent httpTransferRequestedEvent = new HttpTransferRequestedEvent(EnumC132206Jy.A0G);
            httpTransferRequestedEvent.timeMs = j;
            httpTransferRequestedEvent.videoId = str;
            httpTransferRequestedEvent.playerId = jLongValue;
            httpTransferRequestedEvent.url = strA00;
            httpTransferRequestedEvent.exceptionMessage = message;
            httpTransferRequestedEvent.isPrefetch = z;
            httpTransferRequestedEvent.prefetchSource = str2;
            httpTransferRequestedEvent.transferSeqNum = i;
            httpTransferRequestedEvent.cacheType = enumC139586g8;
            httpTransferRequestedEvent.isFirstTimePlay = z2;
            httpTransferRequestedEvent.isInWarmup = z3;
            httpTransferRequestedEvent.playOrigin = str4;
            httpTransferRequestedEvent.playSubOrigin = str10;
            httpTransferRequestedEvent.startingByteOffset = j2;
            httpTransferRequestedEvent.requestedLength = j3;
            httpTransferRequestedEvent.streamType = i2;
            httpTransferRequestedEvent.segmentStartMs = j4;
            httpTransferRequestedEvent.segmentDurationMs = i3;
            httpTransferRequestedEvent.dataSourceFactory = str5;
            httpTransferRequestedEvent.qualityLabel = str7;
            httpTransferRequestedEvent.networkPriority = i4;
            httpTransferRequestedEvent.avgBitrate = j5;
            httpTransferRequestedEvent.isLowestBitrate = z4;
            httpTransferRequestedEvent.bufferedDurationMs = i5;
            httpTransferRequestedEvent.startVideoBandwidth = j6;
            httpTransferRequestedEvent.startVideoTTFB = j7;
            httpTransferRequestedEvent.isSpherical = z5;
            httpTransferRequestedEvent.isSponsored = z6;
            httpTransferRequestedEvent.isTemplatedManifest = z7;
            httpTransferRequestedEvent.videoBandwidthEstimateStr = str9;
            httpTransferRequestedEvent.upstreamTTFB = j8;
            httpTransferRequestedEvent.manifestFirstSegmentStartTs = j9;
            httpTransferRequestedEvent.manifestLastSegmentEndTs = j10;
            httpTransferRequestedEvent.manifestNumSegments = j11;
            httpTransferRequestedEvent.bufferedDurationMsAtDataSpecCreation = i6;
            httpTransferRequestedEvent.dataSpecCreationTimeMs = j12;
            httpTransferRequestedEvent.isFBMS = z8;
            httpTransferRequestedEvent.isFbPredictiveDASH = z9;
            httpTransferRequestedEvent.isSkipAheadChunk = z10;
            httpTransferRequestedEvent.inRewoundState = z11;
            httpTransferRequestedEvent.isManifestDynamic = z12;
            httpTransferRequestedEvent.isChunkedTransfer = z13;
            httpTransferRequestedEvent.isPredictedURL = z14;
            httpTransferRequestedEvent.expectedPredictedNumber = i8;
            httpTransferRequestedEvent.predictedNumberMapping = i7;
            httpTransferRequestedEvent.numSegmentsToEndOfManifest = j13;
            httpTransferRequestedEvent.codec = str11;
            httpTransferRequestedEvent.cdnResponseTime = j14;
            httpTransferRequestedEvent.contentType = str12;
            httpTransferRequestedEvent.latestSegmentId = i9;
            httpTransferRequestedEvent.confidenceBasedBitrateEstimate = j15;
            httpTransferRequestedEvent.confidencePctForBitrateEstimate = i10;
            httpTransferRequestedEvent.minimumLoadPositionMs = i11;
            httpTransferRequestedEvent.oneReqWave = str13;
            httpTransferRequestedEvent.oneResWave = str14;
            httpTransferRequestedEvent.oneObserved = str15;
            httpTransferRequestedEvent.oneVariant = str16;
            httpTransferRequestedEvent.playerType = str17;
            httpTransferRequestedEvent.positionInUnit = i12;
            httpTransferRequestedEvent.vpSessionId = str18;
            httpTransferRequestedEvent.firstChunkSize = i13;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(httpTransferRequestedEvent);
        }
    }

    private final void A03(long j) throws UnsupportedEncodingException {
        Number number;
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null) {
            long j2 = this.A0J;
            long jLongValue = 0;
            if (j2 <= 0) {
                j2 = this.A0O;
            }
            IOException iOException = this.A0U;
            EnumC132956Mw enumC132956Mw = this.A0T;
            String message = iOException != null ? iOException.getMessage() : "";
            String str = this.A1J;
            Supplier supplier = this.A1D;
            if (supplier.get() != null && (number = (Number) supplier.get()) != null) {
                jLongValue = number.longValue();
            }
            String strA00 = C5M8.A00(this.A0h);
            boolean z = this.A0o;
            String str2 = this.A1I;
            long j3 = this.A0O;
            long jMax = (long) Math.max(j2 - j3, -1.0d);
            long jMax2 = (long) Math.max(this.A0P - j3, -1.0d);
            int i = this.A09;
            EnumC139586g8 enumC139586g8 = this.A0S;
            boolean z2 = this.A1L.get();
            boolean z3 = this.A1M.get();
            String str3 = this.A0d;
            long j4 = this.A0B;
            long j5 = this.A0C;
            if (enumC132956Mw == null) {
                enumC132956Mw = EnumC132956Mw.UNKNOWN;
            }
            int i2 = enumC132956Mw.value;
            long j6 = this.A0K;
            int i3 = this.A08;
            String str4 = this.A1G;
            String str5 = this.A0g;
            String str6 = this.A0z;
            int i4 = this.A06;
            long j7 = this.A0A;
            boolean z4 = this.A0l;
            int i5 = this.A00;
            long j8 = this.A0L;
            long j9 = this.A0M;
            boolean z5 = this.A1O;
            boolean z6 = this.A1P;
            boolean z7 = this.A0q;
            String str7 = this.A0X;
            long j10 = this.A0Q;
            String str8 = this.A0W;
            long j11 = this.A0F;
            long j12 = this.A0G;
            long j13 = this.A0H;
            int i6 = this.A01;
            long j14 = this.A0E;
            String str9 = this.A0e;
            boolean z8 = this.A0j;
            boolean z9 = this.A0k;
            boolean z10 = this.A0p;
            boolean z11 = this.A0i;
            boolean z12 = this.A0m;
            boolean z13 = this.A12;
            boolean z14 = this.A0n;
            int i7 = this.A07;
            int i8 = this.A04;
            long j15 = this.A0I;
            String str10 = this.A10;
            String str11 = this.A11;
            String str12 = this.A1E;
            long j16 = this.A0w;
            String str13 = this.A1F;
            int i9 = this.A0t;
            long j17 = this.A0D;
            int i10 = this.A03;
            int i11 = this.A05;
            String str14 = this.A0a;
            String str15 = this.A0b;
            String str16 = this.A0Z;
            String str17 = this.A0c;
            String str18 = this.A1H;
            int i12 = this.A18;
            String str19 = this.A1K;
            int i13 = this.A0s;
            Long l = this.A0y;
            Long l2 = this.A0V;
            C154947Li c154947Li = new C154947Li(EnumC132206Jy.A0H);
            c154947Li.timeMs = j;
            c154947Li.videoId = str;
            c154947Li.playerId = jLongValue;
            c154947Li.url = strA00;
            c154947Li.exceptionMessage = message;
            c154947Li.isPrefetch = z;
            c154947Li.prefetchSource = str2;
            c154947Li.requestQueueDurationMs = jMax;
            c154947Li.transferStartDurationMs = jMax2;
            c154947Li.transferSeqNum = i;
            c154947Li.cacheType = enumC139586g8;
            c154947Li.isFirstTimePlay = z2;
            c154947Li.isInWarmup = z3;
            c154947Li.playOrigin = str3;
            c154947Li.playSubOrigin = str9;
            c154947Li.startingByteOffset = j4;
            c154947Li.requestedLength = j5;
            c154947Li.streamType = i2;
            c154947Li.segmentStartMs = j6;
            c154947Li.segmentDurationMs = i3;
            c154947Li.dataSourceFactory = str4;
            c154947Li.qualityLabel = str5;
            c154947Li.connectionQuality = str6;
            c154947Li.networkPriority = i4;
            c154947Li.avgBitrate = j7;
            c154947Li.isLowestBitrate = z4;
            c154947Li.bufferedDurationMs = i5;
            c154947Li.startVideoBandwidth = j8;
            c154947Li.startVideoTTFB = j9;
            c154947Li.isSpherical = z5;
            c154947Li.isSponsored = z6;
            c154947Li.isTemplatedManifest = z7;
            c154947Li.videoBandwidthEstimateStr = str7;
            c154947Li.upstreamTTFB = j10;
            c154947Li.tigonSessionId = null;
            c154947Li.tigonTransactionId = null;
            c154947Li.appNetSessionId = str8;
            c154947Li.manifestFirstSegmentStartTs = j11;
            c154947Li.manifestLastSegmentEndTs = j12;
            c154947Li.manifestNumSegments = j13;
            c154947Li.bufferedDurationMsAtDataSpecCreation = i6;
            c154947Li.dataSpecCreationTimeMs = j14;
            c154947Li.isFBMS = z8;
            c154947Li.isFbPredictiveDASH = z9;
            c154947Li.isSkipAheadChunk = z10;
            c154947Li.inRewoundState = z11;
            c154947Li.isManifestDynamic = z12;
            c154947Li.isChunkedTransfer = z13;
            c154947Li.isPredictedURL = z14;
            c154947Li.expectedPredictedNumber = i8;
            c154947Li.predictedNumberMapping = i7;
            c154947Li.numSegmentsToEndOfManifest = j15;
            c154947Li.edgeHit = str10;
            c154947Li.originHit = str11;
            c154947Li.codec = str12;
            c154947Li.cdnResponseTime = j16;
            c154947Li.contentType = str13;
            c154947Li.latestSegmentId = i9;
            c154947Li.confidenceBasedBitrateEstimate = j17;
            c154947Li.confidencePctForBitrateEstimate = i10;
            c154947Li.minimumLoadPositionMs = i11;
            c154947Li.oneReqWave = str14;
            c154947Li.oneResWave = str15;
            c154947Li.oneObserved = str16;
            c154947Li.oneVariant = str17;
            c154947Li.playerType = str18;
            c154947Li.positionInUnit = i12;
            c154947Li.vpSessionId = str19;
            c154947Li.firstChunkSize = i13;
            c154947Li.clientWallClockOffsetMs = l;
            c154947Li.contentLength = l2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(c154947Li);
        }
    }

    private final void A04(long j, boolean z) throws UnsupportedEncodingException {
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null) {
            long j2 = this.A0J;
            if (j2 <= 0) {
                j2 = this.A0O;
            }
            IOException iOException = this.A0U;
            EnumC132956Mw enumC132956Mw = this.A0T;
            String message = iOException != null ? C155127Mi.A00(iOException) ? "FAILOVER" : iOException.getMessage() : "";
            String str = this.A1J;
            Number number = (Number) this.A1D.get();
            long jLongValue = number != null ? number.longValue() : 0L;
            String strA00 = C5M8.A00(this.A0h);
            boolean z2 = this.A0o;
            String str2 = this.A1I;
            int i = this.A02;
            long j3 = this.A0O;
            long jMax = (long) Math.max(j2 - j3, -1.0d);
            long jMax2 = (long) Math.max(this.A0P - j3, -1.0d);
            long jMax3 = (long) Math.max(j - j3, -1.0d);
            int i2 = this.A09;
            EnumC139586g8 enumC139586g8 = this.A0S;
            boolean z3 = this.A1L.get();
            boolean z4 = this.A1M.get();
            String str3 = this.A0d;
            String str4 = str3;
            if (str3 == null) {
                str4 = "";
            }
            long j4 = this.A0B;
            long j5 = this.A0C;
            if (enumC132956Mw == null) {
                enumC132956Mw = EnumC132956Mw.UNKNOWN;
            }
            int i3 = enumC132956Mw.value;
            int i4 = this.A0v;
            long j6 = this.A0K;
            int i5 = this.A08;
            String str5 = this.A1G;
            String str6 = this.A0g;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = this.A0z;
            if (str7 == null) {
                str7 = "";
            }
            int i6 = this.A06;
            long j7 = this.A0A;
            boolean z5 = this.A0l;
            int i7 = this.A00;
            long j8 = this.A0L;
            long j9 = this.A0M;
            boolean z6 = this.A1O;
            boolean z7 = this.A1P;
            boolean z8 = this.A0q;
            String str8 = this.A0X;
            if (str8 == null) {
                str8 = "";
            }
            long j10 = this.A0Q;
            String str9 = this.A0W;
            long j11 = this.A0F;
            long j12 = this.A0G;
            long j13 = this.A0H;
            int i8 = this.A01;
            long j14 = this.A0E;
            String str10 = this.A0e;
            boolean z9 = this.A0j;
            boolean z10 = this.A0k;
            boolean z11 = this.A0p;
            boolean z12 = this.A0i;
            boolean z13 = this.A0m;
            boolean z14 = this.A12;
            boolean z15 = this.A0n;
            int i9 = this.A07;
            int i10 = this.A04;
            long j15 = this.A0I;
            String str11 = this.A10;
            if (str11 == null) {
                str11 = "";
            }
            String str12 = this.A11;
            if (str12 == null) {
                str12 = "";
            }
            String str13 = this.A1E;
            long j16 = this.A0w;
            String str14 = this.A1F;
            int i11 = this.A0t;
            long j17 = this.A0D;
            vpsEventCallback.ADL(new C139656gF(enumC139586g8, this.A1B, this.A0y, this.A0V, str, strA00, message, str2, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, this.A0a, this.A0b, this.A0Z, this.A0c, this.A1H, this.A1K, this.A0f, this.A0Y, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, this.A03, this.A05, this.A18, this.A0s, j, jLongValue, jMax, jMax2, jMax3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, (long) Math.max(this.A0x - this.A0O, -1.0d), this.A0R, z2, z3, z4, z5, z6, z7, z8, z, z9, z10, z11, z12, z13, z14, z15));
        }
    }

    private final void A05(HashMap map) {
        if (this.A0N == 0) {
            this.A0N = SystemClock.elapsedRealtime();
        }
        map.put("transfer_start_time_ms", Long.valueOf(this.A0P));
        map.put("request_start_time_ms", Long.valueOf(this.A0J));
        map.put("transfer_end_time_ms", Long.valueOf(this.A0N));
        map.put("transfer_end_lastcall_time_ms", Long.valueOf(SystemClock.elapsedRealtime()));
        map.put("first_chunk_transfer_end_time_ms", Long.valueOf(this.A0x));
        map.put("total_bytes", Integer.valueOf(this.A02));
    }

    public final void A06(long j) throws UnsupportedEncodingException {
        if (this.A0U == null) {
            A04(j, false);
        }
        HashMap mapA00 = A00();
        A05(mapA00);
        this.A15.BfW("transfer_end", "HttpTransferEventTracker", mapA00);
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
        int i2;
        EnumC132956Mw enumC132956Mw;
        this.A02 += i;
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null && (enumC132956Mw = this.A0T) == EnumC132956Mw.LIVE_VIDEO && this.A0r) {
            String str = this.A1J;
            String str2 = this.A0h;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = enumC132956Mw.name;
            vpsEventCallback.ADL(new SMY(str, str2, str3 != null ? str3 : "", i));
        }
        if (!this.A12 || (i2 = this.A0s) <= 0 || this.A02 < i2) {
            return;
        }
        this.A0x = SystemClock.elapsedRealtime();
    }

    @Override // p000X.InterfaceC165187nV
    public void C64(EnumC139586g8 enumC139586g8, long j, long j2, long j3) {
        C24750yX.A0G(enumC139586g8, 0);
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null) {
            EnumC132956Mw enumC132956Mw = this.A0T;
            String str = this.A1J;
            long jA0A = AbstractC93754aD.A0A((Number) this.A1D.get());
            if (enumC132956Mw == null) {
                enumC132956Mw = EnumC132956Mw.UNKNOWN;
            }
            int i = enumC132956Mw.value;
            FirstDataSegmentCacheCheckEndEvent firstDataSegmentCacheCheckEndEvent = new FirstDataSegmentCacheCheckEndEvent(EnumC132206Jy.A0B);
            firstDataSegmentCacheCheckEndEvent.videoId = str;
            firstDataSegmentCacheCheckEndEvent.playerId = jA0A;
            firstDataSegmentCacheCheckEndEvent.streamType = i;
            firstDataSegmentCacheCheckEndEvent.cacheType = enumC139586g8;
            firstDataSegmentCacheCheckEndEvent.startPos = j;
            firstDataSegmentCacheCheckEndEvent.requestLength = j2;
            firstDataSegmentCacheCheckEndEvent.readByteLength = j3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(firstDataSegmentCacheCheckEndEvent);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void C65(long j, long j2) {
        Number number;
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null) {
            EnumC132956Mw enumC132956Mw = this.A0T;
            Supplier supplier = this.A1D;
            long jLongValue = 0;
            if (supplier.get() != null && (number = (Number) supplier.get()) != null) {
                jLongValue = number.longValue();
            }
            String str = this.A1J;
            if (enumC132956Mw == null) {
                enumC132956Mw = EnumC132956Mw.UNKNOWN;
            }
            int i = enumC132956Mw.value;
            FirstDataSegmentCacheCheckStartEvent firstDataSegmentCacheCheckStartEvent = new FirstDataSegmentCacheCheckStartEvent(EnumC132206Jy.A0C);
            firstDataSegmentCacheCheckStartEvent.videoId = str;
            firstDataSegmentCacheCheckStartEvent.playerId = jLongValue;
            firstDataSegmentCacheCheckStartEvent.streamType = i;
            firstDataSegmentCacheCheckStartEvent.startPos = j;
            firstDataSegmentCacheCheckStartEvent.requestLength = j2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            vpsEventCallback.ADL(firstDataSegmentCacheCheckStartEvent);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CPp() {
        this.A0J = SystemClock.elapsedRealtime();
    }

    @Override // p000X.InterfaceC165187nV
    public void CbC() throws UnsupportedEncodingException {
        A04(SystemClock.elapsedRealtime(), true);
        HashMap mapA00 = A00();
        A05(mapA00);
        this.A15.BfW("transfer_cancelled", "HttpTransferEventTracker", mapA00);
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) throws UnsupportedEncodingException {
        A06(SystemClock.elapsedRealtime());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // p000X.InterfaceC165187nV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CbE(IOException iOException) throws NumberFormatException, UnsupportedEncodingException {
        int i;
        C24750yX.A0G(iOException, 0);
        this.A0U = iOException;
        if (iOException instanceof C127345zI) {
            C127345zI c127345zI = (C127345zI) iOException;
            Map map = c127345zI.headerFields;
            C24750yX.A0B(map);
            String strA01 = C158077bC.A01("x-fb-one", A01(map));
            if (strA01 != null) {
                try {
                    i = Integer.parseInt(strA01);
                } catch (NumberFormatException unused) {
                }
                this.A0b = String.valueOf(i);
                Map map2 = c127345zI.headerFields;
                C24750yX.A0B(map2);
                this.A0Z = String.valueOf(C158077bC.A02(A01(map2), this.A17));
                Map map3 = c127345zI.headerFields;
                C24750yX.A0B(map3);
                this.A0c = C158077bC.A01("x-fb-one-variant", A01(map3));
                if (c127345zI.responseCode == 416) {
                    this.A0V = Long.valueOf(AbstractC142016kf.A00(c127345zI.headerFields, false));
                }
            } else {
                i = Integer.MAX_VALUE;
                this.A0b = String.valueOf(i);
                Map map22 = c127345zI.headerFields;
                C24750yX.A0B(map22);
                this.A0Z = String.valueOf(C158077bC.A02(A01(map22), this.A17));
                Map map32 = c127345zI.headerFields;
                C24750yX.A0B(map32);
                this.A0c = C158077bC.A01("x-fb-one-variant", A01(map32));
                if (c127345zI.responseCode == 416) {
                }
            }
        }
        A04(SystemClock.elapsedRealtime(), false);
        HashMap mapA00 = A00();
        mapA00.put("error_message", iOException.getLocalizedMessage());
        A05(mapA00);
        this.A15.BfW("transfer_error", "HttpTransferEventTracker", mapA00);
    }

    @Override // p000X.InterfaceC162857jV
    public void CbH(String str, Object obj) {
        C24750yX.A0G(str, 0);
        try {
            if ("X-FB-Connection-Quality".equals(str)) {
                this.A0z = (String) obj;
                return;
            }
            if ("up-ttfb".equals(str) && obj != null) {
                this.A0Q = Long.parseLong((String) obj);
                return;
            }
            if ("x-fb-session-id".equals(str) && obj != null) {
                this.A0W = (String) obj;
                return;
            }
            if ("x-fb-edge-hit".equals(str) && obj != null) {
                this.A10 = (String) obj;
                return;
            }
            if ("x-fb-origin-hit".equals(str) && obj != null) {
                this.A11 = (String) obj;
                return;
            }
            if ("x-fb-response-time-ms".equals(str) && obj != null) {
                this.A0w = Long.parseLong((String) obj);
                return;
            }
            if ("x-fb-dynamic-latest-segment-id".equals(str) && obj != null) {
                this.A0t = Integer.parseInt((String) obj);
                return;
            }
            if ("x-fb-dynamic-predictive-response-chunk-size".equalsIgnoreCase(str) && obj != null) {
                this.A0s = Integer.parseInt((String) obj);
            } else {
                if (!"x-fb-dynamic-client-wallclock-offset-ms".equalsIgnoreCase(str) || obj == null) {
                    return;
                }
                this.A0y = C18O.A0c((String) obj);
            }
        } catch (NumberFormatException unused) {
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbJ(C6OB c6ob, EnumC139586g8 enumC139586g8) throws UnsupportedEncodingException {
        String str;
        VideoBandwidthEstimate bandwidthEstimate;
        EnumC132956Mw enumC132956MwA00;
        C24750yX.A0G(c6ob, 0);
        C24750yX.A0G(enumC139586g8, 1);
        Uri uri = c6ob.A06;
        String string = uri.toString();
        C24750yX.A0C(string);
        String host = uri.getHost();
        long j = C6OD.A00(c6ob).A07;
        int i = C6OD.A00(c6ob).A06;
        long j2 = c6ob.A04;
        long j3 = c6ob.A03;
        String str2 = C6OD.A00(c6ob).A0L;
        int i2 = C6OD.A00(c6ob).A04;
        long j4 = C6OD.A00(c6ob).A09;
        boolean z = C6OD.A00(c6ob).A0T;
        int i3 = C6OD.A00(c6ob).A00;
        C6OE c6oe = C6OD.A00(c6ob).A0H;
        C24750yX.A0B(c6oe);
        long j5 = C6OD.A00(c6ob).A0B;
        int i4 = C6OD.A00(c6ob).A08;
        boolean z2 = C6OD.A00(c6ob).A0V;
        boolean z3 = C6OD.A00(c6ob).A0R;
        boolean z4 = C6OD.A00(c6ob).A0U;
        int i5 = C6OD.A00(c6ob).A05;
        long j6 = C6OD.A00(c6ob).A0C;
        long j7 = C6OD.A00(c6ob).A0E;
        long j8 = C6OD.A00(c6ob).A0A;
        int i6 = C6OD.A00(c6ob).A01;
        int i7 = C6OD.A00(c6ob).A03;
        long j9 = C6OD.A00(c6ob).A0F;
        Map map = C6OD.A00(c6ob).A0P;
        C24750yX.A0B(map);
        try {
            AbstractC115865ce.A01("HttpTransferEventTracker.onTransferRequested");
            this.A0h = string;
            this.A0O = SystemClock.elapsedRealtime();
            this.A0R = j9;
            this.A0C = j3 >= 0 ? j3 : 0L;
            if (this.A0T == EnumC132956Mw.DASH_UNKNOWN && i4 != -1) {
                this.A0T = EnumC132956Mw.A00(i4);
            }
            this.A0P = 0L;
            this.A0J = -1L;
            this.A0N = 0L;
            this.A02 = 0;
            this.A0K = j;
            this.A08 = i;
            this.A09++;
            this.A0U = null;
            this.A0V = null;
            this.A0S = enumC139586g8;
            this.A0B = j2;
            this.A0g = str2;
            this.A06 = i2;
            this.A0A = j4;
            this.A0l = z;
            this.A0p = z2;
            this.A0i = z3;
            this.A0n = z4;
            this.A07 = i5;
            this.A04 = (int) j6;
            this.A0I = j7;
            this.A0D = j8;
            this.A03 = i6;
            this.A05 = i7;
            if (j5 < 0) {
                this.A00 = i3;
            } else {
                int i8 = i3 - ((int) (this.A0O - j5));
                this.A00 = i8;
                if (i8 < 0) {
                    this.A00 = 0;
                }
            }
            this.A01 = i3;
            this.A0E = j5;
            InterfaceC56114RwE interfaceC56114RwE = this.A13;
            if (interfaceC56114RwE != null) {
                boolean z5 = c6oe.A03;
                if (interfaceC56114RwE instanceof C139566g6) {
                    InterfaceC164157lg bandwidthEstimate2 = ((C139566g6) interfaceC56114RwE).A03.getBandwidthEstimate();
                    C24750yX.A0K(bandwidthEstimate2, "null cannot be cast to non-null type com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate");
                    bandwidthEstimate = (VideoBandwidthEstimate) bandwidthEstimate2;
                } else if (interfaceC56114RwE instanceof C116035cz) {
                    bandwidthEstimate = ((C116035cz) interfaceC56114RwE).getBandwidthEstimate();
                }
                this.A0X = bandwidthEstimate.toString();
                this.A0L = bandwidthEstimate.bandwidthBps;
                this.A0M = bandwidthEstimate.ttfbMs;
                InterfaceC56114RwE interfaceC56114RwE2 = this.A14;
                if (interfaceC56114RwE2 instanceof C139566g6) {
                    C139566g6 c139566g6 = (C139566g6) interfaceC56114RwE2;
                    InterfaceC164157lg bandwidthEstimate3 = c139566g6.getBandwidthEstimate();
                    if (bandwidthEstimate3 instanceof C158587cC) {
                        C158587cC c158587cC = (C158587cC) bandwidthEstimate3;
                        long jA07 = AbstractC93734aB.A07(c158587cC.getEstimatedBitrate(j3, 30, host));
                        long estimatedBitrate = c158587cC.getEstimatedBitrate(j3, 50, host) / 1000;
                        long estimatedBitrate2 = c158587cC.getEstimatedBitrate(j3, 75, host) / 1000;
                        String str3 = c139566g6.A09;
                        String strA0Y = AbstractC10760Rg.A0Y(AbstractC10760Rg.A0Y(AbstractC10760Rg.A0W(", ss_bwe_c30=", jA07), estimatedBitrate, ", ss_bwe_c50="), estimatedBitrate2, ", ss_bwe_c75=");
                        if (str3 != null && str3.length() != 0) {
                            strA0Y = AbstractC10760Rg.A0k(strA0Y, ", raw=", str3);
                        }
                        this.A0X = AbstractC10760Rg.A0Z(this.A0X, strA0Y);
                    }
                }
                if (this.A16 && ((enumC132956MwA00 = EnumC132956Mw.A00(i4)) == EnumC132956Mw.DASH_VIDEO || enumC132956MwA00 == EnumC132956Mw.PROGRESSIVE || enumC132956MwA00 == EnumC132956Mw.LIVE_VIDEO)) {
                    StringBuilder sbA0o = AnonymousClass001.A0o(", itbe=");
                    BweAnnotationRequestType bweAnnotationRequestType = z5 ? BweAnnotationRequestType.ANDROID_PREFETCH_VIDEO : BweAnnotationRequestType.ANDROID_PLAYING_VIDEO;
                    if (host == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String value = bweAnnotationRequestType.getValue();
                    C24750yX.A0C(value);
                    InterfaceC164157lg inbandBandwidthEstimate = interfaceC56114RwE.getInbandBandwidthEstimate(host, value);
                    C24750yX.A0K(inbandBandwidthEstimate, "null cannot be cast to non-null type com.facebook.exoplayer.bandwidthestimator.estimate.InbandBandwidthEstimate");
                    String debugStr = ((C116045d2) inbandBandwidthEstimate).A00.getDebugStr(new DebugStrOptions(AnonymousClass001.A0x()));
                    C24750yX.A0C(debugStr);
                    sbA0o.append(debugStr);
                    this.A0X = AnonymousClass001.A0Z(sbA0o, this.A0X, AnonymousClass001.A0k());
                }
            } else {
                this.A0L = -1L;
                this.A0M = -1L;
                this.A0X = "";
            }
            this.A0o = c6oe.A03;
            this.A0Q = 0L;
            this.A0W = null;
            this.A0F = -1L;
            this.A0G = -1L;
            this.A0H = -1L;
            this.A0a = null;
            this.A0b = null;
            this.A0Z = null;
            this.A0c = null;
            this.A0Y = null;
            this.A0f = null;
            if (map.containsKey("os_param")) {
                this.A0a = AnonymousClass001.A0c("os_param", map);
                String str4 = this.A0h;
                if (!AbstractC18130li.A0V(str4 != null ? str4 : "", "os_param", false) && (str = this.A0a) != null && str.length() != 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(this.A0h);
                    sbA0k.append('&');
                    sbA0k.append(C158077bC.A00);
                    sbA0k.append(".OS_PARAM=");
                    this.A0h = AnonymousClass001.A0e(this.A0a, sbA0k);
                }
            }
            if (map.containsKey("x-fb-psid")) {
                this.A0f = AnonymousClass001.A0c("x-fb-psid", map);
            }
            this.A15.BfW("transfer_requested", "HttpTransferEventTracker", A00());
            AbstractC115865ce.A00();
            if (this.A1N && this.A0K == 0) {
                A02();
            }
        } catch (Throwable th) {
            AbstractC115865ce.A00();
            throw th;
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) throws UnsupportedEncodingException {
        C24750yX.A0G(c6ob, 1);
        this.A12 = this.A12;
        this.A0P = SystemClock.elapsedRealtime();
        if (c6ob.A07 != null) {
            this.A0v = C6OD.A00(c6ob).A08;
        }
        if (this.A1N && this.A0K == 0) {
            A03(this.A0P);
        }
        String str = this.A0h;
        EnumC132956Mw enumC132956Mw = this.A0T;
        VpsEventCallback vpsEventCallback = this.A1A;
        if (vpsEventCallback != null && str != null && enumC132956Mw != null && enumC132956Mw == EnumC132956Mw.LIVE_MANIFEST && this.A0r) {
            vpsEventCallback.ADL(new SMX(this.A1J, str, enumC132956Mw.name, System.currentTimeMillis()));
        }
        this.A15.BfW("transfer_start", "HttpTransferEventTracker", A00());
    }

    @Override // p000X.InterfaceC165187nV
    public void Cxk(long j) {
        this.A0V = Long.valueOf(j);
    }

    @Override // p000X.InterfaceC165187nV
    public void Cyb(String str) {
        C24750yX.A0G(str, 0);
        this.A0Y = str;
    }

    @Override // p000X.InterfaceC165187nV
    public void D5W(int i) {
        this.A0u = i;
    }
}
