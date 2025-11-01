package p000X;

import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.constants.BweAnnotationRequestType;
import com.facebook.traffic.knob.DebugStrOptions;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import java.text.NumberFormat;
import java.util.HashSet;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.5d8 */
/* loaded from: classes4.dex */
public final class C116105d8 implements InterfaceC164177li {
    public String A00;
    public boolean A01 = false;
    public final InterfaceC56114RwE A02;
    public final InterfaceC56114RwE A03;
    public final AbrContextAwareConfiguration A04;
    public final InterfaceC1518278m A05;

    public C116105d8(InterfaceC56114RwE interfaceC56114RwE, InterfaceC56114RwE interfaceC56114RwE2, AbrContextAwareConfiguration abrContextAwareConfiguration, InterfaceC1518278m interfaceC1518278m, String str) {
        this.A05 = interfaceC1518278m;
        this.A04 = abrContextAwareConfiguration;
        this.A02 = interfaceC56114RwE;
        this.A00 = str;
        this.A03 = interfaceC56114RwE2;
    }

    private double A00(C157217Yx c157217Yx, int i, boolean z) {
        int systemicRiskOtherBitrate;
        AbrContextAwareConfiguration abrContextAwareConfiguration = this.A04;
        double systemicRiskBitrateBoostFactor = abrContextAwareConfiguration.getSystemicRiskBitrateBoostFactor(z);
        if (!abrContextAwareConfiguration.getSystemicRiskEnableDynamicOtherBitrate(z) || (systemicRiskOtherBitrate = c157217Yx.A00) <= 0) {
            systemicRiskOtherBitrate = abrContextAwareConfiguration.getSystemicRiskOtherBitrate(z);
        }
        return (i * systemicRiskBitrateBoostFactor) + systemicRiskOtherBitrate;
    }

    private C7QU A01(C7QU c7qu) {
        AbrContextAwareConfiguration abrContextAwareConfiguration = this.A04;
        boolean z = abrContextAwareConfiguration.abrSetting.honorDefaultBandwidthSR;
        long maxInitialBitrate = abrContextAwareConfiguration.getMaxInitialBitrate();
        if (c7qu.A02 != -1 || !z) {
            return c7qu;
        }
        C7QU c7qu2 = new C7QU();
        c7qu2.A02 = maxInitialBitrate;
        c7qu2.A01 = maxInitialBitrate;
        c7qu2.A00 = -1;
        return c7qu2;
    }

