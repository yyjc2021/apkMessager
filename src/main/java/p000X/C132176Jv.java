package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.6Jv */
/* loaded from: classes4.dex */
public final class C132176Jv {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public InterfaceC56114RwE A05;
    public EnumC115515by A06;
    public String A07;
    public String A08;
    public boolean A09;
    public long A0A;
    public final Handler A0B;
    public final EnumC115515by A0C;
    public final C115875cf A0D;
    public final HeroPlayerSetting A0E;
    public final Runnable A0F;
    public final VpsEventCallback A0G;
    public final InterfaceC55707Rn8 A0H;
    public final C132016Je A0I;

    public C132176Jv(Handler handler, VpsEventCallback vpsEventCallback, InterfaceC55707Rn8 interfaceC55707Rn8, C132016Je c132016Je, C115875cf c115875cf, HeroPlayerSetting heroPlayerSetting) {
        C24750yX.A0G(handler, 1);
        this.A0B = handler;
        this.A0E = heroPlayerSetting;
        this.A0I = c132016Je;
        this.A0D = c115875cf;
        this.A0G = vpsEventCallback;
        this.A0H = interfaceC55707Rn8;
        this.A02 = c132016Je.A0G;
        this.A04 = SystemClock.elapsedRealtime();
        this.A0A = -1L;
        EnumC115515by enumC115515byA00 = A00(this);
        this.A0C = enumC115515byA00;
        this.A06 = enumC115515byA00;
        this.A0F = new Runnable() { // from class: X.6Jw
            public static final String __redex_internal_original_name = "LiveLatencySelector$scheduledLatencyLevelCheck$1";

            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        this.A09 = true;
        this.A08 = "";
        this.A06 = A01(enumC115515byA00, this).startPlaybackWithRegularLatency ? EnumC115515by.A04 : this.A06;
        A06();
        long j = A01(this.A06, this).minPlaybackDurationToFallbackMs;
        if (j > 0) {
            this.A0B.postDelayed(this.A0F, j);
        }
        A02(enumC115515byA00, this.A06, this, AbstractC10760Rg.A0Z("Initial:", this.A08));
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC115515by A00(C132176Jv c132176Jv) {
        String str;
        Map map;
        EnumC115515by enumC115515by;
        String str2;
        int i;
        Map map2;
        Map map3;
        HeroPlayerSetting heroPlayerSetting = c132176Jv.A0E;
        int i2 = heroPlayerSetting.streamLatencyToggleStateOverride;
        if (i2 != 2) {
            if (i2 == 1 || (i = c132176Jv.A02) == 1) {
                if (c132176Jv.A0I.A0R.A0V && (map = heroPlayerSetting.liveLatencySettings) != null) {
                    enumC115515by = EnumC115515by.A05;
                    if (map.containsKey(enumC115515by) && !heroPlayerSetting.disableUllBasedOnHoldout) {
                        str2 = "ToggleLow+LLClassifier";
                    }
                }
                return EnumC115515by.A02;
            }
            if (i != 2) {
                C131986Jb c131986Jb = c132176Jv.A0I.A0R;
                if (c131986Jb.A0V && (map3 = heroPlayerSetting.liveLatencySettings) != null) {
                    enumC115515by = EnumC115515by.A05;
                    if (map3.containsKey(enumC115515by) && !heroPlayerSetting.disableUllBasedOnHoldout) {
                        str2 = "ULLClassifier";
                    }
                }
                if (c131986Jb.A0R && (map2 = heroPlayerSetting.liveLatencySettings) != null) {
                    enumC115515by = EnumC115515by.A02;
                    if (map2.containsKey(enumC115515by)) {
                        str2 = "LLClassifier";
                    }
                }
                str = "Classifier";
            }
            c132176Jv.A08 = str2;
            return enumC115515by;
        }
        str = "ToggleNormal";
        c132176Jv.A08 = str;
        return EnumC115515by.A04;
    }

    public static final C115525c0 A01(EnumC115515by enumC115515by, C132176Jv c132176Jv) {
        C115525c0 c115525c0;
        Map map = c132176Jv.A0E.liveLatencySettings;
        return (map == null || (c115525c0 = (C115525c0) map.get(enumC115515by)) == null) ? new C115525c0() : c115525c0;
    }

    public static final void A02(EnumC115515by enumC115515by, EnumC115515by enumC115515by2, C132176Jv c132176Jv, String str) {
        c132176Jv.A0G.ADL(new C132196Jx(enumC115515by, enumC115515by2, c132176Jv.A0I.A0R.A0K, str, A01(enumC115515by2, c132176Jv).desiredBuffer, System.currentTimeMillis()));
        InterfaceC55707Rn8 interfaceC55707Rn8 = c132176Jv.A0H;
        HashMap map = new HashMap();
        map.put("latency_level", enumC115515by2.toString());
        map.put("target_latency_level", enumC115515by.toString());
        map.put("settings", A01(enumC115515by2, c132176Jv).json);
        map.put("reason", c132176Jv.A08);
        interfaceC55707Rn8.BfW("LatencyLevelSelected", "LatencySelector", map);
    }

    public static final void A03(C132176Jv c132176Jv) {
        c132176Jv.A04 = SystemClock.elapsedRealtime();
        c132176Jv.A0A = SystemClock.elapsedRealtime();
        c132176Jv.A03 = 0;
        Handler handler = c132176Jv.A0B;
        Runnable runnable = c132176Jv.A0F;
        handler.removeCallbacks(runnable);
        long j = A01(c132176Jv.A06, c132176Jv).minPlaybackDurationToFallbackMs;
        if (j > 0) {
            handler.postDelayed(runnable, j);
        }
    }

    private final boolean A04(int i, int i2) {
        InterfaceC164157lg bandwidthEstimate;
        InterfaceC56114RwE interfaceC56114RwE = this.A05;
        return ((interfaceC56114RwE == null || (bandwidthEstimate = interfaceC56114RwE.getBandwidthEstimate()) == null) ? 0L : bandwidthEstimate.getEstimatedThroughput(i2, null)) > ((long) i);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A05(C115525c0 c115525c0) {
        InterfaceC56114RwE interfaceC56114RwE;
        String strA0Z;
        InterfaceC164157lg bandwidthEstimate;
        InterfaceC56114RwE interfaceC56114RwE2;
        String str;
        int i;
        if (c115525c0.fallbackOnCell && !this.A0D.A03.A02()) {
            strA0Z = "cell";
        } else if (!this.A09) {
            boolean z = this.A06 == EnumC115515by.A05;
            HeroPlayerSetting heroPlayerSetting = this.A0E;
            if (heroPlayerSetting.respectAbrForUll && z) {
                strA0Z = "abr_tag";
            } else if (!heroPlayerSetting.respectAbrIndexForUll || (i = c115525c0.fallbackFormatIndex) <= 0 || this.A01 <= i) {
                String str2 = c115525c0.allowedDataConnectionQualities;
                C24750yX.A0B(str2);
                if (str2.length() == 0) {
                    int i2 = c115525c0.fallbackBitrateThreshold;
                    if (i2 > 0 && this.A00 <= i2) {
                        strA0Z = "abr_bitrate";
                    } else if (c115525c0.shouldFallbackIfNotQUIC && ((str = this.A07) == null || (!str.equalsIgnoreCase("hq") && !str.equalsIgnoreCase("http/3") && !str.equalsIgnoreCase("http3") && !str.equalsIgnoreCase("h3")))) {
                        strA0Z = AbstractC10760Rg.A0Z("not QUIC: ", str);
                    } else {
                        if (c115525c0.fallbackBandwidthThreshold <= 0 || (interfaceC56114RwE2 = this.A05) == null || interfaceC56114RwE2.getBandwidthEstimate() == null || A04(c115525c0.fallbackBandwidthThreshold, c115525c0.fallbackBandwidthConfidencePercentile)) {
                            if (c115525c0.fallbackTTFBMsThreshold > 0 && (interfaceC56114RwE = this.A05) != null && interfaceC56114RwE.getBandwidthEstimate() != null) {
                                int i3 = c115525c0.fallbackTTFBMsThreshold;
                                int i4 = c115525c0.fallbackTTFBMsConfidencePercentile;
                                InterfaceC56114RwE interfaceC56114RwE3 = this.A05;
                                if (((interfaceC56114RwE3 == null || (bandwidthEstimate = interfaceC56114RwE3.getBandwidthEstimate()) == null) ? Long.MAX_VALUE : bandwidthEstimate.getEstimatedRequestTTFBMs(i4, null)) >= i3) {
                                    strA0Z = "high_ttfb";
                                }
                            }
                            return false;
                        }
                        strA0Z = "low_bandwidth";
                    }
                } else {
                    String str3 = this.A0D.A03.A01;
                    if (str3 == null) {
                        str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    }
                    if (!AbstractC18130li.A0V(str2, str3, true)) {
                        strA0Z = "connection";
                    }
                }
            } else {
                strA0Z = "abr_index";
            }
        }
        this.A08 = strA0Z;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x00b5 A[PHI: r5 r9
      0x00b5: PHI (r5v8 java.lang.String) = (r5v7 java.lang.String), (r5v11 java.lang.String) binds: [B:298:0x00a3, B:304:0x00b0] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r9v8 java.lang.String) = (r9v7 java.lang.String), (r9v13 java.lang.String) binds: [B:298:0x00a3, B:304:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:375:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06() {
        boolean z;
        EnumC115515by enumC115515by;
        InterfaceC56114RwE interfaceC56114RwE;
        String strA0k;
        int i;
        String str;
        String str2;
        int i2;
        InterfaceC56114RwE interfaceC56114RwE2;
        int i3;
        int i4;
        InterfaceC56114RwE interfaceC56114RwE3;
        InterfaceC164157lg bandwidthEstimate;
        InterfaceC56114RwE interfaceC56114RwE4;
        int i5;
        C115525c0 c115525c0A01 = A01(this.A06, this);
        long j = this.A0A;
        if (j > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            long j2 = c115525c0A01.minTimeBetweenLatencyLevelChangeMs;
            if (jElapsedRealtime < j2) {
                long j3 = j2 - jElapsedRealtime;
                if (j3 > 0) {
                    this.A0B.postDelayed(this.A0F, j3);
                    return;
                }
                return;
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.A04;
        int i6 = this.A03;
        if (i6 <= 0 || jElapsedRealtime2 < c115525c0A01.minPlaybackDurationToFallbackMs || jElapsedRealtime2 / i6 >= c115525c0A01.fallbackStallsThresholdMs) {
            z = false;
        } else {
            this.A08 = "stalls";
            z = true;
        }
        boolean zA05 = A05(c115525c0A01);
        EnumC115515by enumC115515by2 = EnumC115515by.A06;
        if (z || zA05) {
            EnumC115515by enumC115515by3 = this.A06;
            enumC115515by = c115525c0A01.fallbackLatencyLevel;
            if (enumC115515by3 == enumC115515by || enumC115515by == enumC115515by2) {
                EnumC115515by enumC115515by4 = this.A06;
                EnumC115515by enumC115515by5 = this.A0C;
                if (enumC115515by4.compareTo(enumC115515by5) <= 0) {
                    return;
                }
                HeroPlayerSetting heroPlayerSetting = this.A0E;
                boolean z2 = heroPlayerSetting.useAllSettingsToSupportLowerLatency;
                boolean z3 = heroPlayerSetting.respectAbrForUll;
                if (z2) {
                    String str3 = ";";
                    strA0k = "";
                    if (z3) {
                        str2 = "abr_tag";
                        if (this.A09) {
                            strA0k = AbstractC10760Rg.A0k("", "", "abr_tag");
                            str = ";";
                        }
                        this.A08 = str2;
                        return;
                    }
                    str = "";
                    if (heroPlayerSetting.respectAbrIndexForUll && (i5 = c115525c0A01.fallupFormatIndex) > 0) {
                        str2 = "abr_index";
                        if (this.A01 <= i5) {
                            strA0k = AbstractC10760Rg.A0k(strA0k, str, "abr_index");
                            str = ";";
                            i2 = c115525c0A01.fallupBitrateThreshold;
                            if (i2 <= 0) {
                            }
                        }
                        this.A08 = str2;
                        return;
                    }
                    i2 = c115525c0A01.fallupBitrateThreshold;
                    if (i2 <= 0) {
                        str2 = "abr_bitrate";
                        if (this.A00 > i2) {
                            strA0k = AbstractC10760Rg.A0k(strA0k, str, "abr_bitrate");
                            str = ";";
                            if (c115525c0A01.fallupBandwidthThreshold > 0 || (interfaceC56114RwE4 = this.A05) == null || interfaceC56114RwE4.getBandwidthEstimate() == null) {
                                str3 = str;
                            } else if (A04(c115525c0A01.fallupBandwidthThreshold, c115525c0A01.fallupBandwidthConfidencePercentile)) {
                                strA0k = AbstractC10760Rg.A0k(strA0k, str, "high_bandwidth");
                            } else {
                                str2 = "low_bandwidth";
                            }
                            if (c115525c0A01.fallupTTFBMsThreshold > 0 && (interfaceC56114RwE2 = this.A05) != null && interfaceC56114RwE2.getBandwidthEstimate() != null) {
                                i3 = c115525c0A01.fallupTTFBMsThreshold;
                                i4 = c115525c0A01.fallupTTFBMsConfidencePercentile;
                                interfaceC56114RwE3 = this.A05;
                                if (((interfaceC56114RwE3 != null || (bandwidthEstimate = interfaceC56114RwE3.getBandwidthEstimate()) == null) ? Long.MAX_VALUE : bandwidthEstimate.getEstimatedRequestTTFBMs(i4, null)) >= i3) {
                                    strA0k = AbstractC10760Rg.A0k(strA0k, str3, "low_ttfb");
                                } else {
                                    str2 = "high_ttfb";
                                }
                            }
                            if (strA0k.length() <= 0) {
                                return;
                            }
                        }
                        this.A08 = str2;
                        return;
                    }
                    if (c115525c0A01.fallupBandwidthThreshold > 0) {
                        str3 = str;
                        if (c115525c0A01.fallupTTFBMsThreshold > 0) {
                            i3 = c115525c0A01.fallupTTFBMsThreshold;
                            i4 = c115525c0A01.fallupTTFBMsConfidencePercentile;
                            interfaceC56114RwE3 = this.A05;
                            if (interfaceC56114RwE3 != null) {
                                if (((interfaceC56114RwE3 != null || (bandwidthEstimate = interfaceC56114RwE3.getBandwidthEstimate()) == null) ? Long.MAX_VALUE : bandwidthEstimate.getEstimatedRequestTTFBMs(i4, null)) >= i3) {
                                }
                            }
                        }
                        if (strA0k.length() <= 0) {
                        }
                    }
                } else if (z3 && this.A09) {
                    strA0k = "abr_tag";
                } else if (!heroPlayerSetting.respectAbrIndexForUll || (i = c115525c0A01.fallupFormatIndex) <= 0 || this.A01 > i) {
                    int i7 = c115525c0A01.fallupBitrateThreshold;
                    if (i7 > 0 && this.A00 > i7) {
                        strA0k = "abr_bitrate";
                    } else if (c115525c0A01.fallupBandwidthThreshold <= 0 || (interfaceC56114RwE = this.A05) == null || interfaceC56114RwE.getBandwidthEstimate() == null || !A04(c115525c0A01.fallupBandwidthThreshold, c115525c0A01.fallupBandwidthConfidencePercentile)) {
                        return;
                    } else {
                        strA0k = "high_bandwidth";
                    }
                } else {
                    strA0k = "abr_index";
                }
                this.A08 = strA0k;
                EnumC115515by enumC115515by6 = this.A06;
                EnumC115515by enumC115515by7 = c115525c0A01.upgradeToLatencyLevel;
                if (enumC115515by6 == enumC115515by7) {
                    return;
                }
                C24750yX.A0B(enumC115515by7);
                if (A05(A01(enumC115515by7, this)) || (enumC115515by = c115525c0A01.upgradeToLatencyLevel) == enumC115515by2) {
                    return;
                } else {
                    A02(enumC115515by5, enumC115515by, this, AbstractC10760Rg.A0Z("Upgrade:", this.A08));
                }
            } else {
                A02(this.A0C, enumC115515by, this, AbstractC10760Rg.A0Z("Fallback:", this.A08));
                if (enumC115515by == enumC115515by2) {
                }
            }
        }
        if (enumC115515by != enumC115515by2) {
            this.A06 = enumC115515by;
            A03(this);
        }
    }
}
