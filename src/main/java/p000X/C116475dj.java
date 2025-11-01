package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.traffic.constants.BweAnnotationRequestType;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.5dj */
/* loaded from: classes4.dex */
public final class C116475dj {
    public C116065d4 A00;
    public C116065d4 A01;
    public final Context A02;
    public final C116495dl A03;
    public final InterfaceC119595kQ A04;
    public final InterfaceC162137iF A05;
    public final C116265dO A06;
    public final C115825ca A07;
    public final C157017Xm A08;
    public final InterfaceC56069RvJ A09;
    public final C7AZ A0A;
    public final C115755cT A0B;
    public final HeroPlayerSetting A0C;
    public final List A0D;
    public final List A0E;
    public final List A0F;
    public final Map A0G;
    public final Map A0H;
    public final AtomicReference A0I;
    public final InterfaceC162127iE A0J;
    public final InterfaceC152187Aa A0K;
    public final C115855cd A0L;
    public final InterfaceC165427nw A0M;
    public final Object A0N = new Object();
    public final Queue A0O;
    public final AtomicReference A0P;
    public final boolean A0Q;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C116475dj(Context context, InterfaceC162127iE interfaceC162127iE, InterfaceC119595kQ interfaceC119595kQ, InterfaceC162137iF interfaceC162137iF, C116265dO c116265dO, C115825ca c115825ca, C157017Xm c157017Xm, InterfaceC56069RvJ interfaceC56069RvJ, C7AZ c7az, InterfaceC152187Aa interfaceC152187Aa, C115855cd c115855cd, C115755cT c115755cT, HeroPlayerSetting heroPlayerSetting, InterfaceC165427nw interfaceC165427nw, Map map, ScheduledExecutorService scheduledExecutorService, AtomicReference atomicReference) {
        boolean z;
        List listA0p;
        List listA0p2;
        List listA0p3;
        this.A06 = c116265dO;
        this.A07 = c115825ca;
        this.A0H = map;
        this.A0C = heroPlayerSetting;
        this.A04 = interfaceC119595kQ;
        this.A0M = interfaceC165427nw;
        this.A02 = context;
        this.A0L = c115855cd;
        this.A08 = c157017Xm;
        this.A09 = interfaceC56069RvJ;
        this.A03 = new C116495dl(new C116485dk(this), scheduledExecutorService);
        C0T6.A01("UnifiedPrefetchManager.init", 695975907);
        try {
            AtomicReference atomicReference2 = new AtomicReference();
            this.A0P = atomicReference2;
            atomicReference2.set(false);
            this.A0I = atomicReference;
            this.A0G = new HashMap();
            if (!heroPlayerSetting.isIgVideoQplPipelineEnabled) {
                z = heroPlayerSetting.isVideoPrefetchQplPipelineEnabled;
            }
            this.A0Q = z;
            this.A0B = c115755cT;
            String str = heroPlayerSetting.prefetchTagBlockList;
            C24750yX.A0B(str);
            List listA04 = new C03L(";").A04(str, 0);
            if (listA04.isEmpty()) {
                listA0p = C17700kr.A00;
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listA0p = C17700kr.A00;
            }
            String[] strArr = (String[]) listA0p.toArray(new String[0]);
            this.A0E = AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length));
            String str2 = this.A0C.adaptivePrefetchTagBlockList;
            C24750yX.A0B(str2);
            List listA042 = new C03L(";").A04(str2, 0);
            if (listA042.isEmpty()) {
                listA0p2 = C17700kr.A00;
            } else {
                ListIterator listIterator2 = listA042.listIterator(listA042.size());
                while (listIterator2.hasPrevious()) {
                    if (((String) listIterator2.previous()).length() != 0) {
                        listA0p2 = AbstractC12100Xa.A0p(listA042, listIterator2.nextIndex() + 1);
                        break;
                    }
                }
                listA0p2 = C17700kr.A00;
            }
            String[] strArr2 = (String[]) listA0p2.toArray(new String[0]);
            this.A0D = AbstractC16250gj.A1H(Arrays.copyOf(strArr2, strArr2.length));
            String str3 = this.A0C.autogenSettings.grootPrefetchSuboriginBlocklist;
            C24750yX.A0B(str3);
            List listA043 = new C03L(";").A04(str3, 0);
            if (listA043.isEmpty()) {
                listA0p3 = C17700kr.A00;
            } else {
                ListIterator listIterator3 = listA043.listIterator(listA043.size());
                while (listIterator3.hasPrevious()) {
                    if (((String) listIterator3.previous()).length() != 0) {
                        listA0p3 = AbstractC12100Xa.A0p(listA043, listIterator3.nextIndex() + 1);
                        break;
                    }
                }
                listA0p3 = C17700kr.A00;
            }
            String[] strArr3 = (String[]) listA0p3.toArray(new String[0]);
            this.A0F = AbstractC16250gj.A1H(Arrays.copyOf(strArr3, strArr3.length));
            C115685cJ c115685cJ = (C115685cJ) this.A0I.get();
            if (this.A0C.disableSecondPhasePrefetchOnAppScrolling && c115685cJ != null) {
                c115685cJ.A00.add(this);
            }
            this.A0O = new ArrayDeque();
            C116505dm.A02.A00.add(new Object() { // from class: X.5dn
            });
            this.A0J = interfaceC162127iE;
            this.A05 = interfaceC162137iF;
            this.A0A = c7az;
            this.A0K = interfaceC152187Aa;
            C0T6.A00(-1680149972);
        } catch (Throwable th) {
            C0T6.A00(1587048444);
            throw th;
        }
    }

    private final C116065d4 A00(InterfaceC56114RwE interfaceC56114RwE, AbrContextAwareConfiguration abrContextAwareConfiguration) {
        Boolean bool;
        C02M.A05("UnifiedPrefetchManager.getPrefetchAudioEvaluator", -439093016);
        try {
            if (this.A01 == null) {
                synchronized (this.A0N) {
                    if (this.A01 == null) {
                        HeroPlayerSetting heroPlayerSetting = this.A0C;
                        C115315be c115315be = heroPlayerSetting.abrSetting;
                        if (c115315be.enableMultiAudioSupport || c115315be.enableAudioIbrEvaluator) {
                            C116015cw c116015cw = new C116015cw();
                            if (heroPlayerSetting.gen.select_lowest_audio_prefetch_quality_when_device_muted) {
                                synchronized (C105744xz.A02) {
                                    bool = C105744xz.A00;
                                }
                                if (C18O.A1Y(bool, true)) {
                                    c116015cw.A00(true);
                                }
                            }
                            this.A01 = new C116065d4(this.A02, interfaceC56114RwE, null, c116015cw, null, this.A00, abrContextAwareConfiguration, null, this.A07, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
                        }
                    }
                }
            }
            C116065d4 c116065d4 = this.A01;
            C02M.A00(-496825481);
            return c116065d4;
        } catch (Throwable th) {
            C02M.A00(-701726522);
            throw th;
        }
    }

    public static C57219Sj4 A01(C6NL c6nl) {
        boolean zA0A = c6nl.A0A();
        return AbstractC57460Snq.A00(c6nl.A08(), c6nl.A05(), c6nl.A07(), c6nl.A06(), c6nl.A03(), c6nl.A04(), c6nl.A09(), zA0A);
    }

    private final C7YP A02(AbstractC54000QlN abstractC54000QlN, int i) {
        int i2;
        Integer num;
        if (abstractC54000QlN == null) {
            i2 = 0;
            num = C0RG.A00;
        } else {
            C115825ca c115825ca = this.A07;
            boolean zA02 = c115825ca != null ? c115825ca.A02() : false;
            HeroPlayerSetting heroPlayerSetting = this.A0C;
            i2 = zA02 ? heroPlayerSetting.maxBytesToPrefetchVOD : heroPlayerSetting.maxBytesToPrefetchCellVOD;
            C53607QRo c53607QRoA04 = abstractC54000QlN.A04();
            long j = (c53607QRoA04 == null ? 0L : c53607QRoA04.A02 + c53607QRoA04.A01) + ((long) (((abstractC54000QlN.A03.A05 / 8.0d) * i) / 1000.0d));
            if (i2 < j) {
                num = C0RG.A0Y;
            } else {
                i2 = (int) j;
                num = C0RG.A0j;
            }
        }
        return new C7YP(num, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:322:0x02d2, code lost:
    
        if (r10 >= r1.partial_prefetch_bandwith_threshold) goto L304;
     */
    /* JADX WARN: Removed duplicated region for block: B:248:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C7QM A03(VpsEventCallback vpsEventCallback, C9HY c9hy, AbstractC54000QlN abstractC54000QlN, AbstractC54000QlN abstractC54000QlN2, String str, String str2, int i, boolean z) {
        int i2;
        C115755cT c115755cT;
        C115825ca c115825ca;
        C115825ca c115825ca2;
        IFJ ifj;
        C53607QRo c53607QRoA04;
        C7YP c7yp;
        C7YP c7yp2;
        int i3;
        Integer num;
        C115755cT c115755cT2;
        C115825ca c115825ca3;
        int i4 = 0;
        C24750yX.A0G(str2, 6);
        HeroPlayerSetting heroPlayerSetting = this.A0C;
        if (!heroPlayerSetting.gen.use_watch_probability_for_prefetch && (c115755cT2 = this.A0B) != null && C115755cT.A01(c115755cT2, 19) == 1 && (c115825ca3 = this.A07) != null) {
            c115825ca3.A02();
        }
        if (z && heroPlayerSetting.gen.disable_partial_prefetch_for_ads) {
            ifj = new IFJ(0, false, 3);
        } else if (c9hy != null) {
            IFJ ifj2 = c9hy.A02;
            if (ifj2.A01) {
                i2 = ifj2.A00;
            } else {
                if (!heroPlayerSetting.enableMinimalSegmentPrefetch && (((c115755cT = this.A0B) == null || C115755cT.A01(c115755cT, 15) != 1 || ((c115825ca2 = this.A07) != null && c115825ca2.A02())) && (!this.A05.isNetworkCongested() || !heroPlayerSetting.gen.enable_network_congestion_aware_partial_prefetch))) {
                    long jA01 = C115075bE.A04.A00().A01();
                    if (!heroPlayerSetting.gen.enable_partial_prefetch_with_bandwidth_threshold_cell_only || (((c115825ca = this.A07) != null && c115825ca.A02()) || jA01 < heroPlayerSetting.gen.partial_prefetch_bandwith_threshold)) {
                        C115445br c115445br = heroPlayerSetting.gen;
                        if (c115445br.enable_partial_prefetch_with_bandwidth_threshold) {
                        }
                        ifj = new IFJ(0, false, 3);
                    }
                }
                i2 = heroPlayerSetting.minimalSegmentPrefetchDurationMs;
            }
            ifj = new IFJ(i2, true, 3);
        }
        if (ifj.A01) {
            boolean z2 = heroPlayerSetting.gen.use_partial_prefetch_range_for_prefetch_bytes;
            int i5 = ifj.A00;
            if (z2) {
                C7YP c7yp3 = (abstractC54000QlN == null || !(abstractC54000QlN instanceof PM7)) ? new C7YP(C0RG.A00, -1) : new C7YP(C0RG.A0N, (int) ((PM7) abstractC54000QlN).A01);
                int i6 = c7yp3.A00;
                if (i6 > 0) {
                    C7YP c7yp4 = (abstractC54000QlN2 == null || !(abstractC54000QlN2 instanceof PM7)) ? new C7YP(C0RG.A00, -1) : new C7YP(C0RG.A0N, (int) ((PM7) abstractC54000QlN2).A01);
                    if (i5 > 0) {
                        C7YP c7ypA01 = AbstractC157587aH.A01(abstractC54000QlN, i5);
                        int i7 = c7ypA01.A00;
                        if (i7 > 0 && i6 <= i7) {
                            c7yp3 = c7ypA01;
                        }
                        C7YP c7ypA012 = AbstractC157587aH.A01(abstractC54000QlN2, i5);
                        int i8 = c7ypA012.A00;
                        if (i8 > 0 && c7yp4.A00 <= i8) {
                            c7yp4 = c7ypA012;
                        }
                    }
                    c7yp = new C7YP(c7yp3.A01, c7yp3.A00 + 1);
                    i3 = c7yp4.A00 + 1;
                    num = c7yp4.A01;
                    c7yp2 = new C7YP(num, i3);
                }
                AbstractC103564sq.A03("UnifiedPrefetchManager", "Manifest for videoId %s is missing partial prefetch guidance", str);
                if (vpsEventCallback != null) {
                    vpsEventCallback.ADL(new P5R(str, "MANIFEST", "MANIFEST_MISSING_PARTIAL_PREFETCH_GUIDANCE", "Manifest is missing partial prefetch guidance"));
                }
                if (heroPlayerSetting.usePrefetchSegmentOffset) {
                    if (abstractC54000QlN != null) {
                        boolean z3 = abstractC54000QlN instanceof PM7;
                        int i9 = -1;
                        if (z3) {
                            C24750yX.A0K(abstractC54000QlN, "null cannot be cast to non-null type com.google.android.exoplayer2.source.dash.manifest.HeroSingleSegmentRepresentation");
                            int i10 = (int) ((PM7) abstractC54000QlN).A02;
                            if (i10 > 0) {
                                if (abstractC54000QlN2 != null && (abstractC54000QlN2 instanceof PM7)) {
                                    i9 = (int) ((PM7) abstractC54000QlN2).A02;
                                }
                                Integer num2 = C0RG.A01;
                                c7yp = new C7YP(num2, i10 + 1);
                                c7yp2 = new C7YP(num2, i9 + 1);
                            }
                        }
                        AbstractC103564sq.A03("UnifiedPrefetchManager", "Manifest for videoId %s is missing prefetch segment range", str);
                        if (vpsEventCallback != null) {
                            vpsEventCallback.ADL(new P5R(str, "MANIFEST", "MANIFEST_MISSING_PREFETCH_SEGMENT_RANGE", "Manifest is missing prefetch segment range"));
                        }
                        if (i > 0) {
                        }
                    }
                } else if (i > 0) {
                    c7yp = A02(abstractC54000QlN, heroPlayerSetting.numMsToPrefetch);
                    c7yp2 = A02(abstractC54000QlN2, heroPlayerSetting.numMsToPrefetch);
                } else {
                    int i11 = abstractC54000QlN != null ? abstractC54000QlN.A03.A05 : 0;
                    int i12 = abstractC54000QlN2 != null ? abstractC54000QlN2.A03.A05 : 0;
                    int i13 = i11 + i12;
                    if (i13 <= 0) {
                        if (vpsEventCallback != null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("The sum of bitrates from all representations must be greater than 0, videoId: ");
                            sbA0k.append(str);
                            sbA0k.append(" ,playOrigin: ");
                            sbA0k.append(str2);
                            sbA0k.append(" ,sponsored: ");
                            sbA0k.append(z);
                            sbA0k.append(" ,optionalPrefetchBudgetInBytes: ");
                            vpsEventCallback.ADL(new P5R(str, "PREFETCH_MANAGER", "ZERO_AUDIO_VIDEO_BITRATE", AbstractC93734aB.A1A(sbA0k, i)));
                        }
                        if (abstractC54000QlN2 != null) {
                            i4 = i / 10;
                        }
                    } else {
                        i4 = ((int) ((i12 * i) / i13)) + ((int) ((abstractC54000QlN2 == null || (c53607QRoA04 = abstractC54000QlN2.A04()) == null) ? 0L : c53607QRoA04.A02 + c53607QRoA04.A01));
                    }
                    Integer num3 = C0RG.A1G;
                    c7yp = new C7YP(num3, i - i4);
                    c7yp2 = new C7YP(num3, i4);
                }
            } else {
                Integer num4 = C0RG.A00;
                C7YP c7yp5 = new C7YP(num4, -1);
                C7YP c7yp6 = new C7YP(num4, -1);
                if (abstractC54000QlN != null && (abstractC54000QlN instanceof PM7)) {
                    PM7 pm7 = (PM7) abstractC54000QlN;
                    c7yp5 = new C7YP(C0RG.A0u, (int) pm7.A00);
                    c7yp6 = new C7YP(C0RG.A01, (int) pm7.A02);
                }
                int i14 = c7yp5.A00;
                if (i14 > 0) {
                    C7YP c7yp7 = new C7YP(num4, -1);
                    C7YP c7yp8 = new C7YP(num4, -1);
                    if (abstractC54000QlN2 != null && (abstractC54000QlN2 instanceof PM7)) {
                        PM7 pm72 = (PM7) abstractC54000QlN2;
                        c7yp7 = new C7YP(C0RG.A0u, (int) pm72.A00);
                        c7yp8 = new C7YP(C0RG.A01, (int) pm72.A02);
                    }
                    if (i5 > 0) {
                        C7YP c7ypA013 = heroPlayerSetting.useFirstSegmentEndPositionAsMaxCapForPartialPrefetch ? AbstractC157587aH.A01(abstractC54000QlN, i5) : A02(abstractC54000QlN, i5);
                        C7YP c7ypA014 = heroPlayerSetting.useFirstSegmentEndPositionAsMaxCapForPartialPrefetch ? AbstractC157587aH.A01(abstractC54000QlN2, i5) : A02(abstractC54000QlN2, i5);
                        int i15 = c7ypA013.A00;
                        if (i15 > 0) {
                            if (i14 <= i15) {
                                c7yp5 = c7ypA013;
                            } else if (heroPlayerSetting.gen.f383xed5fdb30) {
                                c7yp5 = c7yp6;
                            }
                        }
                        int i16 = c7ypA014.A00;
                        if (i16 > 0) {
                            if (c7yp7.A00 <= i16) {
                                c7yp7 = c7ypA014;
                            } else if (heroPlayerSetting.gen.f383xed5fdb30) {
                                c7yp7 = c7yp8;
                            }
                        }
                    }
                    c7yp = new C7YP(c7yp5.A01, c7yp5.A00 + 1);
                    i3 = c7yp7.A00 + 1;
                    num = c7yp7.A01;
                    c7yp2 = new C7YP(num, i3);
                }
                AbstractC103564sq.A03("UnifiedPrefetchManager", "Manifest for videoId %s is missing partial prefetch guidance", str);
                if (vpsEventCallback != null) {
                }
                if (heroPlayerSetting.usePrefetchSegmentOffset) {
                }
            }
        } else if (heroPlayerSetting.usePrefetchSegmentOffset) {
        }
        C18P.A1I(c7yp, c7yp2);
        C7QM c7qm = new C7QM();
        c7qm.A01 = c7yp;
        c7qm.A00 = c7yp2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7qm;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C139486fy A04(InterfaceC56114RwE interfaceC56114RwE, EnumC139476fx enumC139476fx, VpsEventCallback vpsEventCallback, InterfaceC165187nV interfaceC165187nV, C139376fn c139376fn, QL1 ql1, C116475dj c116475dj, C9HY c9hy, C6NL c6nl, AbstractC54000QlN abstractC54000QlN, String str, String str2, AtomicReference atomicReference, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        C131986Jb c131986Jb = c139376fn.A0D;
        if ((c131986Jb != null ? c131986Jb.A08 : null) == EnumC131996Jc.PROGRESSIVE && c139376fn.A02 == 0) {
            C115825ca c115825ca = c116475dj.A07;
            boolean zA02 = c115825ca != null ? c115825ca.A02() : false;
            HeroPlayerSetting heroPlayerSetting = c116475dj.A0C;
            c139376fn.A02 = zA02 ? heroPlayerSetting.progressivePrefetchBytesWifi : heroPlayerSetting.progressivePrefetchBytesCell;
        }
        HeroPlayerSetting heroPlayerSetting2 = c116475dj.A0C;
        C116265dO c116265dO = c116475dj.A06;
        InterfaceC165427nw interfaceC165427nw = c116475dj.A0M;
        C24750yX.A0G(interfaceC165427nw, 12);
        C139486fy c139486fy = new C139486fy(enumC139476fx, c139376fn, ql1, c9hy, str, str2, z);
        c139486fy.A05 = heroPlayerSetting2;
        c139486fy.A04 = c116265dO;
        c139486fy.A01 = interfaceC56114RwE;
        c139486fy.A03 = interfaceC165187nV;
        c139486fy.A02 = vpsEventCallback;
        c139486fy.A06 = interfaceC165427nw;
        c139486fy.A0C = z2;
        c139486fy.A0A = z3;
        c139486fy.A0B = z4;
        c139486fy.A00 = j;
        c139486fy.A09 = atomicReference;
        c139486fy.A08 = abstractC54000QlN;
        c139486fy.A07 = c6nl;
        c139486fy.A0D = z5;
        if (!heroPlayerSetting2.isIgVideoQplPipelineEnabled) {
            z6 = heroPlayerSetting2.isVideoPrefetchQplPipelineEnabled;
        }
        c139486fy.A0E = z6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c139486fy;
    }

    public static final C6NL A05(VpsEventCallback vpsEventCallback, C139376fn c139376fn, C116475dj c116475dj) {
        int i;
        String str;
        String str2;
        C02M.A05("UnifiedPrefetchManager.getManifest", -303935866);
        C6NL c6nlA02 = null;
        try {
            try {
                Uri uri = Uri.parse("");
                C131986Jb c131986Jb = c139376fn.A0D;
                if (c131986Jb != null) {
                    str = c131986Jb.A0K;
                    str2 = c131986Jb.A0B;
                    Uri uri2 = c131986Jb.A06;
                    if (uri2 != null) {
                        uri = uri2;
                    }
                } else {
                    str = null;
                    str2 = null;
                }
                c6nlA02 = C6N8.A02(uri, new PM5(c116475dj.A02, c116475dj.A0C, str, false), str2);
                i = 1759458291;
            } catch (C155187Mq unused) {
                if (vpsEventCallback != null) {
                    EnumEntries enumEntries = EnumC52203Pfl.A01;
                    AbstractC103564sq.A02("ServiceEventCallbackImpl", "skipping log because listener is null for event type: ", C18N.A1Z());
                }
                i = 590769708;
            }
            C02M.A00(i);
            return c6nlA02;
        } catch (Throwable th) {
            C02M.A00(-1741240453);
            throw th;
        }
    }

    public static AbstractC54000QlN A06(C132756Mc c132756Mc, List list) {
        if (c132756Mc != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC54000QlN abstractC54000QlN = (AbstractC54000QlN) it.next();
                if (abstractC54000QlN.A03.A0Y.equals(c132756Mc.A0Y)) {
                    return abstractC54000QlN;
                }
            }
        }
        return null;
    }

    private final AbstractC54000QlN A07(VpsEventCallback vpsEventCallback, C9HY c9hy, String str, String str2, List list, int i, long j, boolean z, boolean z2) {
        InterfaceC55991Rts interfaceC55991Rts;
        Uri uriA07;
        C02M.A05("UnifiedPrefetchManager.getPrefetchedRepresentation", -940449000);
        try {
            C116265dO c116265dO = this.A06;
            if (c116265dO.A03() == null) {
                C02M.A00(-233228772);
                return null;
            }
            HeroPlayerSetting heroPlayerSetting = this.A0C;
            boolean z3 = heroPlayerSetting.abrSetting.hashUrlForUnique;
            C51122OkS c51122OkS = new C51122OkS(EnumC139476fx.NONE, null, null, null, str, null, true);
            C116495dl c116495dl = this.A03;
            C52856Pub c52856Pub = new C52856Pub();
            c52856Pub.A01 = c51122OkS;
            c52856Pub.A02 = new AtomicInteger(0);
            c52856Pub.A00 = SystemClock.elapsedRealtime();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LinkedList linkedList = c116495dl.A05;
            synchronized (linkedList) {
                Iterator it = c116495dl.A04.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = linkedList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                interfaceC55991Rts = null;
                                break;
                            }
                            C52856Pub c52856Pub2 = (C52856Pub) it2.next();
                            if (c52856Pub2.equals(c52856Pub)) {
                                interfaceC55991Rts = c52856Pub2.A01;
                                break;
                            }
                        }
                    } else {
                        C52856Pub c52856Pub3 = (C52856Pub) it.next();
                        if (c52856Pub3.equals(c52856Pub)) {
                            interfaceC55991Rts = c52856Pub3.A01;
                            break;
                        }
                    }
                }
            }
            C51122OkS c51122OkS2 = (C51122OkS) interfaceC55991Rts;
            String str3 = c51122OkS2 != null ? c51122OkS2.A05 : null;
            Iterator it3 = list.iterator();
            AbstractC54000QlN abstractC54000QlN = null;
            while (it3.hasNext()) {
                AbstractC54000QlN abstractC54000QlN2 = (AbstractC54000QlN) it3.next();
                C132756Mc c132756Mc = abstractC54000QlN2.A03;
                if (!C24750yX.areEqual(c132756Mc.A0Y, str3)) {
                    C53607QRo c53607QRoA04 = abstractC54000QlN2.A04();
                    if (c53607QRoA04 != null && AbstractC93744aC.A07(c53607QRoA04, abstractC54000QlN2) != null) {
                        long j2 = A03(vpsEventCallback, c9hy, abstractC54000QlN2, null, str, str2, i, z).A01.A00;
                        if (heroPlayerSetting.numMsToPrefetch > j) {
                            j2 = 100;
                        }
                        InterfaceC56096Rvl interfaceC56096RvlA03 = abstractC54000QlN2.A03();
                        if (interfaceC56096RvlA03 != null) {
                            C53607QRo c53607QRo = abstractC54000QlN2.A04;
                            if (c53607QRo != null) {
                                String strA05 = abstractC54000QlN2.A05();
                                if (c116265dO.A09(AbstractC93744aC.A07(c53607QRo, abstractC54000QlN2), strA05, str, 0L, c53607QRo.A01, z3, z2, heroPlayerSetting.useIsCachedSkipInit, false)) {
                                    C53607QRo c53607QRoBCg = interfaceC56096RvlA03.BCg(interfaceC56096RvlA03.Aow());
                                    if (c53607QRoBCg != null) {
                                        if (!c116265dO.A09(AbstractC93744aC.A07(c53607QRoBCg, abstractC54000QlN2), strA05, str, 0L, j2, z3, z2, heroPlayerSetting.useIsCachedSkipInit, false)) {
                                        }
                                    }
                                }
                            }
                        } else {
                            C53607QRo c53607QRo2 = abstractC54000QlN2.A04;
                            if (c53607QRo2 != null && (uriA07 = AbstractC93744aC.A07(c53607QRo2, abstractC54000QlN2)) != null) {
                                if (!c116265dO.A09(uriA07, abstractC54000QlN2.A05(), str, 0L, j2, z3, z2, heroPlayerSetting.useIsCachedSkipInit, false)) {
                                }
                            }
                        }
                    }
                }
                if (abstractC54000QlN == null || abstractC54000QlN.A03.A05 < c132756Mc.A05) {
                    abstractC54000QlN = abstractC54000QlN2;
                }
            }
            C02M.A00(1394450584);
            return abstractC54000QlN;
        } catch (Throwable th) {
            C02M.A00(282668714);
            throw th;
        }
    }

    public static final void A08(VpsEventCallback vpsEventCallback, C139376fn c139376fn, C116475dj c116475dj, C9HY c9hy, boolean z) {
        int i;
        C02M.A05("UnifiedPrefetchManager.prefetchDashVodInternalWithRetry", 1006403577);
        try {
            try {
                A09(vpsEventCallback, c139376fn, c116475dj, c9hy, z);
                i = 360873346;
            } catch (Exception e) {
                InterfaceC152187Aa interfaceC152187Aa = c116475dj.A0K;
                if (!interfaceC152187Aa.D8H(e)) {
                    throw e;
                }
                interfaceC152187Aa.Ch9(c139376fn, new C187708sO(new C22394Aku(9, c9hy, c116475dj, vpsEventCallback), 1));
                i = 686204701;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(174048361);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:488:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x007f A[Catch: all -> 0x0914, TryCatch #1 {all -> 0x0914, blocks: (B:469:0x0008, B:472:0x0016, B:474:0x0020, B:475:0x0022, B:477:0x0026, B:478:0x0032, B:480:0x0044, B:486:0x0059, B:489:0x007f, B:491:0x0087, B:499:0x00db, B:501:0x00df, B:503:0x00f1, B:504:0x00f3, B:506:0x00fb, B:507:0x00fd, B:509:0x0101, B:510:0x0103, B:512:0x0107, B:514:0x010d, B:515:0x010f, B:517:0x0119, B:519:0x011d, B:522:0x0125, B:541:0x016e, B:542:0x0176, B:544:0x019a, B:547:0x01af, B:625:0x0431, B:866:0x08f1, B:877:0x090d, B:878:0x0913, B:546:0x01a4, B:521:0x0121, B:523:0x0132, B:525:0x0141, B:527:0x0147, B:528:0x0149, B:530:0x014f, B:531:0x0151, B:533:0x015b, B:535:0x015f, B:537:0x0163, B:493:0x008d, B:495:0x0091, B:497:0x00a5, B:498:0x00a9, B:483:0x0051, B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:884:0x0008, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0372 A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x037e A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x04aa A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0502 A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0691 A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:767:0x06dd A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0868 A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:861:0x08b6 A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:864:0x08eb A[Catch: all -> 0x090c, TryCatch #2 {all -> 0x090c, blocks: (B:548:0x01bd, B:549:0x01c1, B:552:0x01c6, B:554:0x01d8, B:556:0x01de, B:558:0x0239, B:559:0x023b, B:565:0x0266, B:567:0x026c, B:569:0x0270, B:571:0x0276, B:609:0x0372, B:611:0x0376, B:584:0x02d6, B:586:0x0309, B:587:0x0311, B:624:0x0403, B:628:0x0437, B:630:0x043d, B:644:0x0461, B:647:0x046b, B:649:0x0475, B:650:0x047a, B:653:0x0482, B:655:0x048a, B:656:0x048f, B:658:0x0495, B:660:0x0499, B:662:0x049f, B:767:0x06dd, B:769:0x071c, B:770:0x071e, B:772:0x072c, B:776:0x0738, B:777:0x0739, B:779:0x073f, B:780:0x0743, B:781:0x0750, B:783:0x0753, B:785:0x075b, B:786:0x075d, B:790:0x0766, B:796:0x0774, B:799:0x077a, B:798:0x0778, B:801:0x077f, B:808:0x0790, B:809:0x0794, B:812:0x079c, B:815:0x07a2, B:818:0x07a8, B:820:0x07cd, B:821:0x07fa, B:823:0x0800, B:825:0x080a, B:826:0x0813, B:827:0x0819, B:829:0x081f, B:831:0x0829, B:833:0x082d, B:835:0x0833, B:836:0x0839, B:837:0x083d, B:838:0x083e, B:839:0x0842, B:841:0x0845, B:843:0x084b, B:844:0x084e, B:846:0x085f, B:851:0x086c, B:853:0x0871, B:852:0x086f, B:849:0x0868, B:875:0x090b, B:874:0x0907, B:859:0x08a5, B:861:0x08b6, B:863:0x08be, B:864:0x08eb, B:664:0x04aa, B:668:0x04b4, B:670:0x04cd, B:672:0x04d5, B:673:0x0502, B:675:0x0507, B:677:0x0546, B:678:0x054a, B:680:0x0558, B:682:0x0562, B:683:0x0563, B:685:0x0569, B:686:0x056d, B:687:0x057a, B:689:0x057d, B:691:0x0585, B:692:0x0587, B:696:0x0590, B:702:0x059e, B:705:0x05a4, B:704:0x05a2, B:707:0x05a9, B:714:0x05ba, B:715:0x05be, B:718:0x05c6, B:721:0x05cc, B:724:0x05d2, B:726:0x05f7, B:727:0x0621, B:729:0x0627, B:731:0x0631, B:732:0x063a, B:733:0x0640, B:735:0x0646, B:737:0x0650, B:739:0x0654, B:741:0x065a, B:742:0x0660, B:743:0x0664, B:744:0x0665, B:745:0x0669, B:747:0x066c, B:749:0x0674, B:750:0x0677, B:752:0x0688, B:757:0x0695, B:759:0x069a, B:758:0x0698, B:755:0x0691, B:763:0x06d1, B:764:0x06d5, B:634:0x0445, B:636:0x044d, B:639:0x0453, B:589:0x0328, B:591:0x032e, B:594:0x0336, B:596:0x033a, B:600:0x0342, B:603:0x034d, B:604:0x0354, B:612:0x037e, B:614:0x0388, B:616:0x0398, B:618:0x03b0, B:619:0x03b2, B:620:0x03dd, B:621:0x03e3, B:870:0x08ff, B:573:0x027a, B:575:0x027e, B:577:0x0288, B:579:0x028e, B:580:0x02ba, B:582:0x02c0, B:583:0x02c2, B:607:0x0368), top: B:885:0x01bd, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(VpsEventCallback vpsEventCallback, C139376fn c139376fn, C116475dj c116475dj, C9HY c9hy, boolean z) {
        C7QL c7qlA01;
        int i;
        C116015cw c116015cw;
        String host;
        InterfaceC56114RwE c116035cz;
        AbstractC54000QlN abstractC54000QlNA06;
        AbstractC54000QlN abstractC54000QlNA07;
        QKT qktA02;
        int iA06;
        AbstractC54000QlN abstractC54000QlNA062;
        Integer num;
        C7YP c7yp;
        int i2;
        int i3;
        int length;
        String str;
        int length2;
        String str2;
        AbstractC54000QlN abstractC54000QlNA072;
        C132756Mc c132756Mc;
        String host2;
        C02M.A05("UnifiedPrefetchManager.prefetchDashVodinternal", 186117894);
        try {
            C6NL c6nlA05 = A05(vpsEventCallback, c139376fn, c116475dj);
            if (c6nlA05 == null) {
                i = 1157647716;
            } else {
                HeroPlayerSetting heroPlayerSetting = c116475dj.A0C;
                Context context = heroPlayerSetting.abrSetting.shouldFilterHardwareCapabilities ? c116475dj.A02 : null;
                C6KA c6kaA00 = heroPlayerSetting.alignMediaCodecSelectorInPrefetch ? C6K9.A00(null, heroPlayerSetting, c139376fn.A0D.A04()) : C6KA.A00;
                C24750yX.A0F(c6kaA00);
                boolean z2 = heroPlayerSetting.prefetchBypassFilter;
                boolean z3 = heroPlayerSetting.onlyCheckForDecoderSupport;
                boolean z4 = heroPlayerSetting.restorePrefetchRepresentationsIfAllFilteredOut;
                if (heroPlayerSetting.gen.always_support_av1_track_for_prefetch) {
                    boolean z5 = AbstractC157567aF.A01(heroPlayerSetting.blockListedHardwareDecoderMap, heroPlayerSetting.prioritizeAv1HardwareDecoder) ? false : true;
                    c7qlA01 = C6N8.A01(context, c6kaA00, new R9L(vpsEventCallback, c139376fn, 3), new R9V(vpsEventCallback, c139376fn), c6nlA05, z2, z3, z4, z5);
                    if (c7qlA01 != null) {
                        i = 1220276357;
                    } else {
                        List list = c7qlA01.A01;
                        if ((list == null || list.isEmpty()) && heroPlayerSetting.enableProgressivePrefetchWhenNoRepresentations) {
                            AbstractC103564sq.A02("UnifiedPrefetchManager", "video: %s has no valid video rep. Falling back to progressive", c139376fn.A0D.A0K);
                            C131986Jb c131986Jb = c139376fn.A0D;
                            if (c131986Jb != null) {
                                c131986Jb.A08 = EnumC131996Jc.PROGRESSIVE;
                            }
                            c116475dj.A0G(null, EnumC139476fx.HIGH, vpsEventCallback, c139376fn.A09, c139376fn, null, c9hy, c6nlA05, null, c131986Jb.A0K, null, null, 0L, false, false, false, false, false);
                            i = 336667255;
                        } else {
                            if (heroPlayerSetting.getPlaybackPrefFromPrefetchRequest) {
                                c116015cw = new C116015cw();
                                c116015cw.A00(false);
                                C131986Jb c131986Jb2 = c139376fn.A0D;
                                c116015cw.A0C = c131986Jb2.A0T;
                                String str3 = c131986Jb2.A0K;
                                if (str3 != null) {
                                    c116015cw.A03 = str3;
                                }
                                c116015cw.A0D = c131986Jb2.A0U;
                                String str4 = c131986Jb2.A0C;
                                if (str4 != null) {
                                    c116015cw.A05 = str4;
                                }
                                String str5 = c131986Jb2.A0D;
                                if (str5 != null) {
                                    c116015cw.A06 = str5;
                                }
                                Uri uri = c131986Jb2.A06;
                                if (uri != null && (host2 = uri.getHost()) != null) {
                                    c116015cw.A04 = host2;
                                }
                                EnumC132956Mw enumC132956MwA00 = EnumC132956Mw.A00(c139376fn.A04);
                                if (enumC132956MwA00 == EnumC132956Mw.DASH_VIDEO || enumC132956MwA00 == EnumC132956Mw.PROGRESSIVE || enumC132956MwA00 == EnumC132956Mw.LIVE_VIDEO) {
                                    c116015cw.A00 = BweAnnotationRequestType.ANDROID_PREFETCH_VIDEO;
                                }
                            } else {
                                c116015cw = new C116015cw();
                                C131986Jb c131986Jb3 = c139376fn.A0D;
                                c116015cw.A0C = c131986Jb3.A0T;
                                Uri uri2 = c131986Jb3.A06;
                                if (uri2 != null && (host = uri2.getHost()) != null) {
                                    c116015cw.A04 = host;
                                }
                                String str6 = c139376fn.A0D.A0K;
                                if (str6 != null) {
                                    c116015cw.A03 = str6;
                                }
                                EnumC132956Mw enumC132956MwA002 = EnumC132956Mw.A00(c139376fn.A04);
                                if (enumC132956MwA002 == EnumC132956Mw.DASH_VIDEO || enumC132956MwA002 == EnumC132956Mw.PROGRESSIVE || enumC132956MwA002 == EnumC132956Mw.LIVE_VIDEO) {
                                    c116015cw.A00 = BweAnnotationRequestType.ANDROID_PREFETCH_VIDEO;
                                }
                            }
                            c116015cw.A0E = c139376fn.A0V;
                            c116015cw.A0B = c139376fn.A0U;
                            c116015cw.A09 = c139376fn.A0T;
                            c116015cw.A02 = c9hy != null ? Float.valueOf(c9hy.A00) : null;
                            C115315be c115315be = heroPlayerSetting.abrSetting;
                            C24750yX.A0B(c115315be);
                            C115825ca c115825ca = c116475dj.A07;
                            AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be, c115825ca, c116475dj.A05, c116015cw, false, true);
                            InterfaceC162127iE interfaceC162127iE = c116475dj.A0J;
                            if (interfaceC162127iE == null || (c116035cz = interfaceC162127iE.create(c116475dj.A0M, abrContextAwareConfiguration, heroPlayerSetting)) == null) {
                                c116035cz = new C116035cz(c116475dj.A0M, abrContextAwareConfiguration);
                            }
                            List list2 = c7qlA01.A00;
                            InterfaceC165187nV interfaceC165187nV = c139376fn.A09;
                            C02M.A05("UnifiedPrefetchManager.prefetchDataForSelectedRepresentations", -619235265);
                            try {
                                LinkedList linkedList = c116475dj.A03.A05;
                                synchronized (linkedList) {
                                    try {
                                        linkedList.size();
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                C131986Jb c131986Jb4 = c139376fn.A0D;
                                String str7 = c131986Jb4.A0C;
                                String str8 = c131986Jb4.A0D;
                                AtomicReference atomicReference = null;
                                if (list == null || list.isEmpty()) {
                                    abstractC54000QlNA06 = null;
                                    abstractC54000QlNA07 = null;
                                    qktA02 = null;
                                    iA06 = 0;
                                } else {
                                    String str9 = c139376fn.A0D.A0K;
                                    C24750yX.A0B(str9);
                                    int i4 = c139376fn.A02;
                                    long j = c6nlA05.A04;
                                    boolean z6 = c139376fn.A0D.A0U;
                                    C24750yX.A0F(str7);
                                    abstractC54000QlNA07 = c116475dj.A07(vpsEventCallback, c9hy, str9, str7, list, i4, j, z6, c116015cw.A0E);
                                    C116065d4 c116065d4 = new C116065d4(c116475dj.A02, c116035cz, null, c116015cw, null, null, abrContextAwareConfiguration, null, c115825ca, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
                                    c116475dj.A00 = c116065d4;
                                    C132756Mc[] c132756McArrA00 = AbstractC157577aG.A00(list);
                                    iA06 = c116065d4.A08.A06(c132756McArrA00);
                                    qktA02 = c116065d4.A02(abstractC54000QlNA07 != null ? abstractC54000QlNA07.A03 : null, A01(c6nlA05), str7, str8, arrayListA0t, c132756McArrA00);
                                    abstractC54000QlNA06 = A06(qktA02.A03, list);
                                }
                                if (list2 == null || list2.isEmpty() || c116015cw.A0E) {
                                    abstractC54000QlNA062 = null;
                                } else {
                                    C115315be c115315be2 = heroPlayerSetting.abrSetting;
                                    boolean z7 = c115315be2.enableAudioAbrEvaluator;
                                    if (z7 || c115315be2.enableAudioIbrEvaluator) {
                                        if (c115315be2.enableAudioPrefetchAoc) {
                                            C116065d4 c116065d4A00 = c116475dj.A00(c116035cz, abrContextAwareConfiguration);
                                            if (c116065d4A00 != null) {
                                                if (heroPlayerSetting.abrSetting.enableUseLastPreCacheAudioFormat) {
                                                    String str10 = c139376fn.A0D.A0K;
                                                    C24750yX.A0B(str10);
                                                    int i5 = c139376fn.A02;
                                                    long j2 = c6nlA05.A04;
                                                    boolean z8 = c139376fn.A0D.A0U;
                                                    C24750yX.A0F(str7);
                                                    abstractC54000QlNA072 = c116475dj.A07(vpsEventCallback, c9hy, str10, str7, list2, i5, j2, z8, c116015cw.A0E);
                                                } else {
                                                    abstractC54000QlNA072 = null;
                                                }
                                                abstractC54000QlNA062 = A06(c116065d4A00.A02(abstractC54000QlNA072 != null ? abstractC54000QlNA072.A03 : null, A01(c6nlA05), str7, str8, arrayListA0t, AbstractC157577aG.A00(list2)).A03, list2);
                                            } else {
                                                abstractC54000QlNA062 = (AbstractC54000QlN) list2.get(0);
                                            }
                                        } else if (!z7) {
                                            if (c115315be2.enableAudioIbrEvaluator) {
                                                C116065d4 c116065d4A002 = c116475dj.A00(c116035cz, abrContextAwareConfiguration);
                                                if (c116065d4A002 != null) {
                                                    C132756Mc[] c132756McArrA01 = AbstractC157577aG.A01(list2);
                                                    C57219Sj4 c57219Sj4A01 = A01(c6nlA05);
                                                    boolean zA02 = C6PJ.A02(c132756McArrA01[0]);
                                                    if (!zA02) {
                                                        throw AnonymousClass001.A0p();
                                                    }
                                                    Arrays.sort(c132756McArrA01, new C160017em());
                                                    int iA062 = c116065d4A002.A08.A06(c132756McArrA01);
                                                    AbrContextAwareConfiguration abrContextAwareConfiguration2 = c116065d4A002.A0F;
                                                    InterfaceC164177li c116105d8 = abrContextAwareConfiguration2.enableQoERationalGamblerAbr(true) ? c116065d4A002.A0D : new C116105d8(c116065d4A002.A05, null, abrContextAwareConfiguration2, new C116075d5(), c116065d4A002.A06.A04);
                                                    EnumC115515by enumC115515by = EnumC115515by.A06;
                                                    int iA00 = C116065d4.A00(c116065d4A002, zA02);
                                                    C157217Yx c157217Yx = new C157217Yx();
                                                    c157217Yx.A01 = 0L;
                                                    c157217Yx.A02 = 0L;
                                                    c157217Yx.A03 = 0L;
                                                    c157217Yx.A04 = enumC115515by;
                                                    c157217Yx.A00 = iA00;
                                                    c132756Mc = c116105d8.ASE(null, c157217Yx, c57219Sj4A01, c132756McArrA01, c132756McArrA01[0].A05 + 1, iA062).A01;
                                                } else {
                                                    c132756Mc = null;
                                                }
                                                abstractC54000QlNA062 = A06(c132756Mc, list2);
                                            } else {
                                                abstractC54000QlNA062 = (AbstractC54000QlN) list2.get(0);
                                            }
                                        }
                                    }
                                }
                                C53442QHn c53442QHn = new C53442QHn(c116475dj);
                                String str11 = c139376fn.A0D.A0K;
                                C24750yX.A0B(str11);
                                int i6 = c139376fn.A02;
                                boolean z9 = c139376fn.A0D.A0U;
                                C24750yX.A0F(str7);
                                C116475dj c116475dj2 = c116475dj;
                                C7QM c7qmA03 = c116475dj2.A03(vpsEventCallback, c9hy, abstractC54000QlNA06, abstractC54000QlNA062, str11, str7, i6, z9);
                                int i7 = c139376fn.A03;
                                if (i7 < 1) {
                                    num = C0RG.A1O;
                                    i2 = 0;
                                    c7yp = new C7YP(num, 0);
                                } else {
                                    PM7 pm7 = (abstractC54000QlNA06 == null || !(abstractC54000QlNA06 instanceof PM7)) ? null : (PM7) abstractC54000QlNA06;
                                    PM7 pm72 = (abstractC54000QlNA062 == null || !(abstractC54000QlNA062 instanceof PM7)) ? null : (PM7) abstractC54000QlNA062;
                                    int iA0B = pm7 != null ? (int) pm7.A0B(i7 - 1) : -1;
                                    int iA0B2 = pm72 != null ? (int) pm72.A0B(i7 - 1) : -1;
                                    int i8 = iA0B + 1;
                                    num = C0RG.A1O;
                                    c7yp = new C7YP(num, i8);
                                    i2 = iA0B2 + 1;
                                }
                                C7YP c7yp2 = new C7YP(num, i2);
                                C18P.A1I(c7yp, c7yp2);
                                C7QM c7qm = new C7QM();
                                c7qm.A01 = c7yp;
                                c7qm.A00 = c7yp2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                String str12 = c139376fn.A0D.A0K;
                                InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
                                C24750yX.A0D(interfaceC111315Jt);
                                boolean z10 = c139376fn.A0D.A0T;
                                boolean z11 = heroPlayerSetting.reportPrefetchAbrDecision;
                                boolean z12 = heroPlayerSetting.abrSetting.usePlaybackCsvqm;
                                AtomicReference atomicReference2 = null;
                                C52796PtW c52796PtW = new C52796PtW();
                                c52796PtW.A01 = interfaceC111315Jt;
                                c52796PtW.A05 = str12;
                                c52796PtW.A03 = vpsEventCallback;
                                c52796PtW.A08 = false;
                                c52796PtW.A07 = false;
                                c52796PtW.A06 = z11;
                                c52796PtW.A09 = z12;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                boolean z13 = abstractC54000QlNA062 != null;
                                Integer num2 = c139376fn.A0Q;
                                boolean z14 = !(!heroPlayerSetting.skipAudioPrefetch || c139376fn.A0J || z10) || (num2 != null && num2.intValue() >= heroPlayerSetting.ifuTileIndexToExpAudioPrefetch && heroPlayerSetting.disableAudioPrefetchIFUTileIndex) || (c9hy != null && c9hy.A08);
                                boolean z15 = c139376fn.A0I;
                                if (c116475dj.A0E(z15) && abstractC54000QlNA06 != null && c116475dj.A0D(abstractC54000QlNA06, str8)) {
                                    atomicReference = new AtomicReference();
                                }
                                if (c116475dj.A0E(z15) && abstractC54000QlNA062 != null && c116475dj.A0D(abstractC54000QlNA062, str8)) {
                                    atomicReference2 = new AtomicReference();
                                }
                                if (heroPlayerSetting.prefetchAudioFirst) {
                                    if (c139376fn.A0C != EnumC139366fm.Front) {
                                        if (z13 && !z14) {
                                            int i9 = (int) c6nlA05.A04;
                                            C7YP c7yp3 = c7qmA03.A00;
                                            int i10 = c7yp3.A00;
                                            boolean z16 = c6nlA05.A0T;
                                            boolean z17 = c6nlA05.A0U;
                                            boolean z18 = c6nlA05.A0Q;
                                            if (c115825ca != null) {
                                                long j3 = c115825ca.A02() ? 0L : c6nlA05.A05;
                                                c116475dj.A0H(null, vpsEventCallback, null, C6J3.AUDIO_VIDEO, c139376fn, c9hy, abstractC54000QlNA062, c7yp3.A01, atomicReference, atomicReference2, i9, 1, i10, j3, c7qm.A00.A00, z16, z17, z18, z);
                                            }
                                        }
                                        if (abstractC54000QlNA06 != null) {
                                            C116065d4 c116065d42 = new C116065d4(c116475dj.A02, c116035cz, null, c116015cw, null, null, abrContextAwareConfiguration, null, c115825ca, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
                                            c116475dj.A00 = c116065d42;
                                            int iA05 = c116065d42.A08.A05(str7, str8, AnonymousClass001.A0t(), AbstractC157577aG.A01(list), c116065d42.A0H.A02);
                                            C132756Mc c132756Mc2 = abstractC54000QlNA07 != null ? abstractC54000QlNA07.A03 : null;
                                            C155857Sj c155857SjA00 = C6N8.A00(abstractC54000QlNA06, list, -1, iA05);
                                            if (c155857SjA00 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            synchronized (c52796PtW) {
                                                try {
                                                    SystemClock.elapsedRealtime();
                                                    c52796PtW.A00 = c132756Mc2;
                                                    c52796PtW.A04 = c155857SjA00;
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            C132756Mc[] c132756McArrA012 = AbstractC157577aG.A01(list);
                                            long j4 = abstractC54000QlNA07 != null ? abstractC54000QlNA07.A01 : -1L;
                                            long j5 = c53442QHn.A00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                            C132756Mc c132756Mc3 = c132756McArrA012[0];
                                            C132756Mc c132756Mc4 = c132756Mc3;
                                            int i11 = 1;
                                            while (true) {
                                                length = c132756McArrA012.length;
                                                if (i11 >= length) {
                                                    break;
                                                }
                                                if (c132756McArrA012[i11].A05 > c132756Mc3.A05) {
                                                    c132756Mc3 = c132756McArrA012[i11];
                                                }
                                                i11++;
                                            }
                                            for (int i12 = 1; i12 < length; i12++) {
                                                int i13 = c132756McArrA012[i12].A05;
                                                int i14 = c132756Mc4.A05;
                                                if (i13 <= iA05) {
                                                    if (i13 > i14 || c132756Mc4.A05 > iA05) {
                                                        c132756Mc4 = c132756McArrA012[i12];
                                                    }
                                                } else if (i13 < i14) {
                                                    c132756Mc4 = c132756McArrA012[i12];
                                                }
                                            }
                                            if (c115825ca == null || (str = c115825ca.A01) == null) {
                                                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                            }
                                            boolean zA022 = c115825ca != null ? c115825ca.A02() : false;
                                            String str13 = c6nlA05.A0L;
                                            if (str13 == null) {
                                                str13 = "";
                                            }
                                            String str14 = c6nlA05.A0I;
                                            if (str14 == null) {
                                                str14 = "";
                                            }
                                            String str15 = c6nlA05.A0K;
                                            if (str15 == null) {
                                                str15 = "";
                                            }
                                            C53605QRf c53605QRf = new C53605QRf(c132756Mc2, c132756Mc3, c132756Mc4, str7, str, str13, str14, str15, "", arrayListA0t, c132756McArrA012, 1.0f, iA06, -1L, j4, -1L, j5, zA022);
                                            c52796PtW.A02 = c53605QRf;
                                            if (qktA02 != null) {
                                                int i15 = qktA02.A00;
                                                long j6 = qktA02.A01;
                                                long j7 = qktA02.A02;
                                                C132756Mc c132756Mc5 = abstractC54000QlNA06.A03;
                                                long j8 = c132756Mc5.A05;
                                                c53605QRf.A03(C6PB.A00(c132756Mc5).A07, i15, j6, j7, j8, j8);
                                                for (EnumC52239Phj enumC52239Phj : qktA02.A06) {
                                                    C53605QRf c53605QRf2 = c52796PtW.A02;
                                                    if (c53605QRf2 != null) {
                                                        C24750yX.A0G(enumC52239Phj, 0);
                                                        c53605QRf2.A0M.add(enumC52239Phj);
                                                    }
                                                }
                                                for (Pair pair : qktA02.A05) {
                                                    C53605QRf c53605QRf3 = c52796PtW.A02;
                                                    if (c53605QRf3 != null) {
                                                        Object obj = pair.first;
                                                        if (obj == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        Pfs pfs = (Pfs) obj;
                                                        Object obj2 = pair.second;
                                                        if (obj2 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        c53605QRf3.A02(pfs, (String) obj2);
                                                    }
                                                }
                                                if (c132756Mc2 == null || !c132756Mc5.equals(c132756Mc2)) {
                                                    c52796PtW.A00();
                                                }
                                            }
                                            int i16 = (int) c6nlA05.A04;
                                            C7YP c7yp4 = c7qmA03.A01;
                                            int i17 = c7yp4.A00;
                                            boolean z19 = c6nlA05.A0T;
                                            boolean z20 = c6nlA05.A0U;
                                            boolean z21 = c6nlA05.A0Q;
                                            if (c115825ca != null) {
                                                boolean zA023 = c115825ca.A02();
                                                long j9 = 0;
                                                if (!zA023) {
                                                    j9 = c6nlA05.A05;
                                                }
                                                c116475dj.A0H(c116035cz, vpsEventCallback, interfaceC165187nV, z13 ? C6J3.AUDIO_VIDEO : C6J3.VIDEO_ONLY, c139376fn, c9hy, abstractC54000QlNA06, c7yp4.A01, atomicReference, atomicReference2, i16, 2, i17, j9, c7qm.A01.A00, z19, z20, z21, z);
                                            }
                                        }
                                        i3 = 2019359089;
                                    } else {
                                        if (abstractC54000QlNA06 != null) {
                                            C116065d4 c116065d43 = new C116065d4(c116475dj.A02, c116035cz, null, c116015cw, null, null, abrContextAwareConfiguration, null, c115825ca, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
                                            c116475dj.A00 = c116065d43;
                                            int iA052 = c116065d43.A08.A05(str7, str8, AnonymousClass001.A0t(), AbstractC157577aG.A01(list), c116065d43.A0H.A02);
                                            C132756Mc c132756Mc6 = abstractC54000QlNA07 != null ? abstractC54000QlNA07.A03 : null;
                                            C155857Sj c155857SjA002 = C6N8.A00(abstractC54000QlNA06, list, -1, iA052);
                                            if (c155857SjA002 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            synchronized (c52796PtW) {
                                                try {
                                                    SystemClock.elapsedRealtime();
                                                    c52796PtW.A00 = c132756Mc6;
                                                    c52796PtW.A04 = c155857SjA002;
                                                } catch (Throwable th3) {
                                                    throw th3;
                                                }
                                            }
                                            C132756Mc[] c132756McArrA013 = AbstractC157577aG.A01(list);
                                            long j10 = abstractC54000QlNA07 != null ? abstractC54000QlNA07.A01 : -1L;
                                            long j11 = c53442QHn.A00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                            C132756Mc c132756Mc7 = c132756McArrA013[0];
                                            C132756Mc c132756Mc8 = c132756Mc7;
                                            int i18 = 1;
                                            while (true) {
                                                length2 = c132756McArrA013.length;
                                                if (i18 >= length2) {
                                                    break;
                                                }
                                                if (c132756McArrA013[i18].A05 > c132756Mc7.A05) {
                                                    c132756Mc7 = c132756McArrA013[i18];
                                                }
                                                i18++;
                                            }
                                            for (int i19 = 1; i19 < length2; i19++) {
                                                int i20 = c132756McArrA013[i19].A05;
                                                int i21 = c132756Mc8.A05;
                                                if (i20 <= iA052) {
                                                    if (i20 > i21 || c132756Mc8.A05 > iA052) {
                                                        c132756Mc8 = c132756McArrA013[i19];
                                                    }
                                                } else if (i20 < i21) {
                                                    c132756Mc8 = c132756McArrA013[i19];
                                                }
                                            }
                                            if (c115825ca == null || (str2 = c115825ca.A01) == null) {
                                                str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                            }
                                            boolean zA024 = c115825ca != null ? c115825ca.A02() : false;
                                            String str16 = c6nlA05.A0L;
                                            if (str16 == null) {
                                                str16 = "";
                                            }
                                            String str17 = c6nlA05.A0I;
                                            if (str17 == null) {
                                                str17 = "";
                                            }
                                            String str18 = c6nlA05.A0K;
                                            if (str18 == null) {
                                                str18 = "";
                                            }
                                            C53605QRf c53605QRf4 = new C53605QRf(c132756Mc6, c132756Mc7, c132756Mc8, str7, str2, str16, str17, str18, "", arrayListA0t, c132756McArrA013, 1.0f, iA06, -1L, j10, -1L, j11, zA024);
                                            c52796PtW.A02 = c53605QRf4;
                                            if (qktA02 != null) {
                                                int i22 = qktA02.A00;
                                                long j12 = qktA02.A01;
                                                long j13 = qktA02.A02;
                                                C132756Mc c132756Mc9 = abstractC54000QlNA06.A03;
                                                long j14 = c132756Mc9.A05;
                                                c53605QRf4.A03(C6PB.A00(c132756Mc9).A07, i22, j12, j13, j14, j14);
                                                for (EnumC52239Phj enumC52239Phj2 : qktA02.A06) {
                                                    C53605QRf c53605QRf5 = c52796PtW.A02;
                                                    if (c53605QRf5 != null) {
                                                        C24750yX.A0G(enumC52239Phj2, 0);
                                                        c53605QRf5.A0M.add(enumC52239Phj2);
                                                    }
                                                }
                                                for (Pair pair2 : qktA02.A05) {
                                                    C53605QRf c53605QRf6 = c52796PtW.A02;
                                                    if (c53605QRf6 != null) {
                                                        Object obj3 = pair2.first;
                                                        if (obj3 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        Pfs pfs2 = (Pfs) obj3;
                                                        Object obj4 = pair2.second;
                                                        if (obj4 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        c53605QRf6.A02(pfs2, (String) obj4);
                                                    }
                                                }
                                                if (c132756Mc6 == null || !c132756Mc9.equals(c132756Mc6)) {
                                                    c52796PtW.A00();
                                                }
                                            }
                                            int i23 = (int) c6nlA05.A04;
                                            C7YP c7yp5 = c7qmA03.A01;
                                            int i24 = c7yp5.A00;
                                            boolean z22 = c6nlA05.A0T;
                                            boolean z23 = c6nlA05.A0U;
                                            boolean z24 = c6nlA05.A0Q;
                                            if (c115825ca != null) {
                                                boolean zA025 = c115825ca.A02();
                                                long j15 = 0;
                                                if (!zA025) {
                                                    j15 = c6nlA05.A05;
                                                }
                                                c116475dj2 = c116475dj;
                                                c116475dj2.A0H(c116035cz, vpsEventCallback, interfaceC165187nV, z13 ? C6J3.AUDIO_VIDEO : C6J3.VIDEO_ONLY, c139376fn, c9hy, abstractC54000QlNA06, c7yp5.A01, atomicReference, atomicReference2, i23, 2, i24, j15, c7qm.A01.A00, z22, z23, z24, z);
                                            }
                                        }
                                        if (z13 && !z14) {
                                            int i25 = (int) c6nlA05.A04;
                                            C7YP c7yp6 = c7qmA03.A00;
                                            int i26 = c7yp6.A00;
                                            boolean z25 = c6nlA05.A0T;
                                            boolean z26 = c6nlA05.A0U;
                                            boolean z27 = c6nlA05.A0Q;
                                            if (c115825ca == null) {
                                                long j16 = c115825ca.A02() ? 0L : c6nlA05.A05;
                                                c116475dj2.A0H(null, vpsEventCallback, null, C6J3.AUDIO_VIDEO, c139376fn, c9hy, abstractC54000QlNA062, c7yp6.A01, atomicReference, atomicReference2, i25, 1, i26, j16, c7qm.A00.A00, z25, z26, z27, z);
                                            }
                                        }
                                        i3 = 934682932;
                                    }
                                    C02M.A00(i3);
                                    i = -1527493412;
                                } else {
                                    if (heroPlayerSetting.prefetchAudioFirstForStoriesAds) {
                                        C131986Jb c131986Jb5 = c139376fn.A0D;
                                        if (!c131986Jb5.A0U || !"ig_stories".equals(c131986Jb5.A0D)) {
                                        }
                                    }
                                    if (abstractC54000QlNA06 != null) {
                                    }
                                    if (z13) {
                                        int i252 = (int) c6nlA05.A04;
                                        C7YP c7yp62 = c7qmA03.A00;
                                        int i262 = c7yp62.A00;
                                        boolean z252 = c6nlA05.A0T;
                                        boolean z262 = c6nlA05.A0U;
                                        boolean z272 = c6nlA05.A0Q;
                                        if (c115825ca == null) {
                                        }
                                    }
                                    i3 = 934682932;
                                    C02M.A00(i3);
                                    i = -1527493412;
                                }
                            } catch (Throwable th4) {
                                C02M.A00(77814717);
                                throw th4;
                            }
                        }
                    }
                } else {
                    c7qlA01 = C6N8.A01(context, c6kaA00, new R9L(vpsEventCallback, c139376fn, 3), new R9V(vpsEventCallback, c139376fn), c6nlA05, z2, z3, z4, z5);
                    if (c7qlA01 != null) {
                    }
                }
            }
            C02M.A00(i);
        } catch (Throwable th5) {
            C02M.A00(-1907686772);
            throw th5;
        }
    }

    public static final void A0A(EnumC139366fm enumC139366fm, C116475dj c116475dj, C51122OkS c51122OkS) {
        HeroPlayerSetting heroPlayerSetting;
        boolean z;
        C157017Xm c157017Xm;
        C139376fn c139376fn;
        C157017Xm c157017Xm2;
        C139376fn c139376fn2;
        int size;
        C02M.A05("UnifiedPrefetchManager.queueTask", -460314786);
        try {
            boolean z2 = c116475dj.A0Q;
            if (z2 && (c157017Xm2 = c116475dj.A08) != null && (c139376fn2 = c51122OkS.A03) != null) {
                LinkedList linkedList = c116475dj.A03.A05;
                synchronized (linkedList) {
                    try {
                        size = linkedList.size();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                P5K p5k = new P5K(EnumC132206Jy.A0b);
                p5k.mRequest = c139376fn2;
                p5k.mTaskQueueSize = size;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c157017Xm2.A00.A0L.ADL(p5k);
            }
            if (enumC139366fm != EnumC139366fm.Unspecified) {
                heroPlayerSetting = c116475dj.A0C;
                z = false;
                if (!heroPlayerSetting.gen.update_queue_behavior_check_for_prefetch_task_enqueue ? enumC139366fm == EnumC139366fm.Front || enumC139366fm == EnumC139366fm.Urgent_front : enumC139366fm == EnumC139366fm.Front || enumC139366fm == EnumC139366fm.Urgent_front || enumC139366fm == EnumC139366fm.Urgent_front_wth_h3_p3 || enumC139366fm == EnumC139366fm.Urgent_front_wth_h3_p0) {
                    z = true;
                }
            } else {
                heroPlayerSetting = c116475dj.A0C;
                z = heroPlayerSetting.prefetchTaskQueuePutInFront;
            }
            if (heroPlayerSetting.gen.rethrow_io_exception_from_prefetch_task) {
                c51122OkS.A00 = true;
            }
            C116495dl c116495dl = c116475dj.A03;
            c116495dl.A04(c51122OkS, heroPlayerSetting.prefetchTaskQueueRetryNumber, z);
            if (z2 && (c157017Xm = c116475dj.A08) != null && (c139376fn = c51122OkS.A03) != null) {
                LinkedList linkedList2 = c116495dl.A05;
                synchronized (linkedList2) {
                    try {
                        linkedList2.size();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                P5I p5i = new P5I(EnumC132206Jy.A0a);
                p5i.mRequest = c139376fn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c157017Xm.A00.A0L.ADL(p5i);
            }
            C02M.A00(791030036);
        } catch (Throwable th3) {
            C02M.A00(970575781);
            throw th3;
        }
    }

    public static final void A0B(C116475dj c116475dj, List list) {
        String str;
        for (Object obj : list) {
            C139376fn c139376fnA00 = AbstractC157587aH.A00(obj);
            if (c139376fnA00 != null && (str = c139376fnA00.A0R) != null && !A0C(c116475dj, str)) {
                Map map = c116475dj.A0G;
                if (!map.containsKey(str) || map.size() >= 10) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(obj);
                    map.put(str, linkedList);
                } else {
                    List list2 = (List) map.get(str);
                    if (list2 != null) {
                        list2.add(obj);
                    }
                }
            }
        }
    }

    public static final boolean A0C(C116475dj c116475dj, String str) {
        if (str != null && str.length() != 0) {
            if (!c116475dj.A0C.useExactVddModuleNamesForPrefetchCancellation) {
                return AbstractC18130li.A0V(str, "fb_shorts", false);
            }
            if (str.equals(C18M.A00(414)) || str.equals(C18M.A00(599)) || str.equals(C18M.A00(614))) {
                return true;
            }
        }
        return false;
    }

    private final boolean A0D(AbstractC54000QlN abstractC54000QlN, String str) {
        C115825ca c115825ca;
        List listA0t;
        HeroPlayerSetting heroPlayerSetting = this.A0C;
        String str2 = heroPlayerSetting.prefetchSubOriginBlockList;
        boolean z = false;
        if (str2 != null) {
            List listA0x = AbstractC93744aC.A0x(str2, ";", 0);
            if (listA0x.isEmpty()) {
                listA0t = C17700kr.A00;
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                List listA1H = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b, strArrA1b.length));
                if (str != null) {
                    z = true;
                }
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                List listA1H2 = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b2, strArrA1b2.length));
                if (str != null && listA1H2.contains(str)) {
                    z = true;
                }
            }
        }
        if (z || (((c115825ca = this.A07) == null || !c115825ca.A02()) && heroPlayerSetting.avoidSecondPhaseOnCell)) {
            return false;
        }
        if (!heroPlayerSetting.enableSecondPhasePrefetchWebm) {
            String strA08 = abstractC54000QlN.A08();
            C24750yX.A0C(strA08);
            if (AbstractC18130li.A0V(strA08, "webm", false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0E(boolean z) {
        boolean z2;
        boolean z3;
        C115825ca c115825ca;
        HeroPlayerSetting heroPlayerSetting = this.A0C;
        if (heroPlayerSetting.disableSecondPhasePrefetchPerVideo) {
            z2 = z;
        }
        C115755cT c115755cT = this.A0B;
        if (c115755cT == null || C115755cT.A01(c115755cT, 12) != 1 || (c115825ca = this.A07) == null) {
            z3 = false;
        } else {
            z3 = true;
            if (c115825ca.A02()) {
            }
        }
        return !(!heroPlayerSetting.enableSecondPhasePrefetch || z3 || heroPlayerSetting.gen.disable_second_phase_prefetch || z2);
    }

    private final void A0H(InterfaceC56114RwE interfaceC56114RwE, VpsEventCallback vpsEventCallback, InterfaceC165187nV interfaceC165187nV, C6J3 c6j3, C139376fn c139376fn, C9HY c9hy, AbstractC54000QlN abstractC54000QlN, Integer num, AtomicReference atomicReference, AtomicReference atomicReference2, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        InterfaceC56096Rvl interfaceC56096RvlA03;
        int i4;
        int i5;
        C132756Mc c132756Mc;
        boolean z5;
        QL1 ql1;
        String str;
        int i6;
        C02M.A05("UnifiedPrefetchManager.scheduleVodInitAndFirstSegmentToPrefetch", 524661035);
        try {
            C131986Jb c131986Jb = c139376fn.A0D;
            String str2 = c131986Jb.A0C;
            String str3 = c131986Jb.A0D;
            String str4 = c131986Jb.A0E;
            String str5 = c131986Jb.A0K;
            if (str5 == null) {
                i4 = -682003553;
            } else {
                boolean z6 = c131986Jb.A0T;
                boolean z7 = c131986Jb.A0U;
                EnumC139366fm enumC139366fm = c139376fn.A0C;
                boolean z8 = c139376fn.A0L;
                long j3 = c139376fn.A08;
                long j4 = c139376fn.A06;
                String str6 = c139376fn.A0S;
                String str7 = c139376fn.A0R;
                boolean z9 = c139376fn.A0V;
                boolean z10 = c139376fn.A0U;
                boolean z11 = c139376fn.A0I;
                boolean z12 = c139376fn.A0T;
                String str8 = c131986Jb.A0B;
                HeroPlayerSetting heroPlayerSetting = this.A0C;
                EnumC115985cs enumC115985cs = heroPlayerSetting.gen.use_original_prefetch_content_type ? c131986Jb.A07 : EnumC115985cs.GENERAL;
                long j5 = i;
                if (j3 >= j5) {
                    j3 = -1;
                }
                String str9 = abstractC54000QlN != null ? abstractC54000QlN.A03.A0Y : null;
                if (str9 == null) {
                    str9 = "";
                }
                AbstractC103564sq.A02("UnifiedPrefetchManager", "video: %s representation id: %s, width: %d from origin %s and suborigin %s and source(tag) %s is being prefetched", str5, str9, Integer.valueOf(abstractC54000QlN != null ? abstractC54000QlN.A03.A0Q : 0), str2, str3, str6);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (abstractC54000QlN != null) {
                    interfaceC56096RvlA03 = abstractC54000QlN.A03();
                    C53607QRo c53607QRo = abstractC54000QlN.A04;
                    if (c53607QRo != null) {
                        if (interfaceC56096RvlA03 != null) {
                            arrayListA0t.add(C18O.A09(AbstractC93744aC.A07(c53607QRo, abstractC54000QlN), (int) c53607QRo.A01));
                            long jAow = interfaceC56096RvlA03.Aow();
                            long jBCc = (interfaceC56096RvlA03.BCc(j5) + jAow) - 1;
                            if (jBCc == -1) {
                                jBCc = jAow;
                            }
                            if (jAow <= jBCc) {
                                int i7 = i3;
                                while (true) {
                                    C53607QRo c53607QRoBCg = interfaceC56096RvlA03.BCg(jAow);
                                    int i8 = (int) c53607QRoBCg.A01;
                                    long jAkt = interfaceC56096RvlA03.Akt(jAow, -9223372036854775807L);
                                    if (i8 < 0) {
                                        i8 = (int) (((jAkt / 1000000.0f) * abstractC54000QlN.A03.A05) / 8.0f);
                                    }
                                    if (jAkt <= heroPlayerSetting.maxDurationUsForFullSegmentPrefetch) {
                                        i6 = -1;
                                    } else {
                                        i6 = i3;
                                        if (i7 < i8) {
                                            i6 = i7;
                                        }
                                    }
                                    arrayListA0t.add(C18O.A09(AbstractC93744aC.A07(c53607QRoBCg, abstractC54000QlN), i6));
                                    i7 -= i8;
                                    if (i7 < 0 || jAow == jBCc) {
                                        break;
                                    } else {
                                        jAow++;
                                    }
                                }
                            }
                        } else {
                            arrayListA0t.add(C18O.A09(AbstractC93744aC.A07(c53607QRo, abstractC54000QlN), i3));
                        }
                    }
                } else {
                    interfaceC56096RvlA03 = null;
                }
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Integer num2 = (Integer) pair.second;
                    AbstractC103564sq.A02("UnifiedPrefetchManager", "video prefetch: %s url: %s %d", str5, pair.first, num2);
                    C131986Jb c131986Jb2 = new C131986Jb((Uri) pair.first, null, enumC115985cs, EnumC131996Jc.DASH_VOD, str5, str8, str2, str3, str4, c6j3.toString(), null, null, C05A.A0E(), -1, -1, i, -1L, -1L, false, false, z6, z7, false, false);
                    String strA05 = abstractC54000QlN != null ? abstractC54000QlN.A05() : null;
                    C24750yX.A0F(num2);
                    int iIntValue = num2.intValue();
                    if (abstractC54000QlN != null) {
                        c132756Mc = abstractC54000QlN.A03;
                        i5 = c132756Mc.A05;
                    } else {
                        i5 = 0;
                        c132756Mc = null;
                    }
                    String str10 = C6PB.A00(c132756Mc).A07;
                    if (str10 == null) {
                        str10 = "";
                    }
                    C139376fn c139376fn2 = new C139376fn(null, null, EnumC115975cr.PREFETCH, new C103414sZ(), enumC139366fm, c131986Jb2, num, strA05, str10, "UnifiedPrefetchManager", str6, str7, iIntValue, i2, 0, i5, i, j2, j3, j4, z8, false, z9, z10, z11, z12, false);
                    if (i2 == 2) {
                        z5 = atomicReference2 != null;
                    } else {
                        if (atomicReference != null) {
                        }
                    }
                    if (A0E(z11) && interfaceC56096RvlA03 == null && z5 && !z9) {
                        z9 = false;
                        ql1 = new QL1(interfaceC56114RwE, vpsEventCallback, interfaceC165187nV, c139376fn2, this, c9hy, abstractC54000QlN, atomicReference2, atomicReference, i2, i3, j, z, z2, z3);
                    } else {
                        ql1 = null;
                    }
                    if (abstractC54000QlN == null || (str = abstractC54000QlN.A03.A0Y) == null) {
                        str = "";
                    }
                    boolean zA1P = AnonymousClass001.A1P(i2, 2);
                    EnumC139366fm enumC139366fm2 = c139376fn2.A0C;
                    C24750yX.A0B(enumC139366fm2);
                    EnumC139476fx enumC139476fxA0F = A0F(enumC139366fm2);
                    AtomicReference atomicReference3 = atomicReference;
                    if (i2 == 2) {
                        atomicReference3 = atomicReference2;
                    }
                    A0G(interfaceC56114RwE, enumC139476fxA0F, vpsEventCallback, interfaceC165187nV, c139376fn2, ql1, c9hy, A05(vpsEventCallback, c139376fn2, this), abstractC54000QlN, str5, str, atomicReference3, j, zA1P, z, z2, z3, z4);
                }
                i4 = 1566634178;
            }
            C02M.A00(i4);
        } catch (Throwable th) {
            C02M.A00(-689484013);
            throw th;
        }
    }

    public EnumC139476fx A0F(EnumC139366fm enumC139366fm) {
        C24750yX.A0G(enumC139366fm, 0);
        switch (enumC139366fm.ordinal()) {
            case 3:
                return EnumC139476fx.LOW;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return EnumC139476fx.URGENT;
            default:
                return EnumC139476fx.HIGH;
        }
    }

    public void A0G(InterfaceC56114RwE interfaceC56114RwE, EnumC139476fx enumC139476fx, VpsEventCallback vpsEventCallback, InterfaceC165187nV interfaceC165187nV, C139376fn c139376fn, QL1 ql1, C9HY c9hy, C6NL c6nl, AbstractC54000QlN abstractC54000QlN, String str, String str2, AtomicReference atomicReference, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(enumC139476fx, 8);
        C02M.A05("UnifiedPrefetchManager.prefetchVodGivenPrefetchRequest", -323507045);
        try {
            C139486fy c139486fyA04 = A04(interfaceC56114RwE, enumC139476fx, vpsEventCallback, interfaceC165187nV, c139376fn, ql1, this, c9hy, c6nl, abstractC54000QlN, str == null ? "" : str, str2, atomicReference, j, z, z2, z3, z4, z5);
            C131986Jb c131986Jb = c139376fn.A0D;
            AbstractC103564sq.A02("UnifiedPrefetchManager", "video: %s queuing prefetch task, from origin %s subOrigin %s with tag %s and module %s", str, c131986Jb.A0C, c131986Jb.A0D, c139376fn.A0S, c139376fn.A0R);
            if (this.A0C.abrSetting.enableDelayedPrefetchQualitySelection) {
                c139486fyA04.APC();
                c139486fyA04.BwM();
            } else {
                EnumC139366fm enumC139366fm = c139376fn.A0C;
                C24750yX.A0B(enumC139366fm);
                A0A(enumC139366fm, this, c139486fyA04);
            }
            C02M.A00(-1641364209);
        } catch (Throwable th) {
            C02M.A00(-1521360260);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x009a A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:74:0x0009, B:76:0x001e, B:78:0x0024, B:81:0x0054, B:83:0x005c, B:85:0x0060, B:87:0x0064, B:89:0x006a, B:91:0x0072, B:94:0x007d, B:96:0x0084, B:98:0x0088, B:101:0x0092, B:103:0x009a, B:106:0x00a2, B:109:0x00aa, B:115:0x00b8, B:117:0x00bc, B:121:0x00c8, B:123:0x00d7, B:125:0x0101, B:128:0x0107, B:130:0x010c, B:131:0x0115, B:133:0x011b, B:134:0x011f, B:80:0x002a), top: B:141:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00d7 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:74:0x0009, B:76:0x001e, B:78:0x0024, B:81:0x0054, B:83:0x005c, B:85:0x0060, B:87:0x0064, B:89:0x006a, B:91:0x0072, B:94:0x007d, B:96:0x0084, B:98:0x0088, B:101:0x0092, B:103:0x009a, B:106:0x00a2, B:109:0x00aa, B:115:0x00b8, B:117:0x00bc, B:121:0x00c8, B:123:0x00d7, B:125:0x0101, B:128:0x0107, B:130:0x010c, B:131:0x0115, B:133:0x011b, B:134:0x011f, B:80:0x002a), top: B:141:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0115 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:74:0x0009, B:76:0x001e, B:78:0x0024, B:81:0x0054, B:83:0x005c, B:85:0x0060, B:87:0x0064, B:89:0x006a, B:91:0x0072, B:94:0x007d, B:96:0x0084, B:98:0x0088, B:101:0x0092, B:103:0x009a, B:106:0x00a2, B:109:0x00aa, B:115:0x00b8, B:117:0x00bc, B:121:0x00c8, B:123:0x00d7, B:125:0x0101, B:128:0x0107, B:130:0x010c, B:131:0x0115, B:133:0x011b, B:134:0x011f, B:80:0x002a), top: B:141:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x002a A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:74:0x0009, B:76:0x001e, B:78:0x0024, B:81:0x0054, B:83:0x005c, B:85:0x0060, B:87:0x0064, B:89:0x006a, B:91:0x0072, B:94:0x007d, B:96:0x0084, B:98:0x0088, B:101:0x0092, B:103:0x009a, B:106:0x00a2, B:109:0x00aa, B:115:0x00b8, B:117:0x00bc, B:121:0x00c8, B:123:0x00d7, B:125:0x0101, B:128:0x0107, B:130:0x010c, B:131:0x0115, B:133:0x011b, B:134:0x011f, B:80:0x002a), top: B:141:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x007d A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:74:0x0009, B:76:0x001e, B:78:0x0024, B:81:0x0054, B:83:0x005c, B:85:0x0060, B:87:0x0064, B:89:0x006a, B:91:0x0072, B:94:0x007d, B:96:0x0084, B:98:0x0088, B:101:0x0092, B:103:0x009a, B:106:0x00a2, B:109:0x00aa, B:115:0x00b8, B:117:0x00bc, B:121:0x00c8, B:123:0x00d7, B:125:0x0101, B:128:0x0107, B:130:0x010c, B:131:0x0115, B:133:0x011b, B:134:0x011f, B:80:0x002a), top: B:141:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(VpsEventCallback vpsEventCallback, C139376fn c139376fn, C9HY c9hy) {
        int i;
        int length;
        boolean z;
        List list;
        boolean z2;
        C115825ca c115825ca;
        C115755cT c115755cT;
        C131986Jb c131986Jb;
        String str;
        C02M.A05("UnifiedPrefetchManager.prefetchDashVod", 1217238307);
        try {
            String str2 = c139376fn.A0S;
            C24750yX.A0B(str2);
            List list2 = this.A0E;
            if (list2.contains("<ALL>") || ((length = str2.length()) != 0 && list2.contains(str2))) {
                C131986Jb c131986Jb2 = c139376fn.A0D;
                String strA15 = AbstractC10760Rg.A15("Video Id ", c131986Jb2.A0K, " with tag ", str2, " from suborigin ", c131986Jb2.A0D, " is blocked for prefetch");
                AbstractC103564sq.A03("UnifiedPrefetchManager", strA15, new Object[0]);
                vpsEventCallback.ADL(new P5R(c139376fn.A0D.A0K, "PREFETCH_MANAGER", "PREFETCH_TAG_BLOCKED", strA15));
                i = -1958498756;
            } else if (!str2.equals("Groot") || (c131986Jb = c139376fn.A0D) == null || (str = c131986Jb.A0D) == null || str.length() == 0) {
                HeroPlayerSetting heroPlayerSetting = this.A0C;
                if (!heroPlayerSetting.useNetworkAwareEnablePrefetchTagBlocklist || (c115755cT = this.A0B) == null) {
                    z = false;
                    list = this.A0D;
                    if (list.isEmpty()) {
                        boolean z3 = list.contains("<ALL>");
                        if (list.isEmpty() || length == 0) {
                            z2 = false;
                            if (z || ((!z3 && !z2) || ((c115825ca = this.A07) != null && c115825ca.A02()))) {
                                C139726gN.A01.A00(c139376fn.A0D);
                                if (!heroPlayerSetting.abrSetting.enableDelayedPrefetchQualitySelection) {
                                    RunnableC54966RUw runnableC54966RUw = new RunnableC54966RUw(vpsEventCallback, c139376fn, this, c9hy);
                                    String str3 = c139376fn.A0D.A0K;
                                    C24750yX.A0B(str3);
                                    EnumC139366fm enumC139366fm = c139376fn.A0C;
                                    C24750yX.A0B(enumC139366fm);
                                    EnumC139476fx enumC139476fxA0F = A0F(enumC139366fm);
                                    C24750yX.A0G(enumC139476fxA0F, 3);
                                    C154967Ll c154967Ll = new C154967Ll(enumC139476fxA0F, c139376fn, null, c9hy, str3, null, true);
                                    c154967Ll.A02 = runnableC54966RUw;
                                    c154967Ll.A01 = heroPlayerSetting;
                                    c154967Ll.A00 = vpsEventCallback;
                                    if (!heroPlayerSetting.isIgVideoQplPipelineEnabled) {
                                        boolean z4 = heroPlayerSetting.isVideoPrefetchQplPipelineEnabled;
                                        c154967Ll.A03 = z4;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        EnumC139366fm enumC139366fm2 = c139376fn.A0C;
                                        C24750yX.A0B(enumC139366fm2);
                                        A0A(enumC139366fm2, this, c154967Ll);
                                    }
                                } else if (heroPlayerSetting.gen.enable_prefetch_graphql_retry) {
                                    A08(vpsEventCallback, c139376fn, this, c9hy, false);
                                } else {
                                    A09(vpsEventCallback, c139376fn, this, c9hy, false);
                                }
                                i = 1352852827;
                            }
                        } else {
                            boolean zContains = list.contains(str2);
                            z2 = true;
                            if (!zContains) {
                            }
                            if (z) {
                            }
                            C139726gN.A01.A00(c139376fn.A0D);
                            if (!heroPlayerSetting.abrSetting.enableDelayedPrefetchQualitySelection) {
                            }
                            i = 1352852827;
                        }
                    }
                } else {
                    z = true;
                    if (C115755cT.A01(c115755cT, 14) != 1) {
                    }
                    list = this.A0D;
                    if (list.isEmpty()) {
                    }
                }
            } else {
                List list3 = this.A0F;
                if (list3.isEmpty() || !list3.contains(c139376fn.A0D.A0D)) {
                }
                C131986Jb c131986Jb22 = c139376fn.A0D;
                String strA152 = AbstractC10760Rg.A15("Video Id ", c131986Jb22.A0K, " with tag ", str2, " from suborigin ", c131986Jb22.A0D, " is blocked for prefetch");
                AbstractC103564sq.A03("UnifiedPrefetchManager", strA152, new Object[0]);
                vpsEventCallback.ADL(new P5R(c139376fn.A0D.A0K, "PREFETCH_MANAGER", "PREFETCH_TAG_BLOCKED", strA152));
                i = -1958498756;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(626314800);
            throw th;
        }
    }
}