    private void A02(C132756Mc c132756Mc, double d, double d2) {
        if (this.A03 != null) {
            InterfaceC56114RwE interfaceC56114RwE = this.A02;
            AbrContextAwareConfiguration abrContextAwareConfiguration = this.A04;
            C7QU c7quA01 = A01(C6PJ.A01(null, interfaceC56114RwE, abrContextAwareConfiguration, this.A00, abrContextAwareConfiguration.getDefaultBwRiskConfPct(), (long) d));
            this.A05.A5u(C6PB.A00(c132756Mc).A07, c7quA01.A00, c7quA01.A02, c7quA01.A01, (long) d2, c132756Mc.A05);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:372:0x0321, code lost:
    
        if (r0 > r12) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0571, code lost:
    
        if (r57 != false) goto L474;
     */
    /* JADX WARN: Removed duplicated region for block: B:356:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x01bc A[EDGE_INSN: B:502:0x01bc->B:318:0x01bc BREAK  A[LOOP:1: B:295:0x0111->B:303:0x0178], SYNTHETIC] */
    @Override // p000X.InterfaceC164177li
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7Pm ASE(C132756Mc c132756Mc, C157217Yx c157217Yx, C57219Sj4 c57219Sj4, C132756Mc[] c132756McArr, int i, int i2) {
        double dMax;
        double dMax2;
        double systemicRiskFactor;
        boolean z;
        int systemicRiskOtherBitrate;
        boolean z2;
        int i3;
        boolean z3;
        double riskAdjFactor;
        double personalizedRiskMultiplierVeryConservative;
        int i4;
        double dA00;
        InterfaceC56114RwE interfaceC56114RwE;
        C116045d2 c116045d2;
        int i5;
        int i6;
        int i7;
        Integer num;
        boolean zA02 = C6PJ.A02(c132756McArr[0]);
        AbrContextAwareConfiguration abrContextAwareConfiguration = this.A04;
        boolean zIsSystemicRiskIBR = abrContextAwareConfiguration.isSystemicRiskIBR(zA02, c57219Sj4);
        this.A01 = zIsSystemicRiskIBR;
        if (c132756Mc != null && zIsSystemicRiskIBR) {
            for (C132756Mc c132756Mc2 : c132756McArr) {
                String str = c132756Mc.A0Y;
                if (str != null && str.equals(c132756Mc2.A0Y)) {
                    this.A05.A5E(EnumC52239Phj.A09);
                    C7Pm c7Pm = new C7Pm();
                    c7Pm.A01 = c132756Mc2;
                    return c7Pm;
                }
            }
        }
        InterfaceC1518278m interfaceC1518278m = this.A05;
        interfaceC1518278m.A5E(EnumC52239Phj.A0c);
        double systemicRiskLowMosFactor = abrContextAwareConfiguration.getSystemicRiskLowMosFactor(zA02);
        double d = abrContextAwareConfiguration.abrSetting.systemicRiskModMosFactor;
        int systemicRiskAvgSegmentDurationMs = abrContextAwareConfiguration.getSystemicRiskAvgSegmentDurationMs();
        int systemicRiskMaxLookaheadDurationMs = abrContextAwareConfiguration.getSystemicRiskMaxLookaheadDurationMs();
        long jMax = Math.max(c157217Yx.A01 / 1000, 0L);
        long j = c157217Yx.A03 - (c157217Yx.A02 / 1000);
        if (systemicRiskMaxLookaheadDurationMs > 0 && (j <= 0 || j > systemicRiskMaxLookaheadDurationMs)) {
            j = systemicRiskMaxLookaheadDurationMs;
        } else if (j <= 0 || j >= 4611686018427387903L) {
            j = 60000 + jMax;
        }
        Integer numA00 = C0RG.A0C;
        if (abrContextAwareConfiguration.usePersonalizedVirtualBuffer() || abrContextAwareConfiguration.usePersonalizedRiskMultipliers() || abrContextAwareConfiguration.usePersonalizedBWRiskConfPcts()) {
            numA00 = C7Zi.A00(abrContextAwareConfiguration);
        }
        boolean zUsePersonalizedVirtualBuffer = abrContextAwareConfiguration.usePersonalizedVirtualBuffer();
        double personalizedVirtualBufferPercent = zUsePersonalizedVirtualBuffer ? abrContextAwareConfiguration.getPersonalizedVirtualBufferPercent() : abrContextAwareConfiguration.getVirtualBufferPercent(c157217Yx.A04);
        double dMin = jMax;
        if (personalizedVirtualBufferPercent > 0.0d && jMax > 1000 && (!zUsePersonalizedVirtualBuffer || (num = numA00) == C0RG.A0N || num == C0RG.A0Y)) {
            double d2 = dMin / 1000.0d;
            dMin = Math.min((d2 + (((personalizedVirtualBufferPercent * (d2 - 1.0d)) * d2) / 2.0d)) * 1000.0d, j - 2000);
        }
        long j2 = (long) dMin;
        int i8 = abrContextAwareConfiguration.abrSetting.minWatchableMos;
        int modWatchableMos = abrContextAwareConfiguration.getModWatchableMos();
        int i9 = -1;
        long j3 = -1;
        double d3 = -1.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        double d6 = 0.0d;
        double d7 = 0.0d;
        int i10 = -1;
        C132756Mc c132756Mc3 = null;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i11 = 0;
        for (int latencyAdjustedLowestQualityIndex = abrContextAwareConfiguration.getLatencyAdjustedLowestQualityIndex(c132756McArr.length, c157217Yx.A04); latencyAdjustedLowestQualityIndex >= 0; latencyAdjustedLowestQualityIndex--) {
            C132756Mc c132756Mc4 = c132756McArr[latencyAdjustedLowestQualityIndex];
            if (c132756Mc3 == null) {
                int i12 = c132756Mc4.A05;
                double dA002 = (A00(c157217Yx, i12, zA02) * systemicRiskAvgSegmentDurationMs) / 8000.0d;
                InterfaceC56114RwE interfaceC56114RwE2 = this.A03;
                if (interfaceC56114RwE2 == null) {
                    interfaceC56114RwE2 = this.A02;
                }
                C7QU c7quA01 = A01(C6PJ.A01(null, interfaceC56114RwE2, abrContextAwareConfiguration, this.A00, abrContextAwareConfiguration.getDefaultBwRiskConfPct(), (long) dA002));
                long j4 = c7quA01.A02;
                long j5 = c7quA01.A01;
                int i13 = c7quA01.A00;
                long j6 = i12;
                interfaceC1518278m.A5x(C6PB.A00(c132756Mc4).A07, i13, j4, j5, j6, j6);
                A02(c132756Mc4, dA002, j6);
            } else {
                float fA00 = MosScoreCalculation.A00(c132756Mc3, i2, abrContextAwareConfiguration.abrSetting.usePlaybackCsvqm);
                float fA002 = MosScoreCalculation.A00(c132756Mc4, i2, abrContextAwareConfiguration.abrSetting.usePlaybackCsvqm);
                if (abrContextAwareConfiguration.enableMosOverride() && fA00 > 0.0f && fA002 > 0.0f && fA002 <= fA00) {
                    i11++;
                } else {
                    if (i > 0 && c132756Mc4.A05 > i) {
                        break;
                    }
                    String str2 = c57219Sj4 == null ? null : c57219Sj4.A0B;
                    if (fA00 > 0.0f) {
                        z2 = true;
                        if (fA00 > i8) {
                        }
                        if (abrContextAwareConfiguration.useOverallMosForABR()) {
                            if (!z2 && fA00 > 0.0f) {
                                i3 = (fA00 > modWatchableMos ? 1 : (fA00 == modWatchableMos ? 0 : -1));
                                z3 = true;
                                if (i3 > 0) {
                                }
                                if (!z3) {
                                }
                                if (abrContextAwareConfiguration.usePersonalizedBWRiskConfPcts()) {
                                }
                                if (z2) {
                                }
                                systemicRiskFactor = abrContextAwareConfiguration.getSystemicRiskFactor(zA02, c157217Yx.A04);
                                if (!z2) {
                                }
                                riskAdjFactor = 1.0d;
                            }
                            z3 = false;
                            if (!z3) {
                            }
                            if (abrContextAwareConfiguration.usePersonalizedBWRiskConfPcts()) {
                            }
                            if (z2) {
                            }
                            systemicRiskFactor = abrContextAwareConfiguration.getSystemicRiskFactor(zA02, c157217Yx.A04);
                            if (!z2) {
                            }
                            riskAdjFactor = 1.0d;
                        } else {
                            C115315be c115315be = abrContextAwareConfiguration.abrSetting;
                            double d8 = c115315be.minOverallMosForABR;
                            double d9 = c115315be.modOverallMosForABR;
                            if (str2 != null) {
                                float fA02 = MosScoreCalculation.A02(MosScoreCalculation.A03(str2), i2);
                                if (Float.valueOf(fA02) != null && fA02 > 0.0f) {
                                    double d10 = fA02;
                                    double d11 = fA00;
                                    d7 = 0.0d;
                                    if (d10 > 0.0d && d11 > 0.0d) {
                                        d7 = ((1.4148d * d10) - 70.65999d) + (d10 * 0.005351d * d11);
                                    }
                                    if (!abrContextAwareConfiguration.abrSetting.usePlaybackMosForLowMosABR) {
                                        if (d7 > 0.0d) {
                                            z2 = true;
                                        }
                                        z2 = false;
                                        if (d7 > 0.0d) {
                                            i3 = (d7 > d9 ? 1 : (d7 == d9 ? 0 : -1));
                                            z3 = true;
                                            if (i3 > 0) {
                                            }
                                            int highBwRiskConfPct = !z3 ? abrContextAwareConfiguration.abrSetting.modBwRiskConfPct : abrContextAwareConfiguration.getHighBwRiskConfPct(c157217Yx.A04);
                                            if (abrContextAwareConfiguration.usePersonalizedBWRiskConfPcts()) {
                                                EnumC115515by enumC115515by = c157217Yx.A04;
                                                int iIntValue = numA00.intValue();
                                                highBwRiskConfPct = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 2 ? abrContextAwareConfiguration.getHighBwRiskConfPct(enumC115515by) : abrContextAwareConfiguration.getPersonalizedBWRiskConfPctNormal() : abrContextAwareConfiguration.getPersonalizedBWRiskConfPctVeryAggressive() : abrContextAwareConfiguration.getPersonalizedBWRiskConfPctAggressive() : abrContextAwareConfiguration.getPersonalizedBWRiskConfPctConservative() : abrContextAwareConfiguration.getPersonalizedBWRiskConfPctVeryConservative();
                                            }
                                            if (z2) {
                                                double dA003 = (A00(c157217Yx, c132756Mc4.A05, zA02) * systemicRiskAvgSegmentDurationMs) / 8000.0d;
                                                InterfaceC56114RwE interfaceC56114RwE3 = this.A03;
                                                if (interfaceC56114RwE3 == null) {
                                                    interfaceC56114RwE3 = this.A02;
                                                }
                                                long j7 = (long) dA003;
                                                String str3 = this.A00;
                                                InterfaceC56114RwE interfaceC56114RwE4 = interfaceC56114RwE3;
                                                dMax2 = Math.max(C6PJ.A01(null, interfaceC56114RwE4, abrContextAwareConfiguration, str3, 50, j7).A01 / C6PJ.A01(null, interfaceC56114RwE4, abrContextAwareConfiguration, str3, highBwRiskConfPct, j7).A01, 1.0d);
                                            } else {
                                                dMax2 = 1.0d;
                                            }
                                            systemicRiskFactor = abrContextAwareConfiguration.getSystemicRiskFactor(zA02, c157217Yx.A04);
                                            if (!z2) {
                                                systemicRiskFactor = systemicRiskLowMosFactor;
                                            } else if (abrContextAwareConfiguration.getRiskAdjFactor(zA02, c157217Yx.A04) > 0.0d && (i6 = C6PB.A00(c132756Mc4).A01) > (i7 = c132756Mc4.A05)) {
                                                riskAdjFactor = abrContextAwareConfiguration.getRiskAdjFactor(zA02, c157217Yx.A04);
                                                systemicRiskFactor = (i6 * 1.0d) / i7;
                                                if (abrContextAwareConfiguration.usePersonalizedRiskMultipliers()) {
                                                    int iIntValue2 = numA00.intValue();
                                                    if (iIntValue2 == 0) {
                                                        personalizedRiskMultiplierVeryConservative = abrContextAwareConfiguration.getPersonalizedRiskMultiplierVeryConservative();
                                                    } else if (iIntValue2 == 1) {
                                                        personalizedRiskMultiplierVeryConservative = abrContextAwareConfiguration.getPersonalizedRiskMultiplierConservative();
                                                    } else if (iIntValue2 == 3) {
                                                        personalizedRiskMultiplierVeryConservative = abrContextAwareConfiguration.getPersonalizedRiskMultiplierAggressive();
                                                    } else if (iIntValue2 == 4) {
                                                        personalizedRiskMultiplierVeryConservative = abrContextAwareConfiguration.getPersonalizedRiskMultiplierVeryAggressive();
                                                    }
                                                    double d12 = j;
                                                    dMax = Math.max(((d12 - (!z2 ? dMin : j2)) * (((systemicRiskFactor * dMax2) * riskAdjFactor) * personalizedRiskMultiplierVeryConservative)) / d12, 1.0d);
                                                    i4 = c132756Mc4.A05;
                                                    if (abrContextAwareConfiguration.useMaxBitrateForABRIfLower() && (i5 = C6PB.A00(c132756Mc4).A01) > 0 && i4 > i5) {
                                                        i4 = i5;
                                                        z4 = true;
                                                    }
                                                    dA00 = A00(c157217Yx, i4, zA02) * dMax;
                                                    double d13 = (systemicRiskAvgSegmentDurationMs * dA00) / 8000.0d;
                                                    interfaceC56114RwE = this.A03;
                                                    if (interfaceC56114RwE == null) {
                                                        interfaceC56114RwE = this.A02;
                                                    }
                                                    int defaultBwRiskConfPct = abrContextAwareConfiguration.getDefaultBwRiskConfPct();
                                                    String str4 = this.A00;
                                                    C7QU c7quA012 = A01(C6PJ.A01(null, interfaceC56114RwE, abrContextAwareConfiguration, str4, defaultBwRiskConfPct, (long) d13));
                                                    long j8 = c7quA012.A02;
                                                    j3 = c7quA012.A01;
                                                    interfaceC1518278m.A5x(C6PB.A00(c132756Mc4).A07, c7quA012.A00, j8, j3, (long) dA00, i4);
                                                    A02(c132756Mc4, d13, dA00);
                                                    if (abrContextAwareConfiguration.abrSetting.shouldLogInbandTelemetryBweDebugString) {
                                                        BweAnnotationRequestType bweAnnotationRequestType = abrContextAwareConfiguration.playbackPreferences.A00;
                                                        InterfaceC56114RwE interfaceC56114RwE5 = this.A02;
                                                        InterfaceC164157lg bandwidthEstimate = interfaceC56114RwE5.getBandwidthEstimate();
                                                        AnonymousClass066.A00(bandwidthEstimate);
                                                        StringBuilder sbA0o = AnonymousClass001.A0o(bandwidthEstimate.toString());
                                                        sbA0o.append(", itbe=");
                                                        if (str4 != null) {
                                                            InterfaceC164157lg inbandBandwidthEstimate = interfaceC56114RwE5.getInbandBandwidthEstimate(str4, bweAnnotationRequestType.getValue());
                                                            AnonymousClass066.A00(inbandBandwidthEstimate);
                                                            c116045d2 = (C116045d2) inbandBandwidthEstimate;
                                                        } else {
                                                            c116045d2 = null;
                                                        }
                                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                                        DebugStrOptions debugStrOptions = new DebugStrOptions();
                                                        debugStrOptions.allowListByFieldId = hashSetA0x;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        if (c116045d2 != null) {
                                                            String debugStr = c116045d2.A00.getDebugStr(debugStrOptions);
                                                            C24750yX.A0C(debugStr);
                                                            sbA0o.append(debugStr);
                                                        }
                                                        interfaceC1518278m.A5P(sbA0o.toString());
                                                        interfaceC1518278m.Czy(((C116045d2) interfaceC56114RwE5.getInbandBandwidthEstimate(str4, bweAnnotationRequestType.getValue())).A00);
                                                    }
                                                    if (dA00 <= j3) {
                                                        break;
                                                    }
                                                    if (abrContextAwareConfiguration.shouldUseRiskRewardRatio(zA02)) {
                                                        long j9 = i9;
                                                        long j10 = (int) dA00;
                                                        long j11 = i10;
                                                        long j12 = (int) j3;
                                                        C115315be c115315be2 = abrContextAwareConfiguration.abrSetting;
                                                        boolean z7 = c115315be2.useLogarithmicRisk;
                                                        boolean z8 = c115315be2.usePlaybackCsvqm;
                                                        float fA003 = MosScoreCalculation.A00(c132756Mc3, i2, z8);
                                                        float fA004 = MosScoreCalculation.A00(c132756Mc4, i2, z8);
                                                        if (fA003 <= 0.0f || fA004 <= 0.0f || j9 > j10 || fA003 > fA004 || j11 <= j9 || j12 <= j10) {
                                                            d3 = -1.0d;
                                                        } else {
                                                            double dLog = (j11 - j9) / (j12 - j10);
                                                            if (z7) {
                                                                dLog = Math.log(dLog);
                                                            }
                                                            d3 = dLog / ((fA004 - fA003) / fA003);
                                                        }
                                                        if (d3 > abrContextAwareConfiguration.getRiskRewardRatioUpperBound()) {
                                                            z = true;
                                                            break;
                                                        }
                                                    }
                                                    i9 = (int) dA00;
                                                    i10 = (int) j3;
                                                    z6 = z3;
                                                    z5 = z2;
                                                    d4 = dMax2;
                                                    d6 = dMax;
                                                    d5 = systemicRiskFactor;
                                                }
                                                personalizedRiskMultiplierVeryConservative = 1.0d;
                                                double d122 = j;
                                                dMax = Math.max(((d122 - (!z2 ? dMin : j2)) * (((systemicRiskFactor * dMax2) * riskAdjFactor) * personalizedRiskMultiplierVeryConservative)) / d122, 1.0d);
                                                i4 = c132756Mc4.A05;
                                                if (abrContextAwareConfiguration.useMaxBitrateForABRIfLower()) {
                                                    i4 = i5;
                                                    z4 = true;
                                                }
                                                dA00 = A00(c157217Yx, i4, zA02) * dMax;
                                                double d132 = (systemicRiskAvgSegmentDurationMs * dA00) / 8000.0d;
                                                interfaceC56114RwE = this.A03;
                                                if (interfaceC56114RwE == null) {
                                                }
                                                int defaultBwRiskConfPct2 = abrContextAwareConfiguration.getDefaultBwRiskConfPct();
                                                String str42 = this.A00;
                                                C7QU c7quA0122 = A01(C6PJ.A01(null, interfaceC56114RwE, abrContextAwareConfiguration, str42, defaultBwRiskConfPct2, (long) d132));
                                                long j82 = c7quA0122.A02;
                                                j3 = c7quA0122.A01;
                                                interfaceC1518278m.A5x(C6PB.A00(c132756Mc4).A07, c7quA0122.A00, j82, j3, (long) dA00, i4);
                                                A02(c132756Mc4, d132, dA00);
                                                if (abrContextAwareConfiguration.abrSetting.shouldLogInbandTelemetryBweDebugString) {
                                                }
                                                if (dA00 <= j3) {
                                                }
                                            } else if (z3) {
                                                systemicRiskFactor = d;
                                            }
                                            riskAdjFactor = 1.0d;
                                        }
                                    } else if (!z2) {
                                        if (d7 > 0.0d) {
                                        }
                                    }
                                }
                            }
                            z3 = false;
                            if (!z3) {
                            }
                            if (abrContextAwareConfiguration.usePersonalizedBWRiskConfPcts()) {
                            }
                            if (z2) {
                            }
                            systemicRiskFactor = abrContextAwareConfiguration.getSystemicRiskFactor(zA02, c157217Yx.A04);
                            if (!z2) {
                            }
                            riskAdjFactor = 1.0d;
                        }
                    }
                    z2 = false;
                    if (abrContextAwareConfiguration.useOverallMosForABR()) {
                    }
                }
            }
            c132756Mc3 = c132756Mc4;
        }
        dMax2 = d4;
        systemicRiskFactor = d5;
        dMax = d6;
        z = false;
        AbstractC116205dI.A01(c132756Mc3);
        if (z5) {
            interfaceC1518278m.A5E(EnumC52239Phj.A0Q);
        }
        if (z6) {
            interfaceC1518278m.A5E(EnumC52239Phj.A0R);
        }
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.ENGLISH);
        numberFormat.setMaximumFractionDigits(1);
        InterfaceC1518278m.A00(Pfs.A04, interfaceC1518278m, numberFormat, d5);
        InterfaceC1518278m.A00(Pfs.A02, interfaceC1518278m, numberFormat, d4);
        InterfaceC1518278m.A00(Pfs.A06, interfaceC1518278m, numberFormat, d6);
        InterfaceC1518278m.A00(Pfs.A0B, interfaceC1518278m, numberFormat, d7);
        InterfaceC1518278m.A00(Pfs.A08, interfaceC1518278m, numberFormat, systemicRiskFactor);
        InterfaceC1518278m.A00(Pfs.A07, interfaceC1518278m, numberFormat, dMax2);
        InterfaceC1518278m.A00(Pfs.A09, interfaceC1518278m, numberFormat, dMax);
        interfaceC1518278m.A5F(Pfs.A0K, numberFormat.format(j2 / 1000));
        Pfs pfs = Pfs.A0A;
        if (!abrContextAwareConfiguration.getSystemicRiskEnableDynamicOtherBitrate(zA02) || (systemicRiskOtherBitrate = c157217Yx.A00) <= 0) {
            systemicRiskOtherBitrate = abrContextAwareConfiguration.getSystemicRiskOtherBitrate(zA02);
        }
        interfaceC1518278m.A5F(pfs, numberFormat.format(systemicRiskOtherBitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        InterfaceC1518278m.A00(Pfs.A03, interfaceC1518278m, numberFormat, abrContextAwareConfiguration.getSystemicRiskBitrateBoostFactor(zA02));
        InterfaceC56114RwE interfaceC56114RwE6 = this.A03;
        if (interfaceC56114RwE6 != null) {
            InterfaceC164157lg bandwidthEstimate2 = interfaceC56114RwE6.getBandwidthEstimate();
            interfaceC1518278m.A7Z(bandwidthEstimate2.getEstimatedBitrate(0L, 75, null), bandwidthEstimate2.getEstimatedBitrate(0L, 50, null), bandwidthEstimate2.getEstimatedBitrate(0L, 30, null));
        }
        if (z) {
            interfaceC1518278m.A5E(EnumC52239Phj.A0J);
            InterfaceC1518278m.A00(Pfs.A0G, interfaceC1518278m, numberFormat, d3);
        }
        if (z4) {
            interfaceC1518278m.A5E(EnumC52239Phj.A0L);
        }
        if (abrContextAwareConfiguration.usePersonalizedVirtualBuffer() || abrContextAwareConfiguration.usePersonalizedRiskMultipliers() || abrContextAwareConfiguration.usePersonalizedBWRiskConfPcts()) {
            interfaceC1518278m.A5F(Pfs.A0C, AbstractC156007Tm.A00(numA00));
        }
        if (i11 > 0) {
            interfaceC1518278m.A5F(Pfs.A05, AbstractC10760Rg.A0V("", i11));
        }
        C7Pm c7Pm2 = new C7Pm();
        c7Pm2.A01 = c132756Mc3;
        c7Pm2.A00 = j3;
        return c7Pm2;
    }

    @Override // p000X.InterfaceC164177li
    public boolean BYB() {
        return this.A01;
    }

    @Override // p000X.InterfaceC164177li
    public boolean D8r() {
        return false;
    }
}
