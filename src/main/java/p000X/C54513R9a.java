package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.constants.BweAnnotationRequestType;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.R9a, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54513R9a implements InterfaceC55986Rtn {
    public Handler A00;
    public C116035cz A01;
    public InterfaceC55707Rn8 A02;
    public AbstractC51026Oik A03;
    public C53751QaI A04;
    public R4E A05;
    public InterfaceC56114RwE A06;
    public C116065d4 A07;
    public InterfaceC1518278m A08;
    public final Context A09;
    public final C115835cb A0A;
    public final InterfaceC119595kQ A0B;
    public final C115905cj A0C;
    public final InterfaceC162137iF A0D;
    public final C115825ca A0E;
    public final C132146Js A0F;
    public final C115755cT A0G;
    public final ServiceEventCallbackImpl A0H;
    public final C6K5 A0I;
    public final InterfaceC55814RqA A0J;
    public final HeroPlayerSetting A0K;
    public final InterfaceC165427nw A0L;
    public final Map A0M;
    public final AtomicBoolean A0N;
    public final AtomicBoolean A0O;

    public C54513R9a(Context context, Handler handler, C116265dO c116265dO, InterfaceC55707Rn8 interfaceC55707Rn8, C132146Js c132146Js, C115875cf c115875cf, ServiceEventCallbackImpl serviceEventCallbackImpl, R4E r4e, InterfaceC55814RqA interfaceC55814RqA, Map map, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        HeroPlayerSetting heroPlayerSetting = c115875cf.A06;
        AtomicReference atomicReference = c115875cf.A09;
        C115755cT c115755cT = (C115755cT) atomicReference.get();
        InterfaceC165427nw interfaceC165427nw = c115875cf.A07;
        C6K5 c6k5 = new C6K5(context, c116265dO, interfaceC55707Rn8, c115755cT, serviceEventCallbackImpl, heroPlayerSetting, interfaceC165427nw);
        this.A09 = context;
        this.A0M = map;
        this.A0K = heroPlayerSetting;
        this.A0G = (C115755cT) atomicReference.get();
        this.A0L = interfaceC165427nw;
        this.A0E = c115875cf.A03;
        this.A0A = c115875cf.A01;
        this.A0C = c115875cf.A00;
        this.A0B = c115875cf.A02;
        this.A0H = serviceEventCallbackImpl;
        this.A02 = interfaceC55707Rn8;
        this.A0I = c6k5;
        this.A00 = handler;
        this.A0J = interfaceC55814RqA;
        this.A0O = atomicBoolean;
        this.A0N = atomicBoolean2;
        this.A05 = r4e;
        this.A0F = c132146Js;
        if (heroPlayerSetting.gen.enable_m3m_live_relative_time_migration) {
            this.A04 = new C53751QaI(0);
        }
        this.A03 = c115875cf.A04;
        this.A0D = new C115935cn();
    }

    public static long A00(C132016Je c132016Je, C7QL c7ql, C54513R9a c54513R9a) {
        boolean z = false;
        if (c7ql != null) {
            VideoBandwidthEstimate bandwidthEstimate = c54513R9a.A01.getBandwidthEstimate();
            HeroPlayerSetting heroPlayerSetting = c54513R9a.A0K;
            int i = heroPlayerSetting.aggressiveEdgeLatencyForLsbConfPercentile;
            float estimatedThroughput = bandwidthEstimate.getEstimatedThroughput(i, c132016Je.A0R.A06 != null ? r0.getHost() : null) * heroPlayerSetting.bandwidthMultiplierForAggressiveEdgeLatency;
            List list = c7ql.A01;
            long jMax = -1;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jMax = Math.max(jMax, AbstractC50863Ofy.A0b(it).A03.A05);
                }
            }
            if (estimatedThroughput >= jMax) {
                z = true;
            }
        }
        C131986Jb c131986Jb = c132016Je.A0R;
        if (c131986Jb.A0R && z) {
            return c54513R9a.A0K.aggressiveEdgeLatencyOverrideForLSB;
        }
        long jMax2 = c54513R9a.A0K.liveDashEdgeLatencyMs;
        long j = c131986Jb.A03;
        if (j > 0) {
            jMax2 = Math.max(j, jMax2);
        }
        return (int) jMax2;
    }

    private C116015cw A01(C132016Je c132016Je) {
        C116015cw c116015cw = new C116015cw();
        C131986Jb c131986Jb = c132016Je.A0R;
        c116015cw.A0C = c131986Jb.A0T;
        c116015cw.A07 = c132016Je.A0X;
        c116015cw.A01 = c132016Je.A0S;
        c116015cw.A03 = c131986Jb.A0K;
        c116015cw.A0D = c131986Jb.A0U;
        c116015cw.A05 = c131986Jb.A0C;
        c116015cw.A06 = c131986Jb.A0D;
        Uri uri = c131986Jb.A06;
        if (uri != null) {
            c116015cw.A04 = uri.getHost();
        }
        c116015cw.A00 = EnumC115975cr.PREFETCH == c132016Je.A0P ? BweAnnotationRequestType.ANDROID_PREFETCH_VIDEO : BweAnnotationRequestType.ANDROID_PLAYING_VIDEO;
        return c116015cw;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C6L5 AYf() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 AZy(InterfaceC1518278m interfaceC1518278m, C132016Je c132016Je) {
        HeroPlayerSetting heroPlayerSetting = this.A0K;
        C115315be c115315be = heroPlayerSetting.abrSetting;
        if (!c115315be.enableMultiAudioSupport && !c115315be.liveEnableAudioIbrEvaluator) {
            return null;
        }
        C116015cw c116015cwA01 = A01(c132016Je);
        C115315be c115315be2 = heroPlayerSetting.abrSetting;
        C115825ca c115825ca = this.A0E;
        AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be2, c115825ca, this.A0D, c116015cwA01, true, false);
        return new C116065d4(this.A09, new C116035cz(this.A0L, abrContextAwareConfiguration), null, c116015cwA01, abrContextAwareConfiguration.getShouldEnableAudioIbrCache() ? new C115995cu(new C115945co(this.A0C.A01), null, c132016Je.A0P, c132016Je.A0R.A07, heroPlayerSetting) : null, this.A07, abrContextAwareConfiguration, interfaceC1518278m, c115825ca, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
    }

    @Override // p000X.InterfaceC55986Rtn
    public InterfaceC56114RwE Ab5() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 AiO() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55986Rtn
    public InterfaceC164887mv Awc(C132016Je c132016Je, C115285bb c115285bb, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, boolean z) {
        int i;
        int i2;
        int i3;
        Integer num = C0RG.A0C;
        int i4 = c115285bb.minBufferMs;
        int i5 = c115285bb.minRebufferMs;
        C115825ca c115825ca = this.A0E;
        C115835cb c115835cb = this.A0A;
        C115755cT c115755cT = this.A0G;
        C6L5 c6l5 = new C6L5();
        HeroPlayerSetting heroPlayerSetting = this.A0K;
        C115295bc c115295bc = heroPlayerSetting.intentBasedBufferingConfig;
        AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
        AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
        int i6 = heroPlayerSetting.playerWatermarkBeforePlayedMs;
        int i7 = heroPlayerSetting.playerWarmUpWatermarkMs;
        int iA07 = (int) AbstractC93734aB.A07(heroPlayerSetting.maxBufferDurationPausedLiveUs);
        boolean zA1W = C18O.A1W(c132016Je.A0R.A07, EnumC115985cs.GAMING);
        if (!zA1W || (i = c132016Je.A06) <= 0) {
            i = heroPlayerSetting.liveDashLowWatermarkMs;
        }
        if (!zA1W || (i2 = c132016Je.A05) <= 0) {
            i2 = heroPlayerSetting.liveDashHighWatermarkMs;
        }
        C6L3 c6l3 = new C6L3(c115755cT, c115295bc, C0RG.A00, atomicBooleanA1K, atomicBooleanA1K2, i6, i7, iA07, i, i2, true, false, false, false, heroPlayerSetting.useMinIntentBasedWatermarkBeforePlay);
        boolean z2 = heroPlayerSetting.livePrioritizeTimeOverSizeThresholds;
        boolean z3 = heroPlayerSetting.useHeroBufferSize;
        int i8 = heroPlayerSetting.videoBufferSize;
        int i9 = heroPlayerSetting.audioBufferSize;
        boolean zA01 = c132016Je.A01();
        boolean z4 = heroPlayerSetting.updateUnstallBufferDuringPlayback;
        boolean z5 = heroPlayerSetting.reportUnexpectedStopLoading;
        boolean z6 = heroPlayerSetting.forceMinWatermarkGreaterThanMinRebuffer;
        boolean z7 = heroPlayerSetting.useMaxOfLowWatermarkOrPrevHighWaterMarkWhenForced;
        boolean z8 = heroPlayerSetting.bypassGreaterThanMinRebufferWhenBeforePlay;
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            int i10 = c115275bZ.microStallThresholdMsToUseMinBuffer;
            if (i10 == 0) {
                i10 = heroPlayerSetting.microStallThresholdMsToUseMinBuffer;
            } else {
                i3 = -1;
                if (i10 > 0) {
                }
            }
            i3 = i10;
        } else {
            i3 = 0;
        }
        long j = i3;
        AbstractC116205dI.A05(c115755cT != null);
        return new C6L7(c6l5, c115835cb, c6l3, null, c115825ca, c115755cT, num, atomicBoolean, atomicBoolean2, i4, i5, -1, i8, i9, -1, 0L, j, z3, z2, false, z, zA01, z4, z5, z6, z7, z8, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0454 A[PHI: r50
      0x0454: PHI (r50v9 boolean) = (r50v2 boolean), (r50v10 boolean) binds: [B:87:0x0452, B:85:0x044e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x045a A[PHI: r50
      0x045a: PHI (r50v8 boolean) = (r50v2 boolean), (r50v9 boolean) binds: [B:87:0x0452, B:89:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x045e A[PHI: r50 r51
      0x045e: PHI (r50v3 boolean) = (r50v8 boolean), (r50v9 boolean) binds: [B:91:0x045c, B:89:0x0458] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r51v1 boolean) = (r51v6 boolean), (r51v7 boolean) binds: [B:91:0x045c, B:89:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0464 A[PHI: r50 r51
      0x0464: PHI (r50v7 boolean) = (r50v3 boolean), (r50v8 boolean) binds: [B:93:0x0462, B:91:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x0464: PHI (r51v5 boolean) = (r51v1 boolean), (r51v6 boolean) binds: [B:93:0x0462, B:91:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0468 A[PHI: r50 r51 r52
      0x0468: PHI (r50v6 boolean) = (r50v3 boolean), (r50v7 boolean) binds: [B:93:0x0462, B:95:0x0466] A[DONT_GENERATE, DONT_INLINE]
      0x0468: PHI (r51v4 boolean) = (r51v1 boolean), (r51v5 boolean) binds: [B:93:0x0462, B:95:0x0466] A[DONT_GENERATE, DONT_INLINE]
      0x0468: PHI (r52v4 boolean) = (r52v1 boolean), (r52v5 boolean) binds: [B:93:0x0462, B:95:0x0466] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x046e A[PHI: r50 r51 r52
      0x046e: PHI (r50v4 boolean) = (r50v6 boolean), (r50v7 boolean) binds: [B:97:0x046c, B:95:0x0466] A[DONT_GENERATE, DONT_INLINE]
      0x046e: PHI (r51v2 boolean) = (r51v4 boolean), (r51v5 boolean) binds: [B:97:0x046c, B:95:0x0466] A[DONT_GENERATE, DONT_INLINE]
      0x046e: PHI (r52v2 boolean) = (r52v4 boolean), (r52v5 boolean) binds: [B:97:0x046c, B:95:0x0466] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55986Rtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6N5 Ayg(C132926Mt c132926Mt) throws NumberFormatException, C52138Pcm, UnsupportedEncodingException {
        boolean z;
        boolean z2;
        C51832P5l c51832P5l;
        int i;
        R4C r4c;
        R4C r4c2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        C7QL c7ql;
        int size;
        int size2;
        long j;
        long j2;
        long j3;
        long j4;
        long jElapsedRealtime;
        boolean z17;
        boolean z18;
        String str;
        boolean z19;
        boolean z20;
        List list;
        C132946Mv c132946Mv = new C132946Mv();
        Supplier supplier = c132926Mt.A09;
        c132946Mv.A00 = supplier.get() != null ? AnonymousClass001.A07(supplier.get()) : 0L;
        C6NL c6nl = c132926Mt.A08;
        C132016Je c132016Je = c132926Mt.A05;
        RE8 re8 = new RE8(c132946Mv, 4);
        C6KA c6ka = c132926Mt.A02;
        HeroPlayerSetting heroPlayerSetting = this.A0K;
        if (heroPlayerSetting.updateParamOnGetManifestFetcher) {
            this.A0C.A00(heroPlayerSetting, this.A0M);
        }
        C115905cj c115905cj = this.A0C;
        C131986Jb c131986Jb = c132016Je.A0R;
        String str2 = c131986Jb.A0K;
        AtomicReference atomicReference = c115905cj.A03;
        Object obj = atomicReference.get();
        Preconditions.checkNotNull(obj);
        AbstractC52879Puz abstractC52879Puz = (AbstractC52879Puz) ((LruCache) obj).get(str2);
        if (abstractC52879Puz instanceof C51832P5l) {
            c51832P5l = (C51832P5l) abstractC52879Puz;
            if (c51832P5l.A0N && ((c51832P5l.A0M == C0RG.A00 && c51832P5l.A0E == null) || c51832P5l.A0M == C0RG.A01)) {
                if (!heroPlayerSetting.alwaysReuseManifestFetcher) {
                    c51832P5l.A0N = false;
                }
                String str3 = c131986Jb.A0C;
                if (!TextUtils.isEmpty(str3)) {
                    String str4 = c131986Jb.A0D;
                    C139576g7 c139576g7 = c51832P5l.A0A;
                    C24750yX.A0G(str3, 0);
                    c139576g7.A0d = str3;
                    c139576g7.A0e = str4;
                }
            } else {
                C6NL c6nl2 = c51832P5l.A01;
                if (c6nl2 == null || (c6nl != null && c6nl.A01 >= c6nl2.A01)) {
                    c6nl2 = c6nl;
                    z = false;
                    if (c6nl == null) {
                        z2 = false;
                    }
                    Context context = this.A09;
                    c51832P5l = new C51832P5l(context, c131986Jb.A06, this.A00, c115905cj.A01, this.A0B, this.A0H, new C139526g2(c132016Je.A0P, c131986Jb.A07, str2, c131986Jb.A0C, c131986Jb.A0D, c6nl2 == null ? c6nl2.A0I : "", c131986Jb.A0R, c132016Je.A0v), c115905cj.A02, heroPlayerSetting, c6nl2, re8, "", this.A0M, this.A0N, this.A0O, (int) A00(c132016Je, C6N8.A01(context, c6ka, new R9K(c132016Je, this), new R9U(c132016Je, this), c6nl2, false, heroPlayerSetting.onlyCheckForDecoderSupport, false, false), this), 0, false, false, z2);
                    Object obj2 = atomicReference.get();
                    Preconditions.checkNotNull(obj2);
                    ((LruCache) obj2).put(str2, c51832P5l);
                    if (!heroPlayerSetting.alwaysReuseManifestFetcher) {
                        c51832P5l.A0N = false;
                    }
                } else {
                    AbstractC103564sq.A02("HeroExo2LiveInitHelper", "Creating new fetcher with existing manifest from prev fetcher: %s", str2);
                    z = true;
                }
                C116035cz c116035cz = this.A01;
                Context context2 = this.A09;
                Uri uri = c131986Jb.A06;
                String host = uri != null ? uri.getHost() : null;
                C24750yX.A0G(c116035cz, 4);
                z2 = false;
                if (c6nl2 != null && heroPlayerSetting.maybeSkipInlineManifestForLSB && c132016Je.A0R.A0R) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i2 = heroPlayerSetting.maxTimeToSkipInlineManifestMs;
                    if ((i2 <= 0 || jCurrentTimeMillis <= c6nl2.A03 + i2) && ((i = heroPlayerSetting.minTimeToSkipInlineManifestMs) <= 0 || jCurrentTimeMillis >= c6nl2.A03 + i)) {
                        C7QL c7qlA01 = C6N8.A01(context2, c6ka, R9N.A00, R9X.A00, c6nl2, false, heroPlayerSetting.onlyCheckForDecoderSupport, false, false);
                        if (c7qlA01 != null) {
                            List list2 = c7qlA01.A01;
                            long jMax = -1;
                            if (list2 != null) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    jMax = Math.max(jMax, AbstractC50863Ofy.A0b(it).A03.A05);
                                }
                                if (jMax >= 0) {
                                    if (c116035cz.getBandwidthEstimate().getEstimatedThroughput(heroPlayerSetting.skipInlineManifestForLsbConfPercentile, host) * (z ? 0.4f : heroPlayerSetting.bandwidthMultiplierToSkipPrefetchedContent) >= jMax) {
                                        z2 = true;
                                    }
                                }
                            }
                        }
                    }
                }
                Context context3 = this.A09;
                c51832P5l = new C51832P5l(context3, c131986Jb.A06, this.A00, c115905cj.A01, this.A0B, this.A0H, new C139526g2(c132016Je.A0P, c131986Jb.A07, str2, c131986Jb.A0C, c131986Jb.A0D, c6nl2 == null ? c6nl2.A0I : "", c131986Jb.A0R, c132016Je.A0v), c115905cj.A02, heroPlayerSetting, c6nl2, re8, "", this.A0M, this.A0N, this.A0O, (int) A00(c132016Je, C6N8.A01(context3, c6ka, new R9K(c132016Je, this), new R9U(c132016Je, this), c6nl2, false, heroPlayerSetting.onlyCheckForDecoderSupport, false, false), this), 0, false, false, z2);
                Object obj22 = atomicReference.get();
                Preconditions.checkNotNull(obj22);
                ((LruCache) obj22).put(str2, c51832P5l);
                if (!heroPlayerSetting.alwaysReuseManifestFetcher) {
                }
            }
        }
        boolean z21 = heroPlayerSetting.enable404SegmentRemapping;
        if (z21 || heroPlayerSetting.enable204SegmentRemapping) {
            boolean z22 = heroPlayerSetting.enable204SegmentRemapping;
            int i3 = heroPlayerSetting.maxPredictedSegmentsToRemap;
            C52529Pow c52529Pow = new C52529Pow();
            c52529Pow.A02 = z21;
            c52529Pow.A01 = z22;
            c52529Pow.A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC55707Rn8 interfaceC55707Rn8 = this.A02;
            C24750yX.A0G(interfaceC55707Rn8, 2);
            r4c = new R4C();
            r4c.A00 = c52529Pow;
            r4c.A01 = interfaceC55707Rn8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4c2 = new R4C();
            r4c2.A00 = c52529Pow;
            r4c2.A01 = interfaceC55707Rn8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            r4c = null;
            r4c2 = null;
        }
        ServiceEventCallbackImpl serviceEventCallbackImpl = this.A0H;
        C131986Jb c131986Jb2 = c132016Je.A0R;
        String str5 = c131986Jb2.A0K;
        C52748Psj c52748Psj = new C52748Psj();
        c52748Psj.A00 = serviceEventCallbackImpl;
        c52748Psj.A01 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C6K5 c6k5 = this.A0I;
        RE8 re82 = new RE8(c132946Mv, 5);
        EnumC132956Mw enumC132956Mw = EnumC132956Mw.LIVE_VIDEO;
        C115915ck c115915ck = c115905cj.A01;
        C116035cz c116035cz2 = this.A01;
        InterfaceC56114RwE interfaceC56114RwE = this.A06;
        AtomicBoolean atomicBoolean = this.A0N;
        AtomicBoolean atomicBoolean2 = this.A0O;
        C54237Qyp c54237Qyp = new C54237Qyp(c116035cz2, interfaceC56114RwE, c115915ck, r4c, enumC132956Mw, c132016Je, c6k5, c6nl, re82, atomicBoolean, atomicBoolean2);
        C116035cz c116035cz3 = null;
        InterfaceC56114RwE interfaceC56114RwE2 = null;
        C54237Qyp c54237Qyp2 = new C54237Qyp(null, null, c115915ck, r4c2, EnumC132956Mw.LIVE_IMAGE, c132016Je, c6k5, c6nl, new RE8(c132946Mv, 6), atomicBoolean, atomicBoolean2);
        RE8 re83 = new RE8(c132946Mv, 7);
        EnumC132956Mw enumC132956Mw2 = EnumC132956Mw.LIVE_AUDIO;
        C115315be c115315be = heroPlayerSetting.abrSetting;
        if (c115315be.enableAudioBandwidthSamples) {
            c116035cz3 = c116035cz2;
            interfaceC56114RwE2 = interfaceC56114RwE;
        }
        C54237Qyp c54237Qyp3 = new C54237Qyp(c116035cz3, interfaceC56114RwE2, c115915ck, r4c2, enumC132956Mw2, c132016Je, c6k5, c6nl, re83, atomicBoolean, atomicBoolean2);
        C54237Qyp c54237Qyp4 = heroPlayerSetting.enableExplicitTextDataSourceCreation ? new C54237Qyp(null, null, c115915ck, null, EnumC132956Mw.LIVE_TEXT, c132016Je, c6k5, c6nl, new RE8(c132946Mv, 8), atomicBoolean, atomicBoolean2) : null;
        RE8 re84 = new RE8(c132946Mv, 9);
        EnumC132956Mw enumC132956Mw3 = EnumC132956Mw.DASH_UNKNOWN;
        if (c115315be.disableLiveDefaultDataSourceBwSamples) {
            c116035cz2 = null;
        }
        C54237Qyp c54237Qyp5 = new C54237Qyp(c116035cz2, interfaceC56114RwE, c115915ck, null, enumC132956Mw3, c132016Je, c6k5, c6nl, re84, atomicBoolean, atomicBoolean2);
        String str6 = c132016Je.A0Z;
        C52538Pp7 c52538Pp7 = new C52538Pp7();
        c52538Pp7.A00 = str6;
        c52538Pp7.A01 = str5;
        c52538Pp7.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C132106Jo c132106Jo = c132926Mt.A04;
        if (c132106Jo != null) {
            c132106Jo.A00 = true;
        }
        if (heroPlayerSetting.enablePreSeekToApi) {
            z3 = heroPlayerSetting.gen.disable_pre_seek_api ? false : true;
        }
        boolean z23 = heroPlayerSetting.continuouslyLoadFromPreSeekLocation;
        long j5 = heroPlayerSetting.minBufferForPreSeekMs * 1000;
        long j6 = heroPlayerSetting.stopRefreshingManifestNoPlaybackUpdateAfterTimeMs;
        boolean z24 = heroPlayerSetting.refreshManifestAfterInit;
        boolean z25 = heroPlayerSetting.isLiveTraceEnabled;
        boolean z26 = heroPlayerSetting.manifestErrorReportingExo2;
        boolean z27 = heroPlayerSetting.manifestMisalignmentReportingExo2;
        long j7 = c132016Je.A0J;
        if (j7 <= 0) {
            j7 = c131986Jb2.A03;
        }
        int i4 = (int) j7;
        long j8 = c132016Je.A0K;
        if (j8 <= 0) {
            j8 = c131986Jb2.A04;
        }
        int i5 = (int) j8;
        boolean z28 = heroPlayerSetting.parseAndAttachETagManifest;
        int i6 = heroPlayerSetting.minNumManifestForOutOfBoundsPDash;
        if (heroPlayerSetting.includeLiveTraceHeader) {
            z4 = c131986Jb2.A0S;
        }
        int i7 = heroPlayerSetting.maxTimeMsSinceRefreshPDash;
        boolean z29 = heroPlayerSetting.enableCDNDebugHeaders;
        boolean z30 = heroPlayerSetting.newDownstreamFormatChange;
        boolean z31 = heroPlayerSetting.refreshManifestOnPredictionRestriction;
        boolean z32 = heroPlayerSetting.enableReduceRetryBeforePlay;
        int i8 = heroPlayerSetting.minRetryCountBeforePlay;
        int i9 = heroPlayerSetting.maxSegmentsToPredict;
        int i10 = heroPlayerSetting.predictionMaxSegmentDurationMs;
        boolean z33 = heroPlayerSetting.preventJumpStaticManifest;
        boolean z34 = heroPlayerSetting.ignore404AfterStreamEnd;
        boolean z35 = heroPlayerSetting.allowPredictiveAlignment;
        int i11 = heroPlayerSetting.forceOneSemanticsWaveHandling;
        boolean z36 = heroPlayerSetting.enableRetryOnConnection;
        boolean z37 = heroPlayerSetting.disableLoadingRetryOnFatalError;
        boolean z38 = heroPlayerSetting.fixXmlParserError;
        boolean z39 = heroPlayerSetting.disableNetworkErrorCountInChunkSource;
        C115325bf c115325bf = heroPlayerSetting.predictiveDashSetting;
        C115345bh c115345bh = heroPlayerSetting.dynamicInfoSetting;
        C115365bj c115365bj = heroPlayerSetting.bandwidthEstimationSetting;
        boolean z40 = heroPlayerSetting.enableOneSemanticsLoaderRetry;
        int i12 = heroPlayerSetting.maxPredictedSegmentsToRemap;
        boolean z41 = heroPlayerSetting.enableFixTrackIndexOOB;
        boolean z42 = heroPlayerSetting.shouldAlwaysDo503Retry;
        boolean z43 = heroPlayerSetting.enableClockSync;
        boolean z44 = heroPlayerSetting.includePlaybackSessionIdHeader;
        if (heroPlayerSetting.enableE2ECDNTracing) {
            String str7 = c131986Jb2.A09;
            if (!TextUtils.isEmpty(heroPlayerSetting.broadcasterIdAllowlist)) {
                List listAsList = Arrays.asList(heroPlayerSetting.broadcasterIdAllowlist.split(";"));
                if (str7 == null || !listAsList.contains(str7)) {
                    z5 = heroPlayerSetting.enableServerSideForwardTracing && c132016Je.A0s;
                }
            }
        }
        boolean z45 = heroPlayerSetting.enablePredictedUrlTracing;
        boolean z46 = heroPlayerSetting.enableIsTextAdaptationSetNotFoundLogging;
        boolean z47 = heroPlayerSetting.disableTextTrackOnMissingTextTrack;
        int i13 = heroPlayerSetting.autogenSettings.maxAllowed503RetryCount;
        long j9 = heroPlayerSetting.advanceSegmentOnNetworkErrors;
        long j10 = heroPlayerSetting.maxSegmentsToAdvance;
        C115445br c115445br = heroPlayerSetting.gen;
        boolean z48 = c115445br.use_upgraded_manifest_processing_live;
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            z6 = c115275bZ.useLegacyLiveWindowCalculation;
            z7 = c115275bZ.useLiveConfigurationTargetOffset;
            z8 = c115275bZ.useLivePresentationOffset;
            z9 = c115275bZ.useOriginalDashGetAdjustedSeekPositionUs;
            z10 = c115275bZ.enableCopyDashRepresentationHolder;
        } else {
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
        }
        boolean z49 = heroPlayerSetting.enableCancelOngoingRequestPause;
        if (!c115445br.use_maybe_notify_primary_track_format_changed_2) {
            z11 = c115445br.use_maybe_notify_primary_track_format_changed_2_iglite;
        }
        boolean z50 = c115445br.enable_m3m_update_http_loading_priority;
        if (!c115445br.upgrade_seek_to_and_discard_downstream_media_chunks) {
            z12 = c115445br.upgrade_seek_to_and_discard_downstream_media_chunks_iglite;
        }
        int i14 = heroPlayerSetting.customizedLoaderThreadPriority;
        boolean z51 = c115445br.use_absolute_dash_timeline_for_live;
        boolean z52 = c115445br.skip_backward_manifest_check;
        boolean z53 = c115445br.enable_reset_predictive_counter;
        boolean z54 = c115445br.use_publish_frame_time_as_first_period_offset;
        C24750yX.A0G(c115325bf, 46);
        C24750yX.A0G(c115345bh, 47);
        C24750yX.A0G(c115365bj, 48);
        C7ZD c7zd = new C7ZD();
        c7zd.A0Y = z3;
        c7zd.A0K = z23;
        c7zd.A0D = j5;
        c7zd.A0E = j6;
        c7zd.A0m = z24;
        c7zd.A0W = z25;
        c7zd.A0i = z26;
        c7zd.A0j = z27;
        c7zd.A02 = i4;
        c7zd.A03 = i5;
        c7zd.A0e = z28;
        c7zd.A07 = i6;
        c7zd.A0g = z4;
        c7zd.A06 = i7;
        c7zd.A0P = z29;
        c7zd.A0k = z30;
        c7zd.A0r = false;
        c7zd.A0n = z31;
        c7zd.A0a = z32;
        c7zd.A08 = i8;
        c7zd.A05 = i9;
        c7zd.A0A = i10;
        c7zd.A0l = z33;
        c7zd.A0f = z34;
        c7zd.A0I = z35;
        c7zd.A01 = i11;
        c7zd.A0b = z36;
        c7zd.A0L = z37;
        c7zd.A0d = z38;
        c7zd.A0M = z39;
        c7zd.A0H = c115325bf;
        c7zd.A0G = c115345bh;
        c7zd.A0F = c115365bj;
        c7zd.A0X = z40;
        c7zd.A09 = i12;
        c7zd.A0U = z41;
        c7zd.A0p = z42;
        c7zd.A0R = z43;
        c7zd.A0h = z44;
        c7zd.A0T = z5;
        c7zd.A0Z = z45;
        c7zd.A0O = false;
        c7zd.A0V = z46;
        c7zd.A0N = z47;
        c7zd.A04 = i13;
        c7zd.A0B = j9;
        c7zd.A0C = j10;
        c7zd.A0J = false;
        c7zd.A10 = z48;
        c7zd.A0u = z6;
        c7zd.A0v = z7;
        c7zd.A0w = z8;
        c7zd.A0y = z9;
        c7zd.A0S = z10;
        c7zd.A0Q = z49;
        c7zd.A0x = z11;
        c7zd.A0c = z50;
        c7zd.A0s = z12;
        c7zd.A00 = i14;
        c7zd.A0t = z51;
        c7zd.A0q = z52;
        c7zd.A0o = z53;
        c7zd.A0z = z54;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        RE8 re85 = new RE8(c132946Mv, 10);
        C131986Jb c131986Jb3 = c132016Je.A0R;
        C139526g2 c139526g2 = new C139526g2(c132016Je.A0P, c131986Jb3.A07, c131986Jb3.A0K, c131986Jb3.A0C, c131986Jb3.A0D, c6nl != null ? c6nl.A0I : "", c131986Jb3.A0R, c132016Je.A0v);
        String str8 = c132016Je.A0X;
        int i15 = c132016Je.A0D;
        String strA02 = AbstractC152207Ac.A00.A02();
        EnumC132956Mw enumC132956Mw4 = EnumC132956Mw.LIVE_MANIFEST;
        if (c6nl != null) {
            z13 = true;
            if (!c6nl.A0T) {
                z13 = false;
                if (c6nl != null) {
                    z14 = true;
                    if (!c6nl.A0U) {
                        z14 = false;
                        if (c6nl != null) {
                            z15 = true;
                            if (!c6nl.A0V) {
                                z15 = false;
                                if (c6nl != null) {
                                    z16 = c6nl.A0Q;
                                }
                            }
                        }
                    }
                }
            }
        }
        boolean z55 = heroPlayerSetting.shouldLogInbandTelemetryBweDebugString;
        boolean z56 = heroPlayerSetting.enableVrlQplLoggingEvents;
        String str9 = (c6nl == null || c6nl.A0P.size() <= 0) ? null : AbstractC54000QlN.A00(QXX.A00(c6nl), 0).A0W;
        int i16 = heroPlayerSetting.forceOneSemanticsWaveHandling;
        String str10 = c132016Je.A0Z;
        InterfaceC55707Rn8 interfaceC55707Rn82 = this.A02;
        String str11 = "";
        C139576g7 c139576g72 = new C139576g7(null, null, serviceEventCallbackImpl, enumC132956Mw4, interfaceC55707Rn82, c139526g2, null, re85, str8, "", strA02, str9, str10, atomicBoolean, atomicBoolean2, i15, i16, false, false, false, z13, z14, z15, z16, z55, z56);
        c139576g72.A0r = heroPlayerSetting.showDebugStats;
        C116055d3 c116055d3 = heroPlayerSetting.abrSetting.enableTtfbOnlyEstimation ? this.A01.A02 : null;
        C54245Qyx c54245Qyx = new C54245Qyx();
        c54245Qyx.A01 = c139576g72;
        c54245Qyx.A02 = c116055d3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C6K2 c6k2 = c132926Mt.A07;
        c6k2.A05 = c54245Qyx;
        String str12 = c6nl != null ? c6nl.A0I : null;
        C152197Ab c152197AbA07 = this.A03.A07();
        c152197AbA07.A00 = c6k2;
        C115755cT c115755cT = this.A0G;
        C132136Jr c132136Jr = c132926Mt.A03;
        C115825ca c115825ca = this.A0E;
        RDN rdn = new RDN(c54237Qyp5, c54237Qyp, c54237Qyp3, c54237Qyp4, c54237Qyp2, c132926Mt.A00, c152197AbA07, new C52982Pwk(), r4c, r4c2, c52748Psj, c115825ca, interfaceC55707Rn82, c132136Jr, c132106Jo, c52538Pp7, c115755cT, -1, true);
        C139526g2 c139526g22 = new C139526g2(c132016Je.A0P, c131986Jb2.A07, str5, c131986Jb2.A0C, c131986Jb2.A0D, str12, c131986Jb2.A0R, c132016Je.A0v);
        int i17 = heroPlayerSetting.predictedLiveDashManifestReadTimeoutMs;
        HeroPlayerSetting heroPlayerSetting2 = c6k5.A05;
        C54235Qyn c54235Qyn = new C54235Qyn(c139526g22, c54245Qyx, heroPlayerSetting2.userAgent, i17, heroPlayerSetting2.parseAndAttachETagManifest);
        C6N3 c6n3 = c132926Mt.A01;
        C54280Qza c54280Qza = new C54280Qza();
        if (c6n3 == null) {
            c6n3 = C6N3.A00;
        }
        if (c6nl != null) {
            if (c6nl.A0P.size() < 1) {
                c7ql = null;
            } else {
                QOF qofA00 = C6NL.A00(c6nl, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it2 = qofA00.A03.iterator();
                while (it2.hasNext()) {
                    QXX qxxA0Z = AbstractC50863Ofy.A0Z(it2);
                    int i18 = qxxA0Z.A05;
                    if (i18 == 1) {
                        Iterator it3 = qxxA0Z.A0D.iterator();
                        while (it3.hasNext()) {
                            AbstractC93734aB.A1a(arrayListA0t2, it3);
                        }
                    } else if (i18 == 2) {
                        Iterator it4 = qxxA0Z.A0D.iterator();
                        while (it4.hasNext()) {
                            AbstractC93734aB.A1a(arrayListA0t, it4);
                        }
                    }
                }
                arrayListA0t.isEmpty();
                boolean zIsEmpty = arrayListA0t.isEmpty();
                List list3 = arrayListA0t;
                if (zIsEmpty) {
                    list3 = null;
                }
                if (arrayListA0t2.isEmpty()) {
                    arrayListA0t2 = null;
                }
                if (list3 == null && arrayListA0t2 == null) {
                    c7ql = null;
                } else {
                    c7ql = new C7QL();
                    c7ql.A01 = list3;
                    c7ql.A00 = arrayListA0t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (list3 == null) {
                        size = 0;
                        list = list3;
                    }
                    List list4 = c7ql.A00;
                    size2 = list4 != null ? 0 : list4.size();
                    if (size <= 0) {
                        if (c6nl.A0V) {
                            AbstractC54000QlN abstractC54000QlN = (AbstractC54000QlN) list.get(0);
                            if (abstractC54000QlN instanceof PM9) {
                                ((PM9) abstractC54000QlN).BCc(-1L);
                            }
                        }
                    } else if (size == 0) {
                        AbstractC103564sq.A03("HeroExo2LiveInitHelper", "No valid video representation found for live video %s", str5);
                        serviceEventCallbackImpl.ADL(new P5R(str5, "MANIFEST", "NO_VALID_VIDEO_REPRESENTATION", "No valid video representation found for live video"));
                    }
                }
            }
            List list5 = c7ql.A01;
            size = list5.size();
            list = list5;
            List list42 = c7ql.A00;
            if (list42 != null) {
            }
            if (size <= 0) {
            }
        } else {
            c7ql = null;
            size = 0;
            size2 = 0;
        }
        long jA00 = A00(c132016Je, c7ql, this);
        int i19 = heroPlayerSetting.liveMinRetryCount;
        int i20 = heroPlayerSetting.forceOneSemanticsWaveHandling;
        C51465Otm c51465Otm = new C51465Otm(i19);
        c51465Otm.A00 = i20;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z57 = heroPlayerSetting.enableEmsgTrackForAll;
        PM5 pm5 = new PM5(this.A09, heroPlayerSetting, str5, true);
        Uri uri2 = c131986Jb2.A06;
        C51450OtX c51450OtX = C51450OtX.$redex_init_class;
        C6LX c6lx = new C6LX();
        c6lx.A01 = uri2;
        c6lx.A01("DashMediaSource");
        c6lx.A0B = AbstractC93724aA.A00(959);
        C51450OtX c51450OtX2 = new C51450OtX(c6lx.A00(), c54235Qyn, c6n3, c54280Qza, c51465Otm, pm5, c52748Psj, c115825ca, interfaceC55707Rn82, c7zd, c52538Pp7, rdn, null, jA00, z57);
        C54515R9c c54515R9c = new C54515R9c(c132016Je, c132926Mt.A06, c7ql, this, c51450OtX2, AnonymousClass001.A1T(c6nl));
        c51832P5l.A0J.set(0);
        synchronized (c51832P5l.A0G) {
            if (c51832P5l.A0M == C0RG.A00) {
                c51832P5l.A0E = c54515R9c;
            } else if (c51832P5l.A0M == C0RG.A01) {
                c54515R9c.CUb(c51832P5l.A01);
            } else {
                c51832P5l.A0E = c54515R9c;
                c51832P5l.A03(false);
            }
        }
        Integer num = C0RG.A0C;
        if (c6nl == null) {
            j = 0;
            j2 = 0;
            j3 = 0;
            j4 = 0;
            jElapsedRealtime = 0;
            z17 = false;
            z18 = false;
        } else {
            j = c6nl.A0A;
            j2 = c6nl.A06;
            j3 = c6nl.A03;
            j4 = c6nl.A07;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            z17 = c6nl.A0R;
            z18 = c6nl.A0U;
        }
        String strA09 = C6K6.A09(c7ql);
        if (c6nl == null) {
            str = "";
            z19 = false;
            z20 = true;
        } else {
            str = c6nl.A0J;
            z19 = c6nl.A0V;
            z20 = c6nl.A0Q;
            str11 = c6nl.A0M;
        }
        return new C6N5(c51450OtX2, c51832P5l, c132946Mv, num, strA09, str, str11, size, size2, j, j2, j3, j4, jElapsedRealtime, z17, z18, z19, z20);
    }

    @Override // p000X.InterfaceC55986Rtn
    public C53751QaI B9O() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 BNB(InterfaceC1518278m interfaceC1518278m, C132016Je c132016Je, C6NL c6nl) {
        QIS qis;
        C116015cw c116015cwA01 = A01(c132016Je);
        this.A08 = interfaceC1518278m;
        C115945co c115945co = new C115945co(this.A0C.A01);
        EnumC115975cr enumC115975cr = c132016Je.A0P;
        EnumC115985cs enumC115985cs = c132016Je.A0R.A07;
        HeroPlayerSetting heroPlayerSetting = this.A0K;
        C115995cu c115995cu = new C115995cu(c115945co, null, enumC115975cr, enumC115985cs, heroPlayerSetting);
        C115315be c115315be = heroPlayerSetting.abrSetting;
        C115825ca c115825ca = this.A0E;
        AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be, c115825ca, this.A0D, c116015cwA01, true, false);
        this.A01 = null;
        this.A06 = null;
        InterfaceC165427nw interfaceC165427nw = this.A0L;
        C116035cz c116035cz = new C116035cz(interfaceC165427nw, abrContextAwareConfiguration);
        this.A01 = c116035cz;
        if (heroPlayerSetting.enableSsBweForLive) {
            boolean z = heroPlayerSetting.shareBWEEstimateAcrossVideos;
            C115365bj c115365bj = heroPlayerSetting.bandwidthEstimationSetting;
            String str = c115365bj.ssBweHeaderToUseForLive;
            int i = c115365bj.lowConfidenceBwePercentileForLive;
            int i2 = c115365bj.highConfidenceBwePercentileForLive;
            String str2 = c115365bj.lowConfidenceBweKeyForLive;
            String str3 = c115365bj.regularConfidenceBweKeyForLive;
            String str4 = c115365bj.highConfidenceBweKeyForLive;
            double d = c115365bj.ssbweScaleCoefficient;
            AbstractC22362AkN.A1U(str2, str3, str4);
            InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
            C24750yX.A0D(interfaceC111315Jt);
            C139566g6 c139566g6 = new C139566g6();
            c139566g6.A02 = 50;
            c139566g6.A01 = 50;
            c139566g6.A08 = interfaceC165427nw;
            c139566g6.A06 = new C51729OzW(interfaceC111315Jt, c139566g6, c139566g6, str, str2, str3, str4);
            c139566g6.A07 = abrContextAwareConfiguration;
            int i3 = abrContextAwareConfiguration.abrSetting.ssAbrSampleMaxValidTimeMs;
            QIS qis2 = new QIS();
            qis2.A00 = i3;
            qis2.A01 = new EnumMap(PdY.class);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c139566g6.A05 = qis2;
            if (z) {
                int i4 = abrContextAwareConfiguration.abrSetting.ssAbrSampleMaxValidTimeAcrossVideosMs;
                synchronized (QIS.A03) {
                    qis = QIS.A02;
                    if (qis == null) {
                        qis = new QIS();
                        qis.A00 = i4;
                        qis.A01 = new EnumMap(PdY.class);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        QIS.A02 = qis;
                    }
                }
            } else {
                qis = null;
            }
            c139566g6.A04 = qis;
            c139566g6.A02 = i;
            c139566g6.A01 = i2;
            c139566g6.A03 = c116035cz;
            c139566g6.A00 = d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A06 = c139566g6;
        }
        C116035cz c116035cz2 = this.A01;
        C116065d4 c116065d4 = new C116065d4(this.A09, c116035cz2, this.A06, c116015cwA01, c115995cu, null, abrContextAwareConfiguration, interfaceC1518278m, c115825ca, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
        this.A07 = c116065d4;
        return c116065d4;
    }

    @Override // p000X.InterfaceC55986Rtn
    public void D0K(boolean z) {
        throw C0RU.createAndThrow();
    }
}
