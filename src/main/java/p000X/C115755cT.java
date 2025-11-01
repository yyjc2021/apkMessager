package p000X;

import android.os.SystemClock;
import android.util.Pair;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115755cT {
    public static final int[] A0A = {8000, 0, 500, 2000, 500, 2000, 500, 2000, 8000, 500, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS, 1, 1, 0, 0, 500, 2000, 0, 0, 0};
    public long A00;
    public boolean A01;
    public boolean A02;
    public EnumC115775cV A03;
    public final long A04;
    public final InterfaceC165427nw A05;
    public final List A06;
    public final boolean A07;
    public final C115765cU[] A08;
    public final List A09;

    public C115755cT(HeroPlayerSetting heroPlayerSetting, InterfaceC165427nw interfaceC165427nw) {
        this.A08 = new C115765cU[]{A03(heroPlayerSetting.fetchHttpReadTimeoutMsConfig), A03(heroPlayerSetting.concatenatedMsPerLoadConfig), A03(heroPlayerSetting.minBufferMsConfig), A03(heroPlayerSetting.minRebufferMsConfig), A03(heroPlayerSetting.liveMinBufferMsConfig), A03(heroPlayerSetting.liveMinRebufferMsConfig), A03(heroPlayerSetting.fbstoriesMinBufferMsConfig), A03(heroPlayerSetting.fbstoriesMinRebufferMsConfig), A03(heroPlayerSetting.fetchCacheSourceHttpConnectTimeoutMsConfig), A03(heroPlayerSetting.minMicroRebufferMsConfig), A03(heroPlayerSetting.wifiMaxWatermarkMsConfig), A03(heroPlayerSetting.cellMaxWatermarkMsConfig), A03(heroPlayerSetting.networkAwareDisableSecondPhasePrefetch), A03(heroPlayerSetting.networkAwareHttpPriorityIncrementalForStreaming), A03(heroPlayerSetting.networkAwareEnablePrefetchTagBlocklist), A03(heroPlayerSetting.networkAwareEnablePartialSegmentPrefetch), A03(heroPlayerSetting.productOverrideMinBufferMs), A03(heroPlayerSetting.productOverrideMinRebufferMs), A03(heroPlayerSetting.networkAwareEnablePartialSegmentPrefetchForFollowupPrefetch), A03(heroPlayerSetting.networkAwareUseWatchProbabilityForPrefetch), A03(heroPlayerSetting.networkAwareFetchPrefetchableInGraphQLQuery)};
        int i = 0;
        this.A01 = false;
        this.A02 = false;
        this.A03 = EnumC115775cV.UNKNOWN;
        this.A07 = heroPlayerSetting.useAccumulatorForBw;
        EnumC115775cV enumC115775cV = EnumC115775cV.DEGRADED;
        C115405bn c115405bn = heroPlayerSetting.latencyBoundMsConfig;
        Pair pair = new Pair(enumC115775cV, Integer.valueOf(c115405bn.degradedValue));
        EnumC115775cV enumC115775cV2 = EnumC115775cV.POOR;
        Pair pair2 = new Pair(enumC115775cV2, Integer.valueOf(c115405bn.poorValue));
        EnumC115775cV enumC115775cV3 = EnumC115775cV.MODERATE;
        Pair pair3 = new Pair(enumC115775cV3, Integer.valueOf(c115405bn.moderateValue));
        EnumC115775cV enumC115775cV4 = EnumC115775cV.GOOD;
        this.A06 = Collections.unmodifiableList(Arrays.asList(pair, pair2, pair3, new Pair(enumC115775cV4, Integer.valueOf(c115405bn.goodValue))));
        C115405bn c115405bn2 = heroPlayerSetting.qualityMapperBoundMsConfig;
        this.A09 = Collections.unmodifiableList(Arrays.asList(new Pair(enumC115775cV, Integer.valueOf(c115405bn2.degradedValue)), new Pair(enumC115775cV2, Integer.valueOf(c115405bn2.poorValue)), new Pair(enumC115775cV3, Integer.valueOf(c115405bn2.moderateValue)), new Pair(enumC115775cV4, Integer.valueOf(c115405bn2.goodValue))));
        while (true) {
            if (this.A08[i] == null) {
                i++;
                if (i >= 21) {
                    break;
                }
            } else {
                this.A01 = true;
                break;
            }
        }
        this.A05 = interfaceC165427nw;
        this.A04 = heroPlayerSetting.minDelayToRefreshTigonBitrateMs;
    }

    public static int A00(C115755cT c115755cT) {
        EnumC115775cV enumC115775cV;
        if (c115755cT.A05 != null) {
            C115765cU[] c115765cUArr = c115755cT.A08;
            if (c115765cUArr[1] != null) {
                long j = -1;
                if (c115755cT.A07) {
                    long j2 = C115075bE.A00().A04(null).ttfbMs;
                    if (j2 >= 0) {
                        j = j2;
                    }
                }
                List list = c115755cT.A06;
                if (j >= 0) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            enumC115775cV = EnumC115775cV.EXCELLENT;
                            break;
                        }
                        Pair pair = (Pair) it.next();
                        if (j > AnonymousClass001.A01(pair.second)) {
                            enumC115775cV = (EnumC115775cV) pair.first;
                            break;
                        }
                    }
                } else {
                    enumC115775cV = EnumC115775cV.UNKNOWN;
                }
                if (enumC115775cV != c115755cT.A03) {
                    c115755cT.A03 = enumC115775cV;
                    c115765cUArr[1].A01(enumC115775cV);
                }
            }
        }
        return c115755cT.A08[1].A00;
    }

    public static int A01(C115755cT c115755cT, int i) {
        C115765cU c115765cU;
        int i2;
        C115765cU[] c115765cUArr = c115755cT.A08;
        if (c115765cUArr[i] == null) {
            return A0A[i];
        }
        if (c115755cT.A01 && c115755cT.A05 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - c115755cT.A00 > c115755cT.A04) {
                EnumC115775cV enumC115775cVA02 = A02(c115755cT);
                int i3 = 0;
                c115755cT.A02 = enumC115775cVA02 == EnumC115775cV.EXCELLENT;
                loop0: while (true) {
                    C115765cU c115765cU2 = c115765cUArr[i3];
                    if (c115765cU2 != null) {
                        c115765cU2.A01(enumC115775cVA02);
                    }
                    do {
                        i3++;
                        if (i3 >= 21) {
                            break loop0;
                        }
                    } while (i3 == 1);
                }
                c115755cT.A00 = jElapsedRealtime;
            }
        }
        if ((i == 4 || i == 5 || i == 2 || i == 3) && c115765cUArr[i].A01.useMLPrediction) {
            synchronized (A0E.class) {
                synchronized (A0E.A00) {
                }
            }
            C48385N1x c48385N1x = (C48385N1x) A0E.A01.get();
            if (c48385N1x != null) {
                if (i == 2 || (i != 3 && i == 4)) {
                    c115765cU = c115765cUArr[i];
                    i2 = c48385N1x.A00;
                } else {
                    c115765cU = c115765cUArr[i];
                    i2 = c48385N1x.A01;
                }
                if (c115765cU.A01.useMLPrediction) {
                    c115765cU.A00 = i2;
                }
            }
        }
        if (c115765cUArr[i].A01.useSmartPlayerDecision && (i == 11 || i == 10)) {
            int iA01 = AbstractC116675e3.A01(EnumC116765eC.A03, AbstractC116675e3.A08, true);
            if (iA01 > 0) {
                C115765cU c115765cU3 = c115765cUArr[i];
                if (c115765cU3.A01.useSmartPlayerDecision) {
                    c115765cU3.A00 = iA01;
                }
            }
        }
        return c115765cUArr[i].A00;
    }

    public static EnumC115775cV A02(C115755cT c115755cT) {
        long j = -1;
        if (c115755cT.A07) {
            long jA01 = C115075bE.A00().A01();
            if (jA01 >= 0) {
                j = jA01;
            }
        }
        List<Pair> list = c115755cT.A09;
        if (j < 0) {
            return EnumC115775cV.UNKNOWN;
        }
        for (Pair pair : list) {
            if (j < ((Number) pair.second).intValue()) {
                return (EnumC115775cV) pair.first;
            }
        }
        return EnumC115775cV.EXCELLENT;
    }

    public static C115765cU A03(C115405bn c115405bn) {
        if (c115405bn != null) {
            return new C115765cU(c115405bn);
        }
        return null;
    }

    public C115755cT() {
        this(HeroPlayerSetting.A01, null);
    }
}
