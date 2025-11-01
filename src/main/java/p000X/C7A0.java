package p000X;

import android.os.SystemClock;
import com.facebook.exoplayer.bandwidthestimator.estimate.VideoBandwidthEstimate;
import com.facebook.exoplayer.bandwidthestimator.impl.WeightedMeanBandwidthEstimatorXPlat;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.7A0, reason: invalid class name */
/* loaded from: classes4.dex */
public class C7A0 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public C111295Jr A06 = new C111295Jr();
    public InterfaceC164167lh A07;

    public C7A0() {
        final InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
        this.A07 = new InterfaceC164167lh(interfaceC111315Jt) { // from class: X.5Jv
            public WeightedMeanBandwidthEstimatorXPlat A01;
            public boolean A02;
            public final InterfaceC111315Jt A03;
            public final Deque A04 = new LinkedList();
            public final Deque A05 = new LinkedList();
            public VideoBandwidthEstimate A00 = new VideoBandwidthEstimate();

            {
                this.A03 = interfaceC111315Jt;
            }

            private final void A00() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                while (true) {
                    Deque deque = this.A04;
                    if (deque.size() <= 10 || jElapsedRealtime - ((AbstractC152257Ai) deque.getFirst()).A00 <= 20000) {
                        break;
                    }
                    deque.removeFirst();
                    this.A02 = true;
                }
                while (true) {
                    Deque deque2 = this.A05;
                    if (deque2.size() <= 10 || jElapsedRealtime - ((AbstractC152257Ai) deque2.getFirst()).A00 <= 20000) {
                        return;
                    }
                    deque2.removeFirst();
                    this.A02 = true;
                }
            }

            @Override // p000X.InterfaceC164167lh
            public synchronized void addSample(long j, long j2, long j3, long j4, long j5, boolean z, boolean z2) {
                if (j > 0 && j2 > j && j3 > 0) {
                    WeightedMeanBandwidthEstimatorXPlat weightedMeanBandwidthEstimatorXPlat = this.A01;
                    if (weightedMeanBandwidthEstimatorXPlat == null) {
                        if (z) {
                            Deque deque = this.A05;
                            deque.add(new C116365dY(j, j3, SystemClock.elapsedRealtime(), j4, !deque.isEmpty() ? j - ((C116365dY) deque.getLast()).A02 : 0L));
                        }
                        if (z2) {
                            long j6 = (ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS * j3) / (j2 - j);
                            Deque deque2 = this.A04;
                            deque2.add(new C116575dt(j6, j3, SystemClock.elapsedRealtime(), j5, !deque2.isEmpty() ? j6 - ((C116575dt) deque2.getLast()).A00 : 0L));
                        }
                        A00();
                        this.A02 = true;
                    } else if (z && z2) {
                        weightedMeanBandwidthEstimatorXPlat.addSample(j, j2, j3);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:152:0x03fc A[Catch: all -> 0x0614, TryCatch #0 {, blocks: (B:18:0x0045, B:19:0x0054, B:21:0x005a, B:23:0x0062, B:25:0x006c, B:27:0x0072, B:32:0x0088, B:33:0x008c, B:35:0x0092, B:43:0x00aa, B:44:0x00b5, B:45:0x00c0, B:47:0x00c6, B:49:0x00ce, B:51:0x00d8, B:53:0x00de, B:58:0x00f4, B:59:0x00f8, B:61:0x00fe, B:67:0x0111, B:68:0x011c, B:70:0x0128, B:72:0x013d, B:73:0x0153, B:75:0x0159, B:76:0x016f, B:78:0x0175, B:79:0x017d, B:82:0x018c, B:83:0x01ab, B:85:0x01b1, B:86:0x01c4, B:88:0x01ca, B:89:0x01d3, B:92:0x01dd, B:149:0x03e6, B:216:0x0566, B:217:0x056a, B:93:0x020f, B:57:0x00ef, B:31:0x0083, B:96:0x021d, B:98:0x022f, B:99:0x023a, B:101:0x0240, B:103:0x0256, B:104:0x0264, B:106:0x0271, B:112:0x028f, B:113:0x029e, B:115:0x02c7, B:116:0x02d0, B:118:0x02d6, B:120:0x02ea, B:121:0x02f6, B:123:0x02fc, B:129:0x031a, B:130:0x0328, B:133:0x0351, B:139:0x0362, B:140:0x0368, B:141:0x0372, B:143:0x037a, B:144:0x0392, B:145:0x039a, B:147:0x03a0, B:148:0x03b8, B:150:0x03ec, B:152:0x03fc, B:157:0x040a, B:158:0x0413, B:160:0x0419, B:165:0x0432, B:166:0x0438, B:167:0x0449, B:169:0x0456, B:171:0x0465, B:174:0x046d, B:182:0x0485, B:183:0x0492, B:184:0x04b3, B:176:0x0474, B:185:0x04b9, B:187:0x04c1, B:188:0x04c8, B:190:0x04ce, B:195:0x04e9, B:196:0x04ef, B:197:0x04fc, B:199:0x0502, B:201:0x0511, B:204:0x051b, B:212:0x0533, B:213:0x053e, B:214:0x055c, B:206:0x0522, B:215:0x0561, B:218:0x056b, B:219:0x0585, B:221:0x058d, B:222:0x05ac, B:223:0x05b7, B:225:0x05bd, B:226:0x05d8), top: B:238:0x003d, outer: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0404  */
            /* JADX WARN: Removed duplicated region for block: B:164:0x042f  */
            /* JADX WARN: Removed duplicated region for block: B:194:0x04e6  */
            /* JADX WARN: Removed duplicated region for block: B:231:0x0616 A[Catch: all -> 0x0625, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0015, B:9:0x001c, B:10:0x0022, B:12:0x0030, B:16:0x003f, B:232:0x061f, B:94:0x0215, B:230:0x0615, B:231:0x0616, B:18:0x0045, B:19:0x0054, B:21:0x005a, B:23:0x0062, B:25:0x006c, B:27:0x0072, B:32:0x0088, B:33:0x008c, B:35:0x0092, B:43:0x00aa, B:44:0x00b5, B:45:0x00c0, B:47:0x00c6, B:49:0x00ce, B:51:0x00d8, B:53:0x00de, B:58:0x00f4, B:59:0x00f8, B:61:0x00fe, B:67:0x0111, B:68:0x011c, B:70:0x0128, B:72:0x013d, B:73:0x0153, B:75:0x0159, B:76:0x016f, B:78:0x0175, B:79:0x017d, B:82:0x018c, B:83:0x01ab, B:85:0x01b1, B:86:0x01c4, B:88:0x01ca, B:89:0x01d3, B:92:0x01dd, B:149:0x03e6, B:216:0x0566, B:217:0x056a, B:93:0x020f, B:57:0x00ef, B:31:0x0083, B:96:0x021d, B:98:0x022f, B:99:0x023a, B:101:0x0240, B:103:0x0256, B:104:0x0264, B:106:0x0271, B:112:0x028f, B:113:0x029e, B:115:0x02c7, B:116:0x02d0, B:118:0x02d6, B:120:0x02ea, B:121:0x02f6, B:123:0x02fc, B:129:0x031a, B:130:0x0328, B:133:0x0351, B:139:0x0362, B:140:0x0368, B:141:0x0372, B:143:0x037a, B:144:0x0392, B:145:0x039a, B:147:0x03a0, B:148:0x03b8, B:150:0x03ec, B:152:0x03fc, B:157:0x040a, B:158:0x0413, B:160:0x0419, B:165:0x0432, B:166:0x0438, B:167:0x0449, B:169:0x0456, B:171:0x0465, B:174:0x046d, B:182:0x0485, B:183:0x0492, B:184:0x04b3, B:176:0x0474, B:185:0x04b9, B:187:0x04c1, B:188:0x04c8, B:190:0x04ce, B:195:0x04e9, B:196:0x04ef, B:197:0x04fc, B:199:0x0502, B:201:0x0511, B:204:0x051b, B:212:0x0533, B:213:0x053e, B:214:0x055c, B:206:0x0522, B:215:0x0561, B:218:0x056b, B:219:0x0585, B:221:0x058d, B:222:0x05ac, B:223:0x05b7, B:225:0x05bd, B:226:0x05d8), top: B:239:0x0003, inners: #0 }] */
            @Override // p000X.InterfaceC164167lh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public synchronized VideoBandwidthEstimate getBandwidthEstimate(AbrContextAwareConfiguration abrContextAwareConfiguration) {
                VideoBandwidthEstimate videoBandwidthEstimate;
                C111325Jv c111325Jv;
                double dAbs;
                double maxAlphaLowPassEMATtfbUp;
                double maxAlphaLowPassEMABwDown;
                boolean z;
                double dMax;
                double dMax2;
                WeightedMeanBandwidthEstimatorXPlat weightedMeanBandwidthEstimatorXPlat = this.A01;
                if (weightedMeanBandwidthEstimatorXPlat != null) {
                    videoBandwidthEstimate = weightedMeanBandwidthEstimatorXPlat.getBandwidthEstimate(abrContextAwareConfiguration);
                    videoBandwidthEstimate.abrConfig = abrContextAwareConfiguration;
                } else {
                    A00();
                    if (this.A02) {
                        Deque deque = this.A04;
                        boolean z2 = false;
                        if (!deque.isEmpty()) {
                            Deque deque2 = this.A05;
                            if (deque2.isEmpty()) {
                                videoBandwidthEstimate = new VideoBandwidthEstimate();
                                c111325Jv = this;
                                c111325Jv.A00 = videoBandwidthEstimate;
                            } else if (abrContextAwareConfiguration == null) {
                                double[] dArr = new double[deque2.size()];
                                double[] dArr2 = new double[deque.size()];
                                if (abrContextAwareConfiguration == null) {
                                    boolean z3 = abrContextAwareConfiguration.shouldUseLowPassWithWeightedEMAForBWEstimation();
                                    long jAbs = 0;
                                    if (z3) {
                                        Iterator it = deque.iterator();
                                        C24750yX.A0C(it);
                                        long jAbs2 = 0;
                                        while (it.hasNext()) {
                                            jAbs2 = (long) (jAbs2 + Math.abs(((C116575dt) it.next()).A01));
                                        }
                                        long size = jAbs2 > 0 ? jAbs2 / deque.size() : 1L;
                                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        Iterator it2 = deque.iterator();
                                        C24750yX.A0C(it2);
                                        double d = 0.0d;
                                        double dLog = 0.0d;
                                        int i = 0;
                                        while (true) {
                                            double dAbs2 = 1.0d;
                                            if (it2.hasNext()) {
                                                C116575dt c116575dt = (C116575dt) it2.next();
                                                double d2 = (jElapsedRealtime - ((AbstractC152257Ai) c116575dt).A00) / 1000.0d;
                                                if (z3) {
                                                    long j = c116575dt.A01;
                                                    if (j >= 0) {
                                                        if (abrContextAwareConfiguration == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        maxAlphaLowPassEMABwDown = abrContextAwareConfiguration.getMaxAlphaLowPassEMABwUp();
                                                    } else {
                                                        if (abrContextAwareConfiguration == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        maxAlphaLowPassEMABwDown = abrContextAwareConfiguration.getMaxAlphaLowPassEMABwDown();
                                                    }
                                                    if (size > 0) {
                                                        z3 = true;
                                                        dAbs2 = 1.0d / ((Math.abs(j) / size) + 1.0d);
                                                    } else {
                                                        z3 = true;
                                                    }
                                                } else {
                                                    z3 = false;
                                                    maxAlphaLowPassEMABwDown = 1.0d;
                                                }
                                                double dExp = Math.exp(d2 * (-0.1d)) * ((AbstractC152257Ai) c116575dt).A02 * dAbs2 * maxAlphaLowPassEMABwDown;
                                                dLog += Math.log(c116575dt.A00) * dExp;
                                                d += dExp;
                                                dArr2[i] = dExp;
                                                i++;
                                            } else if (z3) {
                                                Iterator it3 = deque2.iterator();
                                                C24750yX.A0C(it3);
                                                while (it3.hasNext()) {
                                                    jAbs = (long) (jAbs + Math.abs(((C116365dY) it3.next()).A01));
                                                }
                                                long size2 = jAbs > 0 ? jAbs / deque2.size() : 1L;
                                                Iterator it4 = deque2.iterator();
                                                C24750yX.A0C(it4);
                                                double d3 = 0.0d;
                                                int i2 = 0;
                                                double dLog2 = 0.0d;
                                                while (it4.hasNext()) {
                                                    C116365dY c116365dY = (C116365dY) it4.next();
                                                    double d4 = (jElapsedRealtime - ((AbstractC152257Ai) c116365dY).A00) / 1000.0d;
                                                    if (z3) {
                                                        long j2 = c116365dY.A01;
                                                        if (j2 <= 0) {
                                                            if (abrContextAwareConfiguration == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            maxAlphaLowPassEMATtfbUp = abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbDown();
                                                        } else {
                                                            if (abrContextAwareConfiguration == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            maxAlphaLowPassEMATtfbUp = abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbUp();
                                                        }
                                                        dAbs = size2 > 0 ? 1.0d / ((Math.abs(j2) / size2) + 1.0d) : 1.0d;
                                                    } else {
                                                        dAbs = 1.0d;
                                                        maxAlphaLowPassEMATtfbUp = 1.0d;
                                                    }
                                                    double dExp2 = Math.exp(d4 * (-0.25d)) * ((AbstractC152257Ai) c116365dY).A02 * dAbs * maxAlphaLowPassEMATtfbUp;
                                                    dLog2 += Math.log(c116365dY.A02) * dExp2;
                                                    d3 += dExp2;
                                                    dArr[i2] = dExp2;
                                                    i2++;
                                                }
                                                long jExp = (long) Math.exp(dLog / d);
                                                long jExp2 = (long) Math.exp(dLog2 / d3);
                                                Iterator it5 = deque.iterator();
                                                C24750yX.A0C(it5);
                                                long jPow = -1;
                                                int i3 = 0;
                                                while (it5.hasNext()) {
                                                    jPow = (long) (jPow + ((dArr2[i3] * Math.pow((((C116575dt) it5.next()).A00 - jExp) / 1000, 2.0d)) / d));
                                                    i3++;
                                                }
                                                Iterator it6 = deque2.iterator();
                                                C24750yX.A0C(it6);
                                                long jPow2 = -1;
                                                int i4 = 0;
                                                while (it6.hasNext()) {
                                                    jPow2 = (long) (jPow2 + ((dArr[i4] * Math.pow(((C116365dY) it6.next()).A02 - jExp2, 2.0d)) / d3));
                                                    i4++;
                                                }
                                                videoBandwidthEstimate = new VideoBandwidthEstimate(jExp2, (long) d3, (long) Math.sqrt(jPow2), jExp, (long) d, ((long) Math.sqrt(jPow)) * 1000, (deque.size() + deque2.size()) / 2, abrContextAwareConfiguration);
                                                c111325Jv = this;
                                                c111325Jv.A00 = videoBandwidthEstimate;
                                                if (abrContextAwareConfiguration == null) {
                                                    z2 = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (abrContextAwareConfiguration.shouldUseLowPassEMAForBWEstimation()) {
                                    Iterator it7 = deque.iterator();
                                    C24750yX.A0C(it7);
                                    C116365dY c116365dY2 = null;
                                    C116575dt c116575dt2 = null;
                                    double dAbs3 = 0.0d;
                                    double d5 = 0.0d;
                                    while (it7.hasNext()) {
                                        C116575dt c116575dt3 = (C116575dt) it7.next();
                                        if (c116575dt2 != null) {
                                            d5 = c116575dt3.A01;
                                            dAbs3 += Math.abs(d5);
                                        }
                                        c116575dt2 = c116575dt3;
                                    }
                                    if (deque.size() > 1) {
                                        dAbs3 = (dAbs3 - Math.abs(d5)) / (deque.size() - 1);
                                    }
                                    double maxAlphaLowPassEMABwDown2 = d5 < 0.0d ? abrContextAwareConfiguration.getMaxAlphaLowPassEMABwDown() : abrContextAwareConfiguration.getMaxAlphaLowPassEMABwUp();
                                    double maxAlphaLowPassEMABwDown3 = abrContextAwareConfiguration.shouldUseLowPassEMAAsymmetryForBWEstimation() ? abrContextAwareConfiguration.getMaxAlphaLowPassEMABwDown() / abrContextAwareConfiguration.getMaxAlphaLowPassEMABwUp() : 1.0d;
                                    if (dAbs3 > 0.0d) {
                                        maxAlphaLowPassEMABwDown2 *= 1.0d / ((d5 < 0.0d ? maxAlphaLowPassEMABwDown3 : 1.0d) + (Math.abs(d5) / dAbs3));
                                    }
                                    Iterator it8 = deque2.iterator();
                                    C24750yX.A0C(it8);
                                    double dAbs4 = 0.0d;
                                    double d6 = 0.0d;
                                    while (it8.hasNext()) {
                                        C116365dY c116365dY3 = (C116365dY) it8.next();
                                        if (c116365dY2 != null) {
                                            d6 = c116365dY3.A01;
                                            dAbs4 += Math.abs(d6);
                                        }
                                        c116365dY2 = c116365dY3;
                                    }
                                    if (deque2.size() > 1) {
                                        dAbs4 = (dAbs4 - Math.abs(d6)) / (deque2.size() - 1);
                                    }
                                    double maxAlphaLowPassEMATtfbDown = d6 < 0.0d ? abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbDown() : abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbUp();
                                    if (abrContextAwareConfiguration.shouldUseLowPassEMAAsymmetryForBWEstimation()) {
                                        maxAlphaLowPassEMABwDown3 = abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbUp() / abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbDown();
                                    }
                                    if (dAbs4 > 0.0d) {
                                        if (d6 < 0.0d) {
                                            maxAlphaLowPassEMABwDown3 = 1.0d;
                                        }
                                        maxAlphaLowPassEMATtfbDown *= 1.0d / (maxAlphaLowPassEMABwDown3 + (Math.abs(d6) / dAbs4));
                                    }
                                    double d7 = 1.0d - maxAlphaLowPassEMABwDown2;
                                    if (((C116575dt) deque.peekLast()) == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    long j3 = (long) ((d7 * r6.A02) + (r6.A00 * maxAlphaLowPassEMABwDown2));
                                    double d8 = 1.0d - maxAlphaLowPassEMATtfbDown;
                                    if (((C116365dY) deque2.peekLast()) == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    long j4 = (long) ((d8 * r6.A00) + (r6.A02 * maxAlphaLowPassEMATtfbDown));
                                    Iterator it9 = deque.iterator();
                                    C24750yX.A0C(it9);
                                    double size3 = 0.0d;
                                    double dPow = 0.0d;
                                    while (it9.hasNext()) {
                                        dPow = Math.pow(AbstractC93734aB.A07(((C116575dt) it9.next()).A00 - j3), 2.0d);
                                        size3 += dPow;
                                    }
                                    if (deque.size() > 1) {
                                        size3 = (size3 - dPow) / (deque.size() - 1);
                                    }
                                    double maxAlphaLowPassEMABwVol = abrContextAwareConfiguration.getMaxAlphaLowPassEMABwVol();
                                    if (maxAlphaLowPassEMABwVol > 0.001d) {
                                        maxAlphaLowPassEMABwDown2 = maxAlphaLowPassEMABwVol;
                                    }
                                    long jSqrt = ((long) (((1.0d - maxAlphaLowPassEMABwDown2) * Math.sqrt(size3)) + (maxAlphaLowPassEMABwDown2 * Math.sqrt(dPow)))) * 1000;
                                    Iterator it10 = deque2.iterator();
                                    C24750yX.A0C(it10);
                                    double dPow2 = 0.0d;
                                    double size4 = 0.0d;
                                    while (it10.hasNext()) {
                                        dPow2 = Math.pow(((C116365dY) it10.next()).A02 - j4, 2.0d);
                                        size4 += dPow2;
                                    }
                                    if (deque2.size() > 1) {
                                        size4 = (size4 - dPow2) / (deque2.size() - 1);
                                    }
                                    double maxAlphaLowPassEMATtfbVol = abrContextAwareConfiguration.getMaxAlphaLowPassEMATtfbVol();
                                    if (maxAlphaLowPassEMATtfbVol > 0.001d) {
                                        maxAlphaLowPassEMATtfbDown = maxAlphaLowPassEMATtfbVol;
                                    }
                                    videoBandwidthEstimate = new VideoBandwidthEstimate(j4, 1000L, (long) (((1.0d - maxAlphaLowPassEMATtfbDown) * Math.sqrt(size4)) + (maxAlphaLowPassEMATtfbDown * Math.sqrt(dPow2))), j3, 1000L, jSqrt, (deque.size() + deque2.size()) / 2, abrContextAwareConfiguration);
                                } else {
                                    if (abrContextAwareConfiguration.abrSetting.enableXPlatBweParity) {
                                        double[] dArr3 = new double[deque2.size()];
                                        double[] dArr4 = new double[deque.size()];
                                        if (abrContextAwareConfiguration.shouldUseLowPassWithWeightedEMAForBWEstimation()) {
                                            z = true;
                                            Iterator it11 = deque.iterator();
                                            C24750yX.A0C(it11);
                                            dMax = 1.0d;
                                            while (it11.hasNext()) {
                                                dMax = Math.max(Math.abs(((C116575dt) it11.next()).A01), dMax);
                                            }
                                        } else {
                                            z = false;
                                            dMax = 1.0d;
                                        }
                                        Iterator it12 = deque.iterator();
                                        C24750yX.A0C(it12);
                                        double dLog3 = 0.0d;
                                        double d9 = 0.0d;
                                        int i5 = 0;
                                        while (it12.hasNext()) {
                                            C116575dt c116575dt4 = (C116575dt) it12.next();
                                            double dExp3 = Math.exp(((((AbstractC152257Ai) ((C116575dt) deque.getLast())).A00 - ((AbstractC152257Ai) c116575dt4).A00) / 1000.0d) * (-0.1d)) * Math.sqrt(((AbstractC152257Ai) c116575dt4).A01) * ((!z || dMax <= 0.0d) ? 1.0d : 1.0d / ((Math.abs(c116575dt4.A01) / (0.5d * dMax)) + 1.0d)) * 1.0d;
                                            dLog3 += Math.log(c116575dt4.A00) * dExp3;
                                            d9 += dExp3;
                                            dArr4[i5] = dExp3;
                                            i5++;
                                        }
                                        if (z) {
                                            Iterator it13 = deque2.iterator();
                                            C24750yX.A0C(it13);
                                            dMax2 = 1.0d;
                                            while (it13.hasNext()) {
                                                dMax2 = Math.max(Math.abs(((C116365dY) it13.next()).A01), dMax2);
                                            }
                                        } else {
                                            dMax2 = 1.0d;
                                        }
                                        Iterator it14 = deque2.iterator();
                                        C24750yX.A0C(it14);
                                        double d10 = 0.0d;
                                        double dLog4 = 0.0d;
                                        int i6 = 0;
                                        while (it14.hasNext()) {
                                            C116365dY c116365dY4 = (C116365dY) it14.next();
                                            double dExp4 = Math.exp(((((AbstractC152257Ai) ((C116365dY) deque2.getLast())).A00 - ((AbstractC152257Ai) c116365dY4).A00) / 1000.0d) * (-0.25d)) * Math.sqrt(((AbstractC152257Ai) c116365dY4).A01) * ((!z || dMax2 <= 0.0d) ? 1.0d : 1.0d / ((Math.abs(c116365dY4.A01) / (dMax2 * 0.5d)) + 1.0d)) * 1.0d;
                                            dLog4 += Math.log(c116365dY4.A02) * dExp4;
                                            d10 += dExp4;
                                            dArr3[i6] = dExp4;
                                            i6++;
                                        }
                                        double dPow3 = 0.0d;
                                        double dExp5 = d9 > 0.0d ? Math.exp(dLog3 / d9) : 0.0d;
                                        double dExp6 = d10 > 0.0d ? Math.exp(dLog4 / d10) : 0.0d;
                                        Iterator it15 = deque.iterator();
                                        C24750yX.A0C(it15);
                                        double dPow4 = 0.0d;
                                        int i7 = 0;
                                        while (it15.hasNext()) {
                                            dPow4 += (dArr4[i7] * Math.pow(((C116575dt) it15.next()).A00 - dExp5, 2.0d)) / d9;
                                            i7++;
                                        }
                                        Iterator it16 = deque2.iterator();
                                        C24750yX.A0C(it16);
                                        int i8 = 0;
                                        while (it16.hasNext()) {
                                            dPow3 += (dArr3[i8] * Math.pow(((C116365dY) it16.next()).A02 - dExp6, 2.0d)) / d10;
                                            i8++;
                                        }
                                        videoBandwidthEstimate = new VideoBandwidthEstimate((long) dExp6, 1000L, (long) Math.sqrt(dPow3), (long) dExp5, 1000L, (long) Math.sqrt(dPow4), (deque.size() + deque2.size()) / 2, abrContextAwareConfiguration);
                                    }
                                    double[] dArr5 = new double[deque2.size()];
                                    double[] dArr22 = new double[deque.size()];
                                    if (abrContextAwareConfiguration == null) {
                                    }
                                }
                                c111325Jv = this;
                                c111325Jv.A00 = videoBandwidthEstimate;
                            }
                            c111325Jv.A02 = z2;
                        }
                    } else {
                        videoBandwidthEstimate = this.A00;
                    }
                }
                return videoBandwidthEstimate;
            }

            @Override // p000X.InterfaceC164167lh
            public void reset(C115315be c115315be) {
                if (c115315be.useXPlatBwe) {
                    WeightedMeanBandwidthEstimatorXPlat weightedMeanBandwidthEstimatorXPlat = new WeightedMeanBandwidthEstimatorXPlat();
                    this.A01 = weightedMeanBandwidthEstimatorXPlat;
                    weightedMeanBandwidthEstimatorXPlat.setParams(c115315be.xplatUseLowPassFilter, c115315be.xplatLowPassFilterAlphaMultiplier, c115315be.xplatWindowSizeSeconds, c115315be.xplatWindowMinSamples, c115315be.xplatSizeThreshBytes, c115315be.xplatAlphaBitrate, c115315be.xplatAlphaLatency, c115315be.xplatMaxNumSmallSamplesIgnored);
                }
                this.A00 = new VideoBandwidthEstimate();
                this.A02 = false;
                this.A04.clear();
                this.A05.clear();
            }
        };
        this.A02 = -1L;
        this.A03 = -1L;
        this.A04 = -1L;
    }

    public final synchronized long A01() {
        return this.A02;
    }

    public final synchronized void A02(long j, long j2, int i) {
        this.A05 = (long) Math.max(this.A05, j2);
        if (j > 0) {
            this.A06.A01(i, j);
            float fA00 = this.A06.A00();
            this.A02 = Float.isNaN(fA00) ? -1L : (long) fA00;
            this.A00++;
        }
    }

    public synchronized void A03(AbrContextAwareConfiguration abrContextAwareConfiguration, C116345dW c116345dW, boolean z, boolean z2) {
        this.A01++;
        long j = c116345dW.A06;
        if (j > 0 && !c116345dW.A0B && !c116345dW.A0C) {
            long j2 = c116345dW.A00;
            long j3 = c116345dW.A05;
            long j4 = j2 - j3;
            long j5 = j4 + c116345dW.A01;
            long j6 = j3 + j + j5;
            long j7 = j5 > 0 ? (c116345dW.A02 * ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS) / j5 : 0L;
            int i = c116345dW.A02;
            int iSqrt = i > 0 ? (int) Math.sqrt(i) : 0;
            long j8 = i;
            this.A03 = j8;
            this.A04 = j5;
            this.A07.addSample(j4, j5, j8, c116345dW.A0A, c116345dW.A03, z, z2);
            if (z && z2) {
                A02(j7, j6, iSqrt);
            }
        }
    }
}
