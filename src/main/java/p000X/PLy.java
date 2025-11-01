package p000X;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.media3.common.util.Util;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PLy extends RDO {
    public static HashMap A00 = AnonymousClass001.A0w();

    public static C6OB A00(C53607QRo c53607QRo, AbstractC54000QlN abstractC54000QlN, C6OD c6od, String str, int i) {
        Map mapEmptyMap = Collections.emptyMap();
        Uri uriA00 = c53607QRo.A00(str);
        long j = c53607QRo.A02;
        long j2 = c53607QRo.A01;
        String strA05 = abstractC54000QlN.A05();
        if (strA05 == null) {
            strA05 = c53607QRo.A00(((C52825Pu4) C18N.A0p(abstractC54000QlN.A05)).A03).toString();
        }
        AbstractC116205dI.A04(uriA00, "The uri must be set.");
        return new C6OB(uriA00, c6od, strA05, mapEmptyMap, null, 1, i, 0L, j, j2);
    }

    @Override // p000X.RDO, p000X.InterfaceC55852Rr4
    public long AY9(C116795eF c116795eF, long j) {
        if (this.A0R.A0y) {
            return super.AY9(c116795eF, j);
        }
        for (QS4 qs4 : this.A0p) {
            if (qs4.A02 != null) {
                long jBCc = qs4.A02.BCc(qs4.A00);
                if (jBCc != 0) {
                    long jA04 = qs4.A04(j);
                    long jA00 = InterfaceC56096Rvl.A00(qs4, jA04);
                    if (jA00 < j && (jBCc == -1 || jA04 < ((qs4.A02.Aow() + qs4.A01) + jBCc) - 1)) {
                        jA00 = InterfaceC56096Rvl.A00(qs4, jA04 + 1);
                    }
                    return c116795eF.A00(j, jA00, jA00);
                }
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:576:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0448 A[PHI: r0
      0x0448: PHI (r0v47 long) = (r0v45 long), (r0v297 long), (r0v297 long), (r0v297 long) binds: [B:674:0x0508, B:631:0x0436, B:633:0x043a, B:637:0x0446] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:641:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0487 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:654:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0541 A[PHI: r16
      0x0541: PHI (r16v4 long) = (r16v1 long), (r16v1 long), (r16v7 long) binds: [B:692:0x055e, B:694:0x0562, B:682:0x053f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:848:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:857:0x098f  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:887:0x0a10  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:917:0x0b43  */
    /* JADX WARN: Removed duplicated region for block: B:921:0x0b52 A[LOOP:4: B:919:0x0b4c->B:921:0x0b52, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:924:0x0b6f  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0bae  */
    /* JADX WARN: Removed duplicated region for block: B:951:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC55852Rr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void B1u(QH4 qh4, List list, long j, long j2, long j3) {
        long jMax;
        boolean zA1N;
        long jA00;
        Pair pairCreate;
        long jA07;
        boolean z;
        AbstractC54000QlN abstractC54000QlN;
        AbstractC54000QlN abstractC54000QlN2;
        C54135Qpy c54135Qpy;
        boolean z2;
        long jA002;
        long jA03;
        long j4;
        int i;
        int i2;
        String strA05;
        C6OB c6ob;
        String str;
        Iterator itA12;
        int i3;
        C51457Ote c51457Ote;
        C54135Qpy c54135Qpy2;
        boolean z3;
        int i4;
        C115755cT c115755cT;
        C54135Qpy c54135Qpy3;
        int i5;
        int iBCo;
        long j5 = j2;
        this.A0A = j5;
        boolean z4 = this.A0i;
        if (this.A0c == null) {
            if (z4 && this.A0b.A0Q) {
                return;
            }
            AbstractC51459Otg abstractC51459Otg = list.isEmpty() ? null : (AbstractC51459Otg) AbstractC50864Ofz.A0z(list);
            R0D r0d = this.A0K;
            if (r0d == null || r0d != abstractC51459Otg) {
                C6NL c6nl = this.A0b;
                long jA0B = Util.A0B(c6nl.A02) + Util.A0B(C6NL.A00(c6nl, this.A05).A00) + j2;
                C6OO c6oo = this.A0Z;
                if (c6oo != null) {
                    C54135Qpy c54135Qpy4 = c6oo.A05;
                    C6NL c6nl2 = c54135Qpy4.A04;
                    if (c6nl2.A0Q) {
                        if (c54135Qpy4.A07) {
                            return;
                        }
                        Map.Entry entryCeilingEntry = c54135Qpy4.A05.ceilingEntry(Long.valueOf(c6nl2.A0B));
                        if (entryCeilingEntry != null && AnonymousClass001.A07(entryCeilingEntry.getValue()) < jA0B) {
                            long jA072 = AnonymousClass001.A07(entryCeilingEntry.getKey());
                            C51450OtX c51450OtX = ((RDR) c54135Qpy4.A03).A00;
                            long j6 = c51450OtX.A03;
                            if (j6 == -9223372036854775807L || j6 < jA072) {
                                c51450OtX.A03 = jA072;
                            }
                            C54135Qpy.A00(c54135Qpy4, "publish_time_expired");
                            return;
                        }
                    }
                }
                long jA0B2 = Util.A0B(Util.A0A(this.A08));
                C6NL c6nl3 = this.A0b;
                long j7 = c6nl3.A02;
                long jA0B3 = j7 != -9223372036854775807L ? jA0B2 - Util.A0B(j7 + C6NL.A00(c6nl3, this.A05).A00) : -9223372036854775807L;
                if (this.A0b.A0Q) {
                    QS4[] qs4Arr = this.A0p;
                    QS4 qs4 = qs4Arr[0];
                    if (qs4.A02.BCc(qs4.A00) != 0) {
                        long jA032 = qs4Arr[0].A03(qs4Arr[0].A01(jA0B2));
                        C6NL c6nl4 = this.A0b;
                        long j8 = c6nl4.A02;
                        jMax = Math.max(0L, Math.min(j8 != -9223372036854775807L ? jA0B2 - Util.A0B(j8 + C6NL.A00(c6nl4, this.A05).A00) : -9223372036854775807L, jA032) - j);
                    } else {
                        jMax = -9223372036854775807L;
                    }
                    if (this.A0n) {
                        InterfaceC132646Lr interfaceC132646Lr = this.A0L;
                        if (interfaceC132646Lr instanceof R06) {
                            interfaceC132646Lr = ((R06) interfaceC132646Lr).A00;
                        }
                        if (interfaceC132646Lr instanceof InterfaceC56113RwD) {
                            ((InterfaceC56113RwD) interfaceC132646Lr).DJ4(this, list, new InterfaceC56080RvV[0], j, j3, jMax);
                        } else {
                            interfaceC132646Lr.DJ3(list, new InterfaceC56080RvV[0], j, j3, jMax);
                        }
                    } else {
                        int length = this.A0L.length();
                        InterfaceC56080RvV[] interfaceC56080RvVArr = new InterfaceC56080RvV[length];
                        for (int i6 = 0; i6 < length; i6++) {
                            QS4 qs42 = this.A0p[i6];
                            if (qs42.A02 == null) {
                                interfaceC56080RvVArr[i6] = InterfaceC56080RvV.A00;
                            } else {
                                long jAou = qs42.A02.Aou(qs42.A00, jA0B2) + qs42.A01;
                                long jA01 = qs42.A01(jA0B2);
                                long jA003 = abstractC51459Otg != null ? abstractC51459Otg.A00() : Math.max(jAou, Math.min(qs42.A04(j5), jA01));
                                if (jA003 < jAou) {
                                    interfaceC56080RvVArr[i6] = InterfaceC56080RvV.A00;
                                } else {
                                    QS4 qs4A04 = A04(i6);
                                    C54303Qzx c54303Qzx = new C54303Qzx();
                                    c54303Qzx.A01 = jA003;
                                    c54303Qzx.A02 = jA01;
                                    c54303Qzx.A00 = jA003 - 1;
                                    c54303Qzx.A03 = qs4A04;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC56080RvVArr[i6] = c54303Qzx;
                                }
                            }
                        }
                        this.A0L.DJ3(list, interfaceC56080RvVArr, j, j3, jMax);
                    }
                    InterfaceC132646Lr interfaceC132646Lr2 = this.A0L;
                    C7Si c7Si = (C7Si) interfaceC132646Lr2.BCu();
                    int i7 = this.A01;
                    if (i7 != -1 && i7 != (iBCo = interfaceC132646Lr2.BCo())) {
                        String str2 = (this.A0j && c7Si == null) ? StrictModeDI.empty : c7Si.A06;
                        Log.w("DefaultDashChunkSource", String.format("LaneSwitch: mLastBlockedTrackIndex=%d, trackSelection.getSelectedIndex()=%d, abrDecisionReason=%s, selectedFormat=%s, lastError=%s", Integer.valueOf(i7), Integer.valueOf(iBCo), str2, interfaceC132646Lr2.BCn().toString(), this.A0d.getMessage()));
                        InterfaceC132646Lr interfaceC132646Lr3 = this.A0L;
                        int i8 = this.A01;
                        if (interfaceC132646Lr3.BT7(i8) != -1) {
                            final C132756Mc c132756McApV = interfaceC132646Lr3.ApV(i8);
                            final C132756Mc c132756McBCn = interfaceC132646Lr3.BCn();
                            final String str3 = this.A0p[i8].A07.A03;
                            final String str4 = String.format("BlockListTrack:[abrDecisionReason: %s]", str2);
                            final IOException iOException = this.A0d;
                            InterfaceC56100Rvq interfaceC56100Rvq = new InterfaceC56100Rvq() { // from class: X.Qya
                                @Override // p000X.InterfaceC56100Rvq
                                public final void accept(Object obj) {
                                    C132756Mc c132756Mc = c132756McApV;
                                    C132756Mc c132756Mc2 = c132756McBCn;
                                    String str5 = str3;
                                    String str6 = str4;
                                    IOException iOException2 = iOException;
                                    C6PD c6pdA00 = C6K2.A00(c132756Mc);
                                    C6PD c6pdA002 = C6K2.A00(c132756Mc2);
                                    InterfaceC56023RuT interfaceC56023RuT = ((C6K2) obj).A09;
                                    C116065d4 c116065d4AiJ = interfaceC56023RuT.AiJ();
                                    ArrayList arrayListA03 = c116065d4AiJ != null ? c116065d4AiJ.A03() : AnonymousClass001.A0t();
                                    C53860QhX c53860QhXAIR = interfaceC56023RuT.AIR(Ot0.A01(iOException2, 2000), EnumC51121OkR.A0E);
                                    interfaceC56023RuT.BDJ().Cb4(c6pdA00, c6pdA002, str5, str6, c53860QhXAIR.A01.value, c53860QhXAIR.A00.name(), c53860QhXAIR.A02, c53860QhXAIR.A03, arrayListA03);
                                }
                            };
                            C6N1 c6n1 = this.A0J;
                            if (c6n1 != null) {
                                c6n1.A06(new C54214QyS(interfaceC56100Rvq, 1));
                            }
                        }
                        InterfaceC55707Rn8 interfaceC55707Rn8 = this.A0Q;
                        if (interfaceC55707Rn8 != null && this.A0R.A0O) {
                            HashMap mapA06 = A06();
                            mapA06.put("track_index", Integer.valueOf(this.A0L.BCo()));
                            mapA06.put("track_format", this.A0L.BCn().toString());
                            mapA06.put("track_selection", Integer.valueOf(this.A0L.hashCode()));
                            interfaceC55707Rn8.BfW("laneSwitch", "DefaultDashChunkSource", mapA06);
                        }
                        this.A01 = -1;
                    }
                    QS4 qs4A042 = A04(this.A0L.BCo());
                    InterfaceC132646Lr interfaceC132646Lr4 = this.A0L;
                    boolean z5 = false;
                    if (interfaceC132646Lr4.length() > 1) {
                        int i9 = Integer.MAX_VALUE;
                        for (QS4 qs43 : this.A0p) {
                            int i10 = qs43.A03.A03.A05;
                            if (i9 > i10) {
                                i9 = i10;
                            }
                        }
                        if (i9 == qs4A042.A03.A03.A05) {
                            z5 = true;
                        }
                    }
                    InterfaceC55607RlU interfaceC55607RlU = qs4A042.A05;
                    if (interfaceC55607RlU != null) {
                        AbstractC54000QlN abstractC54000QlN3 = qs4A042.A03;
                        C53607QRo c53607QRo = ((R0T) interfaceC55607RlU).A05 == null ? abstractC54000QlN3.A04 : null;
                        C53607QRo c53607QRoA04 = qs4A042.A02 == null ? abstractC54000QlN3.A04() : null;
                        if (c53607QRo != null || c53607QRoA04 != null) {
                            InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0H;
                            C132756Mc c132756McBCn2 = interfaceC132646Lr4.BCn();
                            int iBCv = interfaceC132646Lr4.BCv();
                            Object objBCu = interfaceC132646Lr4.BCu();
                            int i11 = this.A07;
                            C132106Jo c132106Jo = this.A0T;
                            if (c132106Jo != null) {
                                boolean z6 = c132106Jo.A00 ? false : true;
                                C7ZD c7zd = this.A0R;
                                boolean z7 = c7zd.A0P;
                                boolean z8 = c7zd.A0J;
                                if (c53607QRo != null) {
                                    C53607QRo c53607QRoA01 = c53607QRo.A01(c53607QRoA04, qs4A042.A07.A03);
                                    if (c53607QRoA01 != null) {
                                        c53607QRo = c53607QRoA01;
                                    }
                                } else {
                                    c53607QRo = c53607QRoA04;
                                }
                                AbstractC54000QlN abstractC54000QlN4 = qs4A042.A03;
                                String strA07 = abstractC54000QlN4.A07();
                                String strA06 = abstractC54000QlN4.A06();
                                long j9 = abstractC54000QlN4 instanceof PM8 ? ((PM8) abstractC54000QlN4).A00 : -1L;
                                C6OB c6obA00 = A00(c53607QRo, abstractC54000QlN3, new C6OD(C6OF.A02, new C6OE(), C6PB.A00(abstractC54000QlN3.A03).A07, strA07, strA06, null, "", "", null, null, 0, 0, (int) AbstractC93734aB.A07(j3), i11, -1, -1, -1, -1, -1, r5.A05, SystemClock.elapsedRealtime(), -1L, -1L, -1L, j, (z8 && j2 == 0 && j9 > 0) ? (j9 - c53607QRo.A01) + 1 : -1L, z5, false, z6, false, false, false), qs4A042.A07.A03, 0);
                                if (z7) {
                                    AbstractC139646gE.A01(c6obA00, "x-fb-abr-is-init", ConstantsKt.CAMERA_ID_BACK);
                                    AbstractC139646gE.A01(c6obA00, "x-fb-abr-track-type", Integer.toString(i11));
                                }
                                qh4.A00 = new C51460Oth(c132756McBCn2, interfaceC56106Rw6, c6obA00, interfaceC55607RlU, objBCu, iBCv);
                                z3 = true;
                            }
                        }
                        this.A0h = z3;
                        return;
                    }
                    long j10 = qs4A042.A00;
                    zA1N = AnonymousClass001.A1N((j10 > (-9223372036854775807L) ? 1 : (j10 == (-9223372036854775807L) ? 0 : -1)));
                    if (qs4A042.A02.BCc(j10) != 0) {
                        long jAou2 = qs4A042.A02.Aou(qs4A042.A00, jA0B2) + qs4A042.A01;
                        long jA012 = qs4A042.A01(jA0B2);
                        boolean zA1S = false;
                        if (abstractC51459Otg != null) {
                            jA00 = abstractC51459Otg.A00();
                            if (jA00 < jAou2) {
                                if (this.A0g) {
                                    jA00 = jAou2;
                                } else {
                                    jA00 = -1;
                                    pairCreate = Pair.create(Long.valueOf(jA00), false);
                                    jA07 = AnonymousClass001.A07(pairCreate.first);
                                    if (abstractC51459Otg == null && this.A0R.A0H.enableStartFromCache) {
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        mapA0w.put("segment_num", Long.valueOf(this.A0D));
                                        mapA0w.put("cached_segment_num", Long.valueOf(this.A0C));
                                        this.A0Q.BfW("start_segment_choice", "DefaultDashChunkSourceUpgraded", mapA0w);
                                    }
                                    if (this.A0l && abstractC51459Otg == null && this.A07 == 1 && (c54135Qpy3 = this.A0a) != null) {
                                        c54135Qpy3.A01("cache_start");
                                    }
                                    if (jA07 == -1) {
                                        this.A0c = new C52138Pcm();
                                        return;
                                    }
                                    long jB6o = qs4A042.A02.B6o(jA07 - qs4A042.A01);
                                    Number number = (Number) this.A0e.get(Long.valueOf(jB6o));
                                    if (number != null) {
                                        long jLongValue = number.longValue();
                                        if (jLongValue - jB6o > 0) {
                                            long jBCf = qs4A042.A02.BCf(jLongValue) + qs4A042.A01;
                                            if (jBCf <= 0 || jBCf > jA012) {
                                                jBCf = jA07;
                                                if (jA07 > jA012 || (this.A0m && jA07 >= jA012)) {
                                                    qh4.A01 = zA1N;
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    int i12 = this.A06;
                                                    C7ZD c7zd2 = this.A0R;
                                                    boolean zA1U = C18O.A1U(i12, c7zd2.A07);
                                                    int i13 = c7zd2.A06;
                                                    if (i13 >= 0) {
                                                        boolean z9 = this.A0E + ((long) i13) >= jCurrentTimeMillis;
                                                        int i14 = c7zd2.A05;
                                                        if (i14 > 0) {
                                                            boolean z10 = jA07 < jA012 + ((long) i14);
                                                            int i15 = c7zd2.A0A;
                                                            if (i15 > 0) {
                                                                AbstractC54000QlN abstractC54000QlN5 = qs4A042.A03;
                                                                boolean z11 = (abstractC54000QlN5 instanceof PM8 ? 0L : ((PM9) abstractC54000QlN5).A00.A03) <= ((long) i15);
                                                                if (zA1U && z9 && z10) {
                                                                    z = true;
                                                                    if (!z11) {
                                                                    }
                                                                    abstractC54000QlN = qs4A042.A03;
                                                                    if (!(abstractC54000QlN instanceof PM8)) {
                                                                    }
                                                                    abstractC54000QlN2 = qs4A042.A03;
                                                                    if (!(abstractC54000QlN2 instanceof PM8)) {
                                                                    }
                                                                } else {
                                                                    z = false;
                                                                    abstractC54000QlN = qs4A042.A03;
                                                                    if (!(abstractC54000QlN instanceof PM8)) {
                                                                        PMD pmd = ((PM9) abstractC54000QlN).A00;
                                                                        if ((pmd instanceof PMB) && ((PMB) pmd).A03 && !zA1N && !z) {
                                                                            HashMap mapA062 = A06();
                                                                            AbstractC93734aB.A1U("predictive_counter_far_enough", mapA062, zA1U);
                                                                            AbstractC93734aB.A1U("manifest_fresh_enough", mapA062, z9);
                                                                            AbstractC93734aB.A1U("segment_close_enough", mapA062, z10);
                                                                            AbstractC93734aB.A1U("segment_duration_small_enough", mapA062, z11);
                                                                            mapA062.put("freshness", Long.valueOf(jCurrentTimeMillis - this.A0E));
                                                                            mapA062.put("cache_start", Boolean.valueOf(this.A0l));
                                                                            this.A0Q.BfW("prediction_restricted", "DefaultDashChunkSource", mapA062);
                                                                            if (c7zd2.A0n && (c54135Qpy = this.A0a) != null) {
                                                                                c54135Qpy.A01("prediction_restriction");
                                                                            }
                                                                        }
                                                                    }
                                                                    abstractC54000QlN2 = qs4A042.A03;
                                                                    if (!(abstractC54000QlN2 instanceof PM8)) {
                                                                        return;
                                                                    }
                                                                    PMD pmd2 = ((PM9) abstractC54000QlN2).A00;
                                                                    if (!(pmd2 instanceof PMB) || !((PMB) pmd2).A03 || zA1N || !z) {
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    jA07 = jBCf;
                                                    jBCf = jA012;
                                                }
                                                if (zA1N && InterfaceC56096Rvl.A00(qs4A042, jA07) >= j10) {
                                                    qh4.A01 = true;
                                                    return;
                                                }
                                                int iMin = (int) ((jBCf - jA07) + 1);
                                                C7ZD c7zd3 = this.A0R;
                                                int iA00 = (!c7zd3.A0r || (c115755cT = this.A0V) == null) ? this.A03 : C115755cT.A00(c115755cT) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                if (iA00 <= 0) {
                                                    iMin = Math.min(this.A04, iMin);
                                                }
                                                if (abstractC51459Otg != null) {
                                                    j5 = -9223372036854775807L;
                                                }
                                                AbstractC54000QlN abstractC54000QlN6 = qs4A042.A03;
                                                if (!(abstractC54000QlN6 instanceof PM8)) {
                                                    PMD pmd3 = ((PM9) abstractC54000QlN6).A00;
                                                    if ((pmd3 instanceof PMB) && ((PMB) pmd3).A03 && jA012 < jBCf) {
                                                        z2 = true;
                                                        this.A00++;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    C52691Prj c52691Prj = this.A0Y;
                                                    this.A0k = c52691Prj.A04 && (!c52691Prj.A05 || z2);
                                                    QS4[] qs4Arr2 = this.A0p;
                                                    InterfaceC56106Rw6 interfaceC56106Rw62 = this.A0H;
                                                    int i16 = this.A07;
                                                    InterfaceC132646Lr interfaceC132646Lr5 = this.A0L;
                                                    C132756Mc c132756McBCn3 = interfaceC132646Lr5.BCn();
                                                    int iBCv2 = interfaceC132646Lr5.BCv();
                                                    Object objBCu2 = interfaceC132646Lr5.BCu();
                                                    long j11 = iA00;
                                                    boolean zA1U2 = AnonymousClass001.A1U(pairCreate.second);
                                                    C132106Jo c132106Jo2 = this.A0T;
                                                    if (c132106Jo2 != null) {
                                                        boolean z12 = c132106Jo2.A00 ? false : true;
                                                        InterfaceC55707Rn8 interfaceC55707Rn82 = this.A0Q;
                                                        if (c7zd3.A0g) {
                                                            boolean z13 = i16 == 2;
                                                            boolean z14 = this.A0b.A0Q;
                                                            long jB6o2 = qs4A042.A02.B6o(jA07 - qs4A042.A01);
                                                            long jLongValue2 = number != null ? number.longValue() : -1L;
                                                            C6NL c6nl5 = this.A0b;
                                                            C52538Pp7 c52538Pp7 = this.A0U;
                                                            String str5 = c52538Pp7.A00;
                                                            boolean z15 = this.A0k;
                                                            C132136Jr c132136Jr = this.A0S;
                                                            C52482Po7 c52482Po7 = this.A0X;
                                                            boolean z16 = c52538Pp7.A02;
                                                            long j12 = c6nl5.A05;
                                                            C115825ca c115825ca = this.A0P;
                                                            AbstractC54000QlN abstractC54000QlN7 = qs4A042.A03;
                                                            long j13 = jA07 - jA012;
                                                            long j14 = -j13;
                                                            if (z2) {
                                                                try {
                                                                    jA002 = InterfaceC56096Rvl.A00(qs4A042, jA012) + (j13 * qs4A042.A02(jA012));
                                                                } catch (C52127Pcb unused) {
                                                                    jA002 = InterfaceC56096Rvl.A00(qs4A042, jA012);
                                                                }
                                                            } else {
                                                                jA002 = InterfaceC56096Rvl.A00(qs4A042, jA07);
                                                            }
                                                            if (z2) {
                                                                try {
                                                                    jA03 = qs4A042.A03(jA012) + (j13 * qs4A042.A02(jA012));
                                                                } catch (C52127Pcb unused2) {
                                                                    jA03 = qs4A042.A03(jA012);
                                                                }
                                                            } else {
                                                                jA03 = qs4A042.A03(jA07);
                                                            }
                                                            if (c7Si != null) {
                                                                j4 = c7Si.A02;
                                                                i = c7Si.A00;
                                                            } else {
                                                                j4 = -1;
                                                                i = -1;
                                                            }
                                                            C53607QRo c53607QRoBCg = qs4A042.A02.BCg(jA07 - qs4A042.A01);
                                                            if (interfaceC55607RlU != null) {
                                                                C53607QRo c53607QRo2 = c53607QRoBCg;
                                                                int i17 = 1;
                                                                int i18 = 1;
                                                                while (i17 < iMin && (c53607QRoBCg = c53607QRoBCg.A01(qs4A042.A02.BCg((i17 + jA07) - qs4A042.A01), qs4A042.A07.A03)) != null) {
                                                                    long jA033 = qs4A042.A03(i18 + jA07);
                                                                    if (j11 > 0 && jA033 - jA002 > j11) {
                                                                        break;
                                                                    }
                                                                    i18++;
                                                                    i17++;
                                                                    c53607QRo2 = c53607QRoBCg;
                                                                    jA03 = jA033;
                                                                }
                                                                Uri uriA00 = c53607QRo2.A00(qs4A042.A07.A03);
                                                                if (c132136Jr != null) {
                                                                    long j15 = c132136Jr.A05.get();
                                                                    if (j15 > 0 && j15 < 2000) {
                                                                        Uri.Builder builderBuildUpon = uriA00.buildUpon();
                                                                        builderBuildUpon.appendQueryParameter("chk_dur", Long.toString(j15));
                                                                        uriA00 = builderBuildUpon.build();
                                                                    }
                                                                }
                                                                long j16 = (i18 + jA07) - 1;
                                                                long j17 = qs4A042.A00;
                                                                if (j17 == -9223372036854775807L || j17 > jA03) {
                                                                    j17 = -9223372036854775807L;
                                                                }
                                                                if (qs4A042.A02.BXI() || jA0B3 == -9223372036854775807L) {
                                                                    i2 = 0;
                                                                    C132756Mc c132756Mc = abstractC54000QlN7.A03;
                                                                    String str6 = C6PB.A00(c132756Mc).A07;
                                                                    int i19 = c132756Mc.A05;
                                                                    long j18 = i19;
                                                                    int i20 = (int) (jA002 / 1000);
                                                                    long j19 = j3 / 1000;
                                                                    C6OD c6od = new C6OD(C6OF.A02, new C6OE(), str6, null, null, null, !z15 ? "fb4a-live-video" : "", str5, null, null, i20, (int) ((jA03 - jA002) / 1000), (int) j19, i16, -1, (int) jLongValue2, i, 1, -1, j18, SystemClock.elapsedRealtime(), (int) jB6o2, j14, j4, j, -1L, z5, zA1U2, z12, z2, false, false);
                                                                    Map mapEmptyMap = Collections.emptyMap();
                                                                    C53607QRo c53607QRo3 = c53607QRo2;
                                                                    long j20 = c53607QRo3.A02;
                                                                    long j21 = c53607QRo3.A01;
                                                                    strA05 = abstractC54000QlN7.A05();
                                                                    if (strA05 == null) {
                                                                        strA05 = c53607QRo2.A00(((C52825Pu4) abstractC54000QlN7.A05.get(0)).A03).toString();
                                                                    }
                                                                    AbstractC116205dI.A04(uriA00, "The uri must be set.");
                                                                    c6ob = new C6OB(uriA00, c6od, strA05, mapEmptyMap, null, 1, i2, 0L, j20, j21);
                                                                    if (z13) {
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-video-livetrace-loghits-c", ConstantsKt.CAMERA_ID_BACK);
                                                                    }
                                                                    if (c115825ca != null && !c115825ca.A02() && j12 > 0) {
                                                                        AbstractC139646gE.A01(c6ob, AbstractC93724aA.A00(1725), AbstractC10760Rg.A0W(AbstractC93724aA.A00(826), j12));
                                                                    }
                                                                    if (c52691Prj.A07 && str5 != null && !str5.isEmpty()) {
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-psid", str5);
                                                                    }
                                                                    if (z16 && c52691Prj.A06) {
                                                                        AbstractC139646gE.A01(c6ob, "x-meta-enable-ss-bwe", ConstantsKt.CAMERA_ID_BACK);
                                                                    }
                                                                    if (c52482Po7.A00 == 2) {
                                                                        C115365bj c115365bj = c52482Po7.A01;
                                                                        long j22 = c115365bj.delayFirstChunkMs;
                                                                        if (j22 > 0 && ((i3 = c115365bj.delayBytesInterval) <= 0 || jB6o2 % i3 == 0)) {
                                                                            long j23 = c115365bj.minBufferToDelayMs;
                                                                            if (j23 <= 0 || j19 >= j23) {
                                                                                AbstractC139646gE.A01(c6ob, "x-fb-delay-initial-response", Long.toString(j22));
                                                                            }
                                                                        }
                                                                    }
                                                                    if (c52691Prj.A03) {
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-dynamic-client-wallclock-ms", String.valueOf(System.currentTimeMillis()));
                                                                    }
                                                                    if (c52691Prj.A02) {
                                                                        if (str6 != null) {
                                                                            AbstractC139646gE.A01(c6ob, AbstractC93724aA.A00(499), str6);
                                                                        }
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-bitrate", Integer.toString(i19));
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-player-ts", Long.toString(System.currentTimeMillis()));
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-segment-start", Integer.toString(i20));
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-segment-end", Integer.toString((int) (jA03 / 1000)));
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-track-type", Integer.toString(i16));
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-buffered-duration", Integer.toString(((int) j3) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-is-live", Boolean.toString(z14));
                                                                        if (c7Si != null) {
                                                                            AbstractC139646gE.A01(c6ob, "x-fb-abr-bwe", c7Si.A03);
                                                                            AbstractC139646gE.A01(c6ob, "x-fb-abr-constraint-reason", c7Si.A05);
                                                                            AbstractC139646gE.A01(c6ob, "x-fb-abr-decision-reason", c7Si.A06);
                                                                            AbstractC139646gE.A01(c6ob, "x-fb-abr-constraint", Integer.toString(c7Si.A01));
                                                                            AbstractC139646gE.A01(c6ob, "x-fb-abr-origin", c7Si.A07);
                                                                            String str7 = c7Si.A04;
                                                                            if (str7 != null && !str7.isEmpty()) {
                                                                                AbstractC139646gE.A01(c6ob, "x-fb-abr-goodput", str7);
                                                                            }
                                                                            Map map = c7Si.A08;
                                                                            if (map != null) {
                                                                                Iterator itA122 = AnonymousClass001.A12(map);
                                                                                while (itA122.hasNext()) {
                                                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA122);
                                                                                    AbstractC139646gE.A01(c6ob, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                                                                }
                                                                            }
                                                                        }
                                                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                        sbA0k.append("[");
                                                                        for (QS4 qs44 : qs4Arr2) {
                                                                            sbA0k.append(qs44.A03.A03.A05);
                                                                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                                        }
                                                                        sbA0k.append("]");
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-abr-bitrates", sbA0k.toString());
                                                                    }
                                                                    C115365bj c115365bj2 = c52691Prj.A00;
                                                                    str = c115365bj2.tasosBweReqHeadersToSend;
                                                                    if (!str.isEmpty()) {
                                                                        AbstractC139646gE.A01(c6ob, str, ConstantsKt.CAMERA_ID_BACK);
                                                                    }
                                                                    itA12 = AnonymousClass001.A12(c115365bj2.tasosMiscHeadersMap);
                                                                    while (itA12.hasNext()) {
                                                                        Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                                                                        AbstractC139646gE.A01(c6ob, AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
                                                                    }
                                                                    long j24 = -abstractC54000QlN7.A01;
                                                                    if (AbstractC116625dy.A02(EnumC116615dx.A0Y)) {
                                                                        C51457Ote c51457Ote2 = new C51457Ote(c132756McBCn3, interfaceC56106Rw62, c6ob, objBCu2, 1, iBCv2, jA002, jA03);
                                                                        AbstractC116205dI.A01(c132756McBCn3);
                                                                        ((AbstractC51459Otg) c51457Ote2).A00 = jA07;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        ((AbstractC51458Otf) c51457Ote2).A01 = j5;
                                                                        ((AbstractC51458Otf) c51457Ote2).A00 = j17;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c51457Ote2.A07 = false;
                                                                        c51457Ote2.A00 = i18;
                                                                        c51457Ote2.A02 = j24;
                                                                        c51457Ote2.A04 = interfaceC55607RlU;
                                                                        c51457Ote2.A05 = interfaceC55707Rn82;
                                                                        c51457Ote2.A03 = interfaceC56106Rw62;
                                                                        c51457Ote = c51457Ote2;
                                                                    } else {
                                                                        C51456Otd c51456Otd = new C51456Otd(c132756McBCn3, interfaceC56106Rw62, c6ob, objBCu2, 1, iBCv2, jA002, jA03);
                                                                        AbstractC116205dI.A01(c132756McBCn3);
                                                                        ((AbstractC51459Otg) c51456Otd).A00 = jA07;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        ((AbstractC51458Otf) c51456Otd).A01 = j5;
                                                                        ((AbstractC51458Otf) c51456Otd).A00 = j17;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        ((C51457Ote) c51456Otd).A07 = false;
                                                                        ((C51457Ote) c51456Otd).A00 = i18;
                                                                        ((C51457Ote) c51456Otd).A02 = j24;
                                                                        ((C51457Ote) c51456Otd).A04 = interfaceC55607RlU;
                                                                        ((C51457Ote) c51456Otd).A05 = interfaceC55707Rn82;
                                                                        ((C51457Ote) c51456Otd).A03 = interfaceC56106Rw62;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c51456Otd.A01 = interfaceC55707Rn82;
                                                                        c51456Otd.A00 = interfaceC56106Rw62;
                                                                        c51457Ote = c51456Otd;
                                                                    }
                                                                } else {
                                                                    i2 = 8;
                                                                    if (qs4A042.A03(j16) <= jA0B3) {
                                                                    }
                                                                    C132756Mc c132756Mc2 = abstractC54000QlN7.A03;
                                                                    String str62 = C6PB.A00(c132756Mc2).A07;
                                                                    int i192 = c132756Mc2.A05;
                                                                    long j182 = i192;
                                                                    int i202 = (int) (jA002 / 1000);
                                                                    long j192 = j3 / 1000;
                                                                    C6OD c6od2 = new C6OD(C6OF.A02, new C6OE(), str62, null, null, null, !z15 ? "fb4a-live-video" : "", str5, null, null, i202, (int) ((jA03 - jA002) / 1000), (int) j192, i16, -1, (int) jLongValue2, i, 1, -1, j182, SystemClock.elapsedRealtime(), (int) jB6o2, j14, j4, j, -1L, z5, zA1U2, z12, z2, false, false);
                                                                    Map mapEmptyMap2 = Collections.emptyMap();
                                                                    C53607QRo c53607QRo32 = c53607QRo2;
                                                                    long j202 = c53607QRo32.A02;
                                                                    long j212 = c53607QRo32.A01;
                                                                    strA05 = abstractC54000QlN7.A05();
                                                                    if (strA05 == null) {
                                                                    }
                                                                    AbstractC116205dI.A04(uriA00, "The uri must be set.");
                                                                    c6ob = new C6OB(uriA00, c6od2, strA05, mapEmptyMap2, null, 1, i2, 0L, j202, j212);
                                                                    if (z13) {
                                                                    }
                                                                    if (c115825ca != null) {
                                                                        AbstractC139646gE.A01(c6ob, AbstractC93724aA.A00(1725), AbstractC10760Rg.A0W(AbstractC93724aA.A00(826), j12));
                                                                    }
                                                                    if (c52691Prj.A07) {
                                                                        AbstractC139646gE.A01(c6ob, "x-fb-psid", str5);
                                                                    }
                                                                    if (z16) {
                                                                        AbstractC139646gE.A01(c6ob, "x-meta-enable-ss-bwe", ConstantsKt.CAMERA_ID_BACK);
                                                                    }
                                                                    if (c52482Po7.A00 == 2) {
                                                                    }
                                                                    if (c52691Prj.A03) {
                                                                    }
                                                                    if (c52691Prj.A02) {
                                                                    }
                                                                    C115365bj c115365bj22 = c52691Prj.A00;
                                                                    str = c115365bj22.tasosBweReqHeadersToSend;
                                                                    if (!str.isEmpty()) {
                                                                    }
                                                                    itA12 = AnonymousClass001.A12(c115365bj22.tasosMiscHeadersMap);
                                                                    while (itA12.hasNext()) {
                                                                    }
                                                                    long j242 = -abstractC54000QlN7.A01;
                                                                    if (AbstractC116625dy.A02(EnumC116615dx.A0Y)) {
                                                                    }
                                                                }
                                                            } else if (qs4A042.A02.BXI() || jA0B3 == -9223372036854775807L) {
                                                                i4 = 0;
                                                                C51455Otc c51455Otc = new C51455Otc(c132756McBCn3, interfaceC56106Rw62, A00(c53607QRoBCg, abstractC54000QlN7, new C6OD(C6OF.A02, new C6OE(), C6PB.A00(abstractC54000QlN7.A03).A07, null, null, null, "", "", null, null, (int) (jA002 / 1000), (int) ((jA03 - jA002) / 1000), (int) (j3 / 1000), i16, -1, (int) jLongValue2, i, 1, -1, r1.A05, SystemClock.elapsedRealtime(), (int) jB6o2, j14, j4, j, -1L, z5, zA1U2, z12, z2, false, false), qs4A042.A07.A03, i4), objBCu2, 1, iBCv2, jA002, jA03);
                                                                AbstractC116205dI.A01(c132756McBCn3);
                                                                ((AbstractC51459Otg) c51455Otc).A00 = jA07;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                ((AbstractC51458Otf) c51455Otc).A01 = -9223372036854775807L;
                                                                ((AbstractC51458Otf) c51455Otc).A00 = -9223372036854775807L;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c51455Otc.A00 = i16;
                                                                c51455Otc.A01 = c132756McBCn3;
                                                                c51457Ote = c51455Otc;
                                                            } else {
                                                                i4 = 8;
                                                                if (qs4A042.A03(jA07) <= jA0B3) {
                                                                }
                                                                C51455Otc c51455Otc2 = new C51455Otc(c132756McBCn3, interfaceC56106Rw62, A00(c53607QRoBCg, abstractC54000QlN7, new C6OD(C6OF.A02, new C6OE(), C6PB.A00(abstractC54000QlN7.A03).A07, null, null, null, "", "", null, null, (int) (jA002 / 1000), (int) ((jA03 - jA002) / 1000), (int) (j3 / 1000), i16, -1, (int) jLongValue2, i, 1, -1, r1.A05, SystemClock.elapsedRealtime(), (int) jB6o2, j14, j4, j, -1L, z5, zA1U2, z12, z2, false, false), qs4A042.A07.A03, i4), objBCu2, 1, iBCv2, jA002, jA03);
                                                                AbstractC116205dI.A01(c132756McBCn3);
                                                                ((AbstractC51459Otg) c51455Otc2).A00 = jA07;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                ((AbstractC51458Otf) c51455Otc2).A01 = -9223372036854775807L;
                                                                ((AbstractC51458Otf) c51455Otc2).A00 = -9223372036854775807L;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c51455Otc2.A00 = i16;
                                                                c51455Otc2.A01 = c132756McBCn3;
                                                                c51457Ote = c51455Otc2;
                                                            }
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            qh4.A00 = c51457Ote;
                                                            boolean z17 = jA07 == jBCf || (this.A0m && jA07 == jBCf - 1);
                                                            if (this.A0b.A0Q) {
                                                                if (z17 && c7zd3.A0m && (c54135Qpy2 = this.A0a) != null) {
                                                                    c54135Qpy2.A01("refresh_after_init");
                                                                }
                                                            } else if (z17) {
                                                                this.A0K = c51457Ote;
                                                            }
                                                            z3 = false;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            this.A0h = z3;
                            return;
                        }
                        jA00 = Math.max(jAou2, Math.min(qs4A042.A04(j5), jA012));
                        if (this.A0R.A0H.enableStartFromCache) {
                            long jA034 = A03(qs4A042, jA00);
                            this.A0D = jA00;
                            this.A0C = jA034;
                            if (jA034 > jA00) {
                                this.A0l = true;
                                jA00 = jA034;
                            }
                        }
                        C132106Jo c132106Jo3 = this.A0T;
                        if (c132106Jo3 == null || !c132106Jo3.A00) {
                            pairCreate = Pair.create(Long.valueOf(jA00), false);
                            jA07 = AnonymousClass001.A07(pairCreate.first);
                            if (abstractC51459Otg == null) {
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                mapA0w2.put("segment_num", Long.valueOf(this.A0D));
                                mapA0w2.put("cached_segment_num", Long.valueOf(this.A0C));
                                this.A0Q.BfW("start_segment_choice", "DefaultDashChunkSourceUpgraded", mapA0w2);
                            }
                            if (this.A0l) {
                                c54135Qpy3.A01("cache_start");
                            }
                            if (jA07 == -1) {
                            }
                        } else {
                            C7ZD c7zd4 = this.A0R;
                            if (!c7zd4.A0l || this.A0b.A0Q) {
                                if (c7zd4.A02 > 0 && (i5 = c7zd4.A03) > 0) {
                                    long jA035 = qs4A042.A03(jA012) - (r10 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                    long jMax2 = Math.max(jAou2, Math.min(qs4A042.A04(jA035 - (i5 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)), jA012));
                                    if (jA00 < jMax2) {
                                        jA00 = Math.max(jMax2, Math.min(qs4A042.A04(jA035), jA012));
                                    }
                                } else if (this.A0b.A0R) {
                                    long j25 = jA012 - 10;
                                    if (jA00 < j25) {
                                        jA00 = j25;
                                        zA1S = AnonymousClass001.A1S(qh4);
                                    }
                                }
                                pairCreate = Pair.create(Long.valueOf(jA00), Boolean.valueOf(zA1S));
                            }
                            jA07 = AnonymousClass001.A07(pairCreate.first);
                            if (abstractC51459Otg == null) {
                            }
                            if (this.A0l) {
                            }
                            if (jA07 == -1) {
                            }
                        }
                        this.A0h = z3;
                        return;
                    }
                }
            } else {
                zA1N = !this.A0b.A0Q;
            }
            qh4.A01 = zA1N;
        }
    }
}
