package p000X;

import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.5dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116135dB implements InterfaceC164177li {
    public final InterfaceC56114RwE A00;
    public final C116185dG A01;
    public final AbrContextAwareConfiguration A02;
    public final C116155dD A03;
    public final C116155dD A04;
    public final C116155dD A05;
    public final C116155dD A06;
    public final C116155dD A07;
    public final C116155dD A08;
    public final C116155dD A09;
    public final InterfaceC1518278m A0A;
    public final C116145dC A0B;

    public C116135dB(InterfaceC56114RwE interfaceC56114RwE, AbrContextAwareConfiguration abrContextAwareConfiguration, InterfaceC1518278m interfaceC1518278m) {
        C116175dF c116175dF;
        this.A0A = interfaceC1518278m;
        this.A02 = abrContextAwareConfiguration;
        this.A00 = interfaceC56114RwE;
        C116145dC rationalGamblerConfig = abrContextAwareConfiguration.getRationalGamblerConfig();
        rationalGamblerConfig = rationalGamblerConfig == null ? new C116145dC() : rationalGamblerConfig;
        this.A0B = rationalGamblerConfig;
        this.A08 = C116155dD.A00(rationalGamblerConfig.A0N);
        this.A04 = C116155dD.A00(this.A0B.A0J);
        this.A05 = C116155dD.A00(this.A0B.A0K);
        this.A06 = C116155dD.A00(this.A0B.A0L);
        this.A03 = C116155dD.A00(this.A0B.A0I);
        this.A07 = C116155dD.A00(this.A0B.A0M);
        this.A09 = C116155dD.A00(this.A0B.A0O);
        if (abrContextAwareConfiguration.abrSetting.enableDeviceHealthPenalty) {
            c116175dF = abrContextAwareConfiguration.getSidneeDeviceAwareAbrManagerConfig();
        } else {
            c116175dF = new C116175dF();
            c116175dF.A02 = 0;
            c116175dF.A04 = 0;
            c116175dF.A00 = 0;
            c116175dF.A03 = 0;
            c116175dF.A01 = 0;
            c116175dF.A07 = false;
            c116175dF.A05 = false;
            c116175dF.A06 = false;
        }
        this.A01 = new C116185dG(c116175dF);
    }

    public static double A00(long j, double d) {
        return (Math.round(d * r4) * 1.0d) / ((int) Math.pow(10.0d, j));
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0273  */
    @Override // p000X.InterfaceC164177li
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7Pm ASE(C132756Mc c132756Mc, C157217Yx c157217Yx, C57219Sj4 c57219Sj4, C132756Mc[] c132756McArr, int i, int i2) throws NumberFormatException {
        double dMax;
        double d;
        long j;
        int i3;
        double d2;
        double dA02;
        double dA00;
        double dA022;
        C7T7 c7t7;
        String str;
        int systemicRiskOtherBitrate;
        C116145dC c116145dC = this.A0B;
        InterfaceC1518278m interfaceC1518278m = this.A0A;
        interfaceC1518278m.A5E(EnumC52239Phj.A0W);
        long jMin = c157217Yx.A03 - (c157217Yx.A02 / 1000);
        if (jMin <= 0) {
            jMin = c116145dC.A08;
        }
        long j2 = c157217Yx.A01 / 1000;
        if (j2 < 0) {
            j2 = 0;
        } else if (j2 > jMin) {
            j2 = jMin;
        }
        long j3 = c116145dC.A0A;
        if (j3 >= 0) {
            jMin = Math.min(jMin, j3 + j2);
        }
        long jMax = Math.max(jMin - j2, 0L);
        double dA002 = A00(3L, jMin / 1000.0d);
        double dA003 = A00(3L, jMax / 1000.0d);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC164157lg bandwidthEstimate = c116145dC.A0P ? this.A00.getBandwidthEstimate() : null;
        PriorityQueue priorityQueue = new PriorityQueue(c132756McArr.length, C160027en.A00);
        for (C132756Mc c132756Mc2 : c132756McArr) {
            if (c132756Mc2.A05 <= i || i <= 0) {
                boolean zA02 = C6PJ.A02(c132756Mc2);
                AbrContextAwareConfiguration abrContextAwareConfiguration = this.A02;
                double abrStallRiskFactor = abrContextAwareConfiguration.getAbrStallRiskFactor(zA02, c57219Sj4, c157217Yx.A04);
                int i4 = c132756Mc2.A05;
                double d3 = i4;
                double d4 = d3 * abrStallRiskFactor;
                if (zA02) {
                    dMax = abrContextAwareConfiguration.getSystemicRiskBitrateBoostFactor(true);
                    if (!abrContextAwareConfiguration.getSystemicRiskEnableDynamicOtherBitrate(true) || (systemicRiskOtherBitrate = c157217Yx.A00) <= 0) {
                        systemicRiskOtherBitrate = abrContextAwareConfiguration.getSystemicRiskOtherBitrate(true);
                    }
                    d = systemicRiskOtherBitrate;
                } else {
                    dMax = Math.max(dA002 > 0.0d ? Math.min(dA002, dA003 + (c116145dC.A07 / 1000.0d)) / dA002 : 1.0d, c116145dC.A04);
                    d = 0.0d;
                }
                double dRound = Math.round((d4 * dMax) + d);
                C7T0 c7t0 = new C7T0();
                c7t0.A03 = d3;
                c7t0.A00 = dRound;
                c7t0.A01 = abrStallRiskFactor;
                c7t0.A02 = d3 > 0.0d ? dRound / d3 : -1.0d;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                long jRound = Math.round(dRound * c116145dC.A05);
                if (dRound <= 0.0d) {
                    dA00 = this.A08.A01();
                    j = -1;
                    i3 = -1;
                } else {
                    C7QU c7qu = null;
                    InterfaceC164157lg bandwidthEstimate2 = bandwidthEstimate != null ? bandwidthEstimate : c116145dC.A0Q ? this.A00.getBandwidthEstimate() : null;
                    long j4 = c116145dC.A0B;
                    while (true) {
                        if (j4 >= c116145dC.A0C) {
                            c7qu = C6PJ.A01(bandwidthEstimate2, this.A00, abrContextAwareConfiguration, abrContextAwareConfiguration.playbackPreferences.A04, (int) j4, jRound);
                            long j5 = c7qu.A01;
                            if (j5 > 0 && j5 >= dRound) {
                                break;
                            }
                            j4--;
                        } else if (c7qu == null) {
                            c7qu = new C7QU();
                            c7qu.A02 = -1L;
                            c7qu.A01 = -1L;
                            c7qu.A00 = -1;
                        }
                    }
                    C115315be c115315be = abrContextAwareConfiguration.abrSetting;
                    if (c115315be.honorDefaultBandwidthWhenNoEstimate && c7qu.A02 == -1) {
                        long j6 = c115315be.defaultInitialBitrateWhenNoEstimate;
                        c7qu = new C7QU();
                        c7qu.A02 = j6;
                        c7qu.A01 = j6;
                        c7qu.A00 = 80;
                    }
                    long j7 = c7qu.A02;
                    j = c7qu.A01;
                    i3 = c7qu.A00;
                    interfaceC1518278m.A5x(C6PB.A00(c132756Mc2).A07 == null ? "" : C6PB.A00(c132756Mc2).A07, i3, j7, j, (long) dRound, i4);
                    if (j < 0) {
                        dA02 = this.A08.A01();
                    } else {
                        double d5 = j;
                        if (d5 < dRound) {
                            d2 = -(dRound - d5);
                        } else {
                            d2 = (i3 - r4) * 1.0d;
                            dRound = c116145dC.A0B - c116145dC.A0C;
                        }
                        dA02 = this.A08.A02(d2 / dRound);
                    }
                    dA00 = A00(c116145dC.A0H, dA02);
                }
                C7T1 c7t1 = new C7T1();
                c7t1.A02 = j;
                c7t1.A01 = i3;
                c7t1.A00 = dA00;
                c7t1.A03 = c7t0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                boolean zA022 = C6PJ.A02(c132756Mc2);
                if (zA022) {
                    C6PB c6pb = (C6PB) c132756Mc2.A0V;
                    double d6 = 0.0d;
                    if (c6pb != null && (str = c6pb.A03) != null) {
                        try {
                            d6 = Double.parseDouble(str);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    double dA004 = A00(c116145dC.A0D, this.A03.A02(d6));
                    c7t7 = new C7T7();
                    c7t7.A02 = dA004;
                    c7t7.A01 = -1.0d;
                    c7t7.A00 = d6;
                    c7t7.A03 = -1.0d;
                    c7t7.A04 = "";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    double dA005 = MosScoreCalculation.A00(c132756Mc2, i2, abrContextAwareConfiguration.abrSetting.usePlaybackCsvqm);
                    String str2 = C6PB.A00(c132756Mc2).A08;
                    if (str2 != null) {
                        float fA02 = MosScoreCalculation.A02(MosScoreCalculation.A03(str2), i2);
                        if (Float.valueOf(fA02) == null) {
                            fA02 = -1.0f;
                        }
                        double d7 = fA02;
                        if (d7 <= 0.0d || dA005 <= 0.0d || !abrContextAwareConfiguration.abrSetting.enableOverallMOSBasedRewardSidnee) {
                            String str3 = (d7 > ((double) c116145dC.A06) || d7 <= 0.0d) ? (abrContextAwareConfiguration.enableWifiBasedRewardSidnee() || d7 <= ((double) c116145dC.A09)) ? "good" : "great" : "bad";
                            String strTryToGetRewardCurveFromManifest = abrContextAwareConfiguration.tryToGetRewardCurveFromManifest(c57219Sj4);
                            C116155dD c116155dDA00 = strTryToGetRewardCurveFromManifest != null ? C116155dD.A00(strTryToGetRewardCurveFromManifest) : (d7 > ((double) c116145dC.A06) || d7 <= 0.0d) ? abrContextAwareConfiguration.enableWifiBasedRewardSidnee() ? this.A09 : d7 <= ((double) c116145dC.A09) ? this.A05 : this.A06 : this.A04;
                            if (abrContextAwareConfiguration.abrSetting.enableDeviceHealthPenalty) {
                                C116175dF c116175dF = this.A01.A00;
                                int i5 = 0;
                                if (c116175dF.A07 && AbstractC116675e3.A0I.get() >= 3) {
                                    i5 = c116175dF.A04;
                                }
                                int i6 = 0;
                                if (c116175dF.A05) {
                                    int iA01 = AnonymousClass001.A01(AbstractC116675e3.A0E.invoke());
                                    boolean zA1U = AnonymousClass001.A1U(AbstractC116675e3.A0G.invoke());
                                    if (iA01 > 0 && iA01 < c116175dF.A01 && !zA1U) {
                                        i6 = c116175dF.A00;
                                    }
                                }
                                int i7 = i5 + i6;
                                int i8 = 0;
                                if (c116175dF.A06) {
                                    Object obj = AbstractC116675e3.A0M.get();
                                    Object obj2 = AbstractC116675e3.A0L.get();
                                    EnumC116685e4 enumC116685e4 = EnumC116685e4.RED;
                                    if (obj == enumC116685e4 || obj2 == enumC116685e4) {
                                        i8 = c116175dF.A03;
                                    }
                                }
                                double dMin = (Math.min(i7 + i8, c116175dF.A02) + 100.0d) / 100.0d;
                                List list = c116155dDA00.A00;
                                int iA1C = AbstractC16250gj.A1C(list, new S1O(Double.valueOf(dA005), 4), list.size());
                                if (iA1C >= 0 || (-iA1C) - 1 == 0) {
                                    dA022 = ((C116165dE) list.get(iA1C)).A02;
                                } else if (iA1C == list.size()) {
                                    iA1C = AnonymousClass001.A05(list);
                                    dA022 = ((C116165dE) list.get(iA1C)).A02;
                                } else {
                                    C116165dE c116165dE = (C116165dE) list.get(iA1C - 1);
                                    C116165dE c116165dE2 = (C116165dE) list.get(iA1C);
                                    double d8 = c116165dE.A01;
                                    double d9 = (dA005 - d8) / (c116165dE2.A01 - d8);
                                    if (c116165dE.A03) {
                                        double d10 = c116165dE.A02;
                                        dA022 = d10 + ((c116165dE2.A02 - d10) * StrictMath.pow(d9, c116165dE.A00 * dMin));
                                    } else {
                                        double d11 = c116165dE2.A02;
                                        dA022 = d11 - ((d11 - c116165dE.A02) * StrictMath.pow(1.0d - d9, c116165dE.A00 * dMin));
                                    }
                                }
                            } else {
                                dA022 = c116155dDA00.A02(dA005);
                            }
                            double dA006 = A00(c116145dC.A0D, dA022);
                            c7t7 = new C7T7();
                            c7t7.A02 = dA006;
                            c7t7.A01 = dA005;
                            c7t7.A00 = -1.0d;
                            c7t7.A03 = d7;
                            c7t7.A04 = str3;
                        } else {
                            double dA007 = A00(c116145dC.A0D, this.A07.A02((0.54d * d7) + (0.0046d * d7 * dA005)));
                            String str4 = d7 <= ((double) c116145dC.A06) ? "bad" : "good";
                            c7t7 = new C7T7();
                            c7t7.A02 = dA007;
                            c7t7.A01 = dA005;
                            c7t7.A00 = -1.0d;
                            c7t7.A03 = d7;
                            c7t7.A04 = str4;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                Long riskRewardRatioPrecisionDigits = abrContextAwareConfiguration.getRiskRewardRatioPrecisionDigits(zA022, c57219Sj4);
                long jLongValue = riskRewardRatioPrecisionDigits == null ? c116145dC.A0F : riskRewardRatioPrecisionDigits.longValue();
                double d12 = c7t1.A00;
                double dA008 = A00(jLongValue, d12 / c7t7.A02);
                Integer numA00 = C7Zi.A00(abrContextAwareConfiguration);
                double d13 = (numA00 == C0RG.A01 || numA00 == C0RG.A00) ? c116145dC.A01 : numA00 == C0RG.A0C ? c116145dC.A02 : numA00 == C0RG.A0N ? c116145dC.A00 : c116145dC.A03;
                boolean zA1T = C18O.A1T((d12 > d13 ? 1 : (d12 == d13 ? 0 : -1)));
                C7TB c7tb = new C7TB();
                c7tb.A02 = c132756Mc2;
                c7tb.A04 = c7t1;
                c7tb.A03 = c7t7;
                c7tb.A00 = dA008;
                c7tb.A05 = numA00;
                c7tb.A01 = d13;
                c7tb.A06 = zA1T;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (!zA1T) {
                    priorityQueue.add(c7tb);
                }
            }
        }
        C7TB c7tb2 = (C7TB) priorityQueue.poll();
        if (c7tb2 == null) {
            interfaceC1518278m.A5E(EnumC52239Phj.A0S);
            C132756Mc c132756Mc3 = null;
            for (C132756Mc c132756Mc4 : c132756McArr) {
                if (c132756Mc3 == null || c132756Mc4.A05 < c132756Mc3.A05) {
                    c132756Mc3 = c132756Mc4;
                }
            }
            if (c132756Mc3 == null) {
                throw AnonymousClass001.A0L("No formats provided");
            }
            C7Pm c7Pm = new C7Pm();
            c7Pm.A01 = c132756Mc3;
            return c7Pm;
        }
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.ENGLISH);
        numberFormat.setMaximumFractionDigits(2);
        Pfs pfs = Pfs.A04;
        C7T1 c7t12 = c7tb2.A04;
        C7T0 c7t02 = c7t12.A03;
        InterfaceC1518278m.A00(pfs, interfaceC1518278m, numberFormat, c7t02.A01);
        InterfaceC1518278m.A00(Pfs.A0D, interfaceC1518278m, numberFormat, c7tb2.A01);
        InterfaceC1518278m.A00(Pfs.A0G, interfaceC1518278m, numberFormat, c7tb2.A00);
        InterfaceC1518278m.A00(Pfs.A06, interfaceC1518278m, numberFormat, c7t02.A02);
        InterfaceC1518278m.A00(Pfs.A0K, interfaceC1518278m, numberFormat, c7t02.A00);
        InterfaceC1518278m.A00(Pfs.A0F, interfaceC1518278m, numberFormat, c7t12.A00);
        Pfs pfs2 = Pfs.A0E;
        C7T7 c7t72 = c7tb2.A03;
        InterfaceC1518278m.A00(pfs2, interfaceC1518278m, numberFormat, c7t72.A02);
        interfaceC1518278m.A5F(Pfs.A0J, c7t72.A04);
        interfaceC1518278m.A5F(Pfs.A0C, AbstractC156007Tm.A00(c7tb2.A05));
        C132756Mc c132756Mc5 = c7tb2.A02;
        long j8 = c7tb2.A04.A02;
        C7Pm c7Pm2 = new C7Pm();
        c7Pm2.A01 = c132756Mc5;
        c7Pm2.A00 = j8;
        return c7Pm2;
    }

    @Override // p000X.InterfaceC164177li
    public boolean BYB() {
        return false;
    }

    @Override // p000X.InterfaceC164177li
    public boolean D8r() {
        return false;
    }
}
