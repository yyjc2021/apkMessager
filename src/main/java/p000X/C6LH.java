package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.media3.common.Timeline;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6LH */
/* loaded from: classes4.dex */
public final class C6LH implements InterfaceC55609RlW {
    public C116065d4 A00;
    public C116065d4 A01;
    public C132176Jv A02;
    public HeroPlayerSetting A03;
    public Map A04;

    @Override // p000X.InterfaceC55609RlW
    public final InterfaceC132646Lr[] AM3(Timeline timeline, C132726Lz c132726Lz, C5Jz c5Jz, C133456Ow[] c133456OwArr) {
        InterfaceC132646Lr c51461Oti;
        String str;
        int length = c133456OwArr.length;
        InterfaceC132646Lr[] interfaceC132646LrArr = new InterfaceC132646Lr[length];
        for (int i = 0; i < length; i++) {
            C133456Ow c133456Ow = c133456OwArr[i];
            if (c133456Ow != null && c133456Ow.A01.length != 0) {
                int i2 = c133456Ow.A00.A02;
                if (3 == i2 || !(c133456Ow.A01.length != 1 || 1 == i2 || 2 == i2)) {
                    c51461Oti = new C51461Oti(c133456Ow.A00, c133456Ow.A01[0]);
                } else {
                    final C6M3 c6m3 = c133456Ow.A00;
                    final int[] iArr = c133456Ow.A01;
                    final C116065d4 c116065d4 = this.A00;
                    if (c116065d4 == null || (str = c6m3.A04[0].A0X) == null || !str.startsWith("audio")) {
                        c116065d4 = this.A01;
                    }
                    final HeroPlayerSetting heroPlayerSetting = this.A03;
                    final C132176Jv c132176Jv = this.A02;
                    c51461Oti = new AbstractC51051OjD(c6m3, c116065d4, c132176Jv, heroPlayerSetting, iArr) { // from class: X.6Oz
                        public int A01;
                        public int A02;
                        public C7Ya A03;
                        public C116065d4 A04;
                        public C7Si A05;
                        public C132176Jv A06;
                        public final HeroPlayerSetting A0A;
                        public float A00 = 1.0f;
                        public boolean A09 = false;
                        public boolean A08 = false;
                        public boolean A07 = false;

                        {
                            this.A04 = c116065d4;
                            this.A0A = heroPlayerSetting;
                            this.A06 = c132176Jv;
                        }

                        @Override // p000X.InterfaceC132646Lr
                        public int BCo() {
                            return this.A01;
                        }

                        @Override // p000X.InterfaceC132646Lr
                        public Object BCu() {
                            return this.A05;
                        }

                        @Override // p000X.InterfaceC132646Lr
                        public int BCv() {
                            return this.A02;
                        }

                        @Override // p000X.AbstractC51051OjD, p000X.InterfaceC55708Rn9
                        public void Bly(QGV qgv) {
                            if (this.A07) {
                                this.A07 = false;
                                boolean z = this.A09;
                                PLy pLy = qgv.A00;
                                C7ZD c7zd = pLy.A0R;
                                boolean z2 = c7zd.A0c;
                                if (z) {
                                    if (z2) {
                                        InterfaceC56106Rw6 interfaceC56106Rw6 = pLy.A0H;
                                        if (interfaceC56106Rw6 instanceof C133116Nm) {
                                            InterfaceC56106Rw6 interfaceC56106Rw62 = ((C133116Nm) interfaceC56106Rw6).A02;
                                            if (interfaceC56106Rw62 instanceof InterfaceC165167nT) {
                                                ((InterfaceC165167nT) interfaceC56106Rw62).D69();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (z2) {
                                    InterfaceC56106Rw6 interfaceC56106Rw63 = pLy.A0H;
                                    if (interfaceC56106Rw63 instanceof C133116Nm) {
                                        InterfaceC56106Rw6 interfaceC56106Rw64 = ((C133116Nm) interfaceC56106Rw63).A02;
                                        if (interfaceC56106Rw64 instanceof InterfaceC165167nT) {
                                            ((InterfaceC165167nT) interfaceC56106Rw64).D68();
                                        }
                                    }
                                }
                                if (c7zd.A0o) {
                                    pLy.A06 = Math.min(pLy.A06, 2);
                                }
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
                        @Override // p000X.AbstractC51051OjD, p000X.InterfaceC132646Lr
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void CKN(boolean z) {
                            boolean z2;
                            if (!this.A08) {
                                z2 = this.A09 != z;
                            }
                            this.A08 = z2;
                            this.A07 = true;
                            this.A09 = z;
                        }

                        @Override // p000X.AbstractC51051OjD, p000X.InterfaceC132646Lr
                        public void CKl(float f) {
                            this.A00 = f;
                        }

                        @Override // p000X.AbstractC51051OjD, p000X.InterfaceC132646Lr
                        public boolean D7T(R0D r0d, List list, long j) {
                            if (!this.A08) {
                                return false;
                            }
                            this.A08 = false;
                            return !this.A09;
                        }

                        @Override // p000X.InterfaceC132646Lr
                        public void DJ3(List list, InterfaceC56080RvV[] interfaceC56080RvVArr, long j, long j2, long j3) {
                        }

                        /* JADX WARN: Removed duplicated region for block: B:110:0x0205  */
                        /* JADX WARN: Removed duplicated region for block: B:124:0x0246  */
                        /* JADX WARN: Removed duplicated region for block: B:148:0x029a  */
                        /* JADX WARN: Removed duplicated region for block: B:208:0x03c4  */
                        /* JADX WARN: Removed duplicated region for block: B:211:0x03ce A[Catch: all -> 0x0624, TryCatch #0 {all -> 0x0624, blocks: (B:178:0x0347, B:180:0x035b, B:182:0x0363, B:185:0x036d, B:187:0x0373, B:259:0x0606, B:188:0x037f, B:190:0x0389, B:192:0x038d, B:194:0x0395, B:196:0x039b, B:197:0x03a7, B:202:0x03b2, B:204:0x03b6, B:206:0x03bc, B:209:0x03c6, B:211:0x03ce, B:218:0x03e5, B:222:0x0431, B:227:0x046f, B:229:0x048e, B:232:0x0497, B:234:0x04e4, B:252:0x054e, B:254:0x05c8, B:255:0x05ea, B:257:0x05f2, B:253:0x05ad, B:236:0x04e8, B:238:0x04ec, B:248:0x0542, B:264:0x060e, B:265:0x0614, B:217:0x03df, B:258:0x05fc, B:266:0x0615, B:239:0x04f4, B:241:0x0527, B:245:0x0533, B:247:0x0536, B:261:0x060b, B:262:0x060c), top: B:564:0x0347, inners: #2, #9 }] */
                        /* JADX WARN: Removed duplicated region for block: B:212:0x03d5  */
                        /* JADX WARN: Removed duplicated region for block: B:258:0x05fc A[Catch: all -> 0x0624, TryCatch #0 {all -> 0x0624, blocks: (B:178:0x0347, B:180:0x035b, B:182:0x0363, B:185:0x036d, B:187:0x0373, B:259:0x0606, B:188:0x037f, B:190:0x0389, B:192:0x038d, B:194:0x0395, B:196:0x039b, B:197:0x03a7, B:202:0x03b2, B:204:0x03b6, B:206:0x03bc, B:209:0x03c6, B:211:0x03ce, B:218:0x03e5, B:222:0x0431, B:227:0x046f, B:229:0x048e, B:232:0x0497, B:234:0x04e4, B:252:0x054e, B:254:0x05c8, B:255:0x05ea, B:257:0x05f2, B:253:0x05ad, B:236:0x04e8, B:238:0x04ec, B:248:0x0542, B:264:0x060e, B:265:0x0614, B:217:0x03df, B:258:0x05fc, B:266:0x0615, B:239:0x04f4, B:241:0x0527, B:245:0x0533, B:247:0x0536, B:261:0x060b, B:262:0x060c), top: B:564:0x0347, inners: #2, #9 }] */
                        /* JADX WARN: Removed duplicated region for block: B:303:0x06c9  */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
                        /* JADX WARN: Removed duplicated region for block: B:375:0x0822  */
                        /* JADX WARN: Removed duplicated region for block: B:378:0x082f  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
                        /* JADX WARN: Removed duplicated region for block: B:453:0x09cc  */
                        /* JADX WARN: Removed duplicated region for block: B:488:0x0a60  */
                        /* JADX WARN: Removed duplicated region for block: B:577:0x0a61 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        @Override // p000X.InterfaceC56113RwD
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void DJ4(InterfaceC55852Rr4 interfaceC55852Rr4, List list, InterfaceC56080RvV[] interfaceC56080RvVArr, long j, long j2, long j3) {
                            long jA08;
                            C132756Mc c132756Mc;
                            int i3;
                            int i4;
                            String str2;
                            String str3;
                            boolean z;
                            boolean z2;
                            InterfaceC164177li r4a;
                            C132756Mc c132756Mc2;
                            QS4 qs4;
                            QS4 qs42;
                            C53607QRo c53607QRoBCg;
                            C132756Mc c132756Mc3;
                            C116015cw c116015cw;
                            String str4;
                            PdV pdV;
                            C7Z7 c7z7;
                            boolean z3;
                            Float f;
                            int iMin;
                            long j4;
                            int i5;
                            C7Z7 c7z72;
                            String str5;
                            PdV pdV2;
                            boolean z4;
                            InterfaceC56106Rw6 interfaceC56106Rw6;
                            C53713QYu c53713QYu;
                            AbstractC54000QlN abstractC54000QlN;
                            AbstractC54000QlN abstractC54000QlN2;
                            C53607QRo c53607QRo;
                            C58428TEz c58428TEz;
                            QS4 qs43;
                            long jA02;
                            QS4 qs44;
                            boolean z5;
                            boolean z6;
                            AbstractC51459Otg abstractC51459Otg = list.isEmpty() ? null : (AbstractC51459Otg) list.get(list.size() - 1);
                            RDO rdo = (RDO) interfaceC55852Rr4;
                            long j5 = rdo.A0A;
                            int i6 = super.A01;
                            C132756Mc[] c132756McArr = new C132756Mc[i6];
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            C6NL c6nl = rdo.A0b;
                            if (c6nl != null && c6nl.A0Q && i6 > 0) {
                                C132756Mc[] c132756McArrA00 = AbstractC157577aG.A00(rdo.A05());
                                int i7 = 0;
                                while (true) {
                                    C132756Mc[] c132756McArr2 = super.A05;
                                    if (i7 >= c132756McArr2.length) {
                                        break;
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < c132756McArrA00.length) {
                                            String str6 = c132756McArr2[i7].A0Y;
                                            C132756Mc c132756Mc4 = c132756McArrA00[i8];
                                            if (str6.equalsIgnoreCase(c132756Mc4.A0Y)) {
                                                C133136No c133136No = new C133136No(c132756McArr2[i7]);
                                                int i9 = c132756Mc4.A05;
                                                c133136No.A03 = i9;
                                                c133136No.A0G = i9;
                                                c132756McArr2[i7] = new C132756Mc(c133136No);
                                                break;
                                            }
                                            i8++;
                                        }
                                    }
                                    i7++;
                                }
                            }
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            HeroPlayerSetting heroPlayerSetting2 = this.A0A;
                            if (!TextUtils.isEmpty(heroPlayerSetting2.gen.smart_player_quality_capping_json)) {
                                String str7 = heroPlayerSetting2.gen.smart_player_quality_capping_json;
                                EnumC116775eD enumC116775eD = EnumC116775eD.A0N;
                                C24750yX.A0G(str7, 0);
                                int iA02 = AbstractC116675e3.A02(enumC116775eD, str7, "none", true);
                                if (iA02 > 0) {
                                    for (int i10 = 0; i10 < i6; i10++) {
                                        if (super.A05[i10].A0Q >= iA02) {
                                            ASR(i10, heroPlayerSetting2.gen.smart_player_quality_capping_duration_ms);
                                        }
                                    }
                                }
                            }
                            int i11 = 0;
                            for (int i12 = 0; i12 < i6; i12++) {
                                C132756Mc c132756Mc5 = super.A05[i12];
                                c132756McArr[i12] = c132756Mc5;
                                if (Bc4(i12, jElapsedRealtime)) {
                                    z5 = heroPlayerSetting2.enableBlockListingResource;
                                }
                                if (heroPlayerSetting2.respectDroppedQualityFlag) {
                                    z6 = C6PB.A00(c132756Mc5).A0H;
                                }
                                if (!z5 && !z6) {
                                    arrayListA0t.add(c132756Mc5);
                                }
                            }
                            C132756Mc[] c132756McArr3 = (C132756Mc[]) arrayListA0t.toArray(new C132756Mc[0]);
                            Map map = rdo.A0f;
                            HashMap map2 = new HashMap(i6);
                            long jConvert = -1;
                            long j6 = -1;
                            for (int i13 = 0; i13 < i6; i13++) {
                                C132756Mc c132756Mc6 = super.A05[i13];
                                if (map != null && (qs44 = (QS4) map.get(c132756Mc6.A0Y)) != null && qs44.A02 != null) {
                                    long jA022 = rdo.A02(abstractC51459Otg, qs44, j5);
                                    long jA00 = qs44.A00();
                                    if ((jA00 == -1 || jA022 <= jA00) && qs44.A05(j) && jA022 != -1) {
                                        try {
                                            long jA023 = qs44.A02(jA022);
                                            if (jConvert < 0 && jA023 > 0) {
                                                jConvert = jA023;
                                            }
                                            long jBJk = qs44.A02.BJk(jA022 - qs44.A01);
                                            if (j6 < 0 && jBJk >= 0) {
                                                j6 = jBJk;
                                            }
                                            if (j6 >= 0 && jConvert > 0) {
                                                break;
                                            }
                                        } catch (C52127Pcb | IndexOutOfBoundsException unused) {
                                            continue;
                                        }
                                    }
                                }
                            }
                            if (jConvert < 0) {
                                jConvert = TimeUnit.MICROSECONDS.convert(2L, TimeUnit.SECONDS);
                            }
                            for (int i14 = 0; i14 < i6; i14++) {
                                C132756Mc c132756Mc7 = super.A05[i14];
                                if (map == null || (qs43 = (QS4) map.get(c132756Mc7.A0Y)) == null || qs43.A02 == null) {
                                    c58428TEz = new C58428TEz(-1L, j6, jConvert, c132756Mc7.A05);
                                } else {
                                    long jA024 = rdo.A02(abstractC51459Otg, qs43, j5);
                                    long jA002 = qs43.A00();
                                    if ((jA002 == -1 || jA024 <= jA002) && qs43.A05(j)) {
                                        try {
                                            jA02 = qs43.A02(jA024);
                                        } catch (C52127Pcb unused2) {
                                        }
                                        if (jA02 <= 0) {
                                            jA02 = jConvert;
                                        }
                                        long jBJk2 = qs43.A02.BJk(jA024 - qs43.A01);
                                        if (jBJk2 < 0) {
                                            jBJk2 = j6;
                                        }
                                        long j7 = c132756Mc7.A05;
                                        long jAow = qs43.A02.Aow() + qs43.A01;
                                        long jA003 = qs43.A00();
                                        long jBJk3 = -1;
                                        long jA025 = -1;
                                        C53607QRo c53607QRoBCg2 = null;
                                        if (jA024 >= jAow && jA024 < jA003) {
                                            try {
                                                jBJk3 = qs43.A02.BJk(jA024 - qs43.A01);
                                                jA025 = qs43.A02(jA024);
                                                c53607QRoBCg2 = qs43.A02.BCg(jA024 - qs43.A01);
                                            } catch (C52127Pcb | IndexOutOfBoundsException e) {
                                                Log.w("HeroAdaptiveTrackSelection", e.getMessage(), e);
                                            }
                                            if (jA025 > 0) {
                                                jA02 = jA025;
                                            }
                                        }
                                        if (jBJk3 >= 0) {
                                            jBJk2 = jBJk3;
                                        }
                                        if (c53607QRoBCg2 != null) {
                                            long j8 = c53607QRoBCg2.A01;
                                            if (j8 <= 0) {
                                                j8 = -1;
                                            }
                                            c58428TEz = new C58428TEz(j8, jBJk2, jA02, j7);
                                        }
                                    }
                                }
                                map2.put(c132756Mc7.A0Y, c58428TEz);
                            }
                            if (Bc4(this.A01, jElapsedRealtime) && heroPlayerSetting2.enableBlockListingResource) {
                                this.A03 = null;
                            }
                            if (!heroPlayerSetting2.skipEvaluateIflastChunkWasInitialization || this.A03 == null || !rdo.A0h || abstractC51459Otg != null) {
                                C7Ya c7Ya = this.A03;
                                C7Ya c7Ya2 = c7Ya;
                                if (c7Ya == null) {
                                    c7Ya2 = new C7Ya();
                                    this.A03 = c7Ya2;
                                }
                                C116065d4 c116065d42 = this.A04;
                                float f2 = this.A00;
                                C132176Jv c132176Jv2 = this.A06;
                                EnumC115515by enumC115515by = c132176Jv2 != null ? c132176Jv2.A06 : EnumC115515by.A06;
                                C115825ca c115825ca = c116065d42.A0H;
                                boolean z7 = true;
                                if (c115825ca != null) {
                                    boolean z8 = c115825ca.A02;
                                    boolean zA02 = C6PJ.A02(c132756McArr3[0]);
                                    C116065d4.A01(c116065d42, c132756McArr3, z8);
                                    C132756Mc c132756Mc8 = c132756McArr3[0];
                                    C132756Mc c132756Mc9 = c7Ya2.A00;
                                    if (c132756Mc9 != null && map2.containsKey(c132756Mc9.A0Y)) {
                                        c132756Mc8 = c7Ya2.A00;
                                    }
                                    String str8 = c132756Mc8.A0Y;
                                    long j9 = ((C58428TEz) map2.get(str8)).A01;
                                    long j10 = ((C58428TEz) map2.get(str8)).A00;
                                    C116015cw c116015cw2 = c116065d42.A06;
                                    String str9 = c116015cw2.A03;
                                    long jA07 = AbstractC93734aB.A07(j10);
                                    synchronized (C157707aU.class) {
                                        HashMap map3 = C157707aU.A01;
                                        if (map3.containsKey(str9)) {
                                            jA08 = AbstractC93734aB.A08(map3.get(str9)) + jA07;
                                        } else {
                                            if (map3.size() == 20) {
                                                Iterator it = map3.keySet().iterator();
                                                long jA082 = 2147483647L;
                                                String str10 = null;
                                                while (it.hasNext()) {
                                                    String strA0h = AnonymousClass001.A0h(it);
                                                    if (jA082 > AbstractC93734aB.A08(map3.get(strA0h))) {
                                                        jA082 = AbstractC93734aB.A08(map3.get(strA0h));
                                                        str10 = strA0h;
                                                    }
                                                }
                                                map3.remove(str10);
                                            }
                                            jA08 = jA07;
                                        }
                                        AbstractC93734aB.A1T(str9, map3, jA08);
                                        C157707aU.A00 += jA07;
                                    }
                                    C115995cu c115995cu = c116065d42.A09;
                                    if (c115995cu != null && !c115995cu.A00) {
                                        AbstractC115865ce.A01("initializeCachedInitSegments");
                                        try {
                                            String str11 = c116015cw2.A03;
                                            boolean z9 = c116065d42.A0F.abrSetting.hashUrlForUnique;
                                            boolean z10 = c116015cw2.A0E;
                                            if (!c115995cu.A00) {
                                                c115995cu.A00 = true;
                                                C116265dO c116265dO = c115995cu.A02;
                                                if (c116265dO != null) {
                                                    for (C132756Mc c132756Mc10 : c132756McArr3) {
                                                        String str12 = c132756Mc10.A0Y;
                                                        if (str12 == null) {
                                                            AbstractC103564sq.A01(0, "CachedSegmentManager", "format missing id -- skipping");
                                                        } else {
                                                            Map map4 = rdo.A0f;
                                                            QS4 qs45 = (QS4) map4.get(str12);
                                                            if (qs45 != null && qs45.A02 == null) {
                                                                QS4 qs46 = (QS4) map4.get(str12);
                                                                C53607QRo c53607QRoA01 = (qs46 == null || (c53607QRo = (abstractC54000QlN2 = qs46.A03).A04) == null) ? null : c53607QRo.A01(abstractC54000QlN2.A04(), abstractC54000QlN2.A08());
                                                                HeroPlayerSetting heroPlayerSetting3 = c115995cu.A05;
                                                                if (!heroPlayerSetting3.shouldLoadBinaryDataFromManifest || qs46 == null || (abstractC54000QlN = qs46.A03) == null || abstractC54000QlN.A07() == null) {
                                                                    z4 = false;
                                                                    QS4 qs47 = (QS4) map4.get(str12);
                                                                    String strA05 = qs47 == null ? qs47.A03.A05() : null;
                                                                    if (c53607QRoA01 != null || strA05 == null) {
                                                                        AbstractC103564sq.A01(0, "CachedSegmentManager", "format not valid -- skipping");
                                                                    } else {
                                                                        Uri uriA07 = qs46 == null ? null : AbstractC93744aC.A07(c53607QRoA01, qs46.A03);
                                                                        long j11 = c53607QRoA01.A02;
                                                                        long j12 = c53607QRoA01.A01;
                                                                        boolean z11 = z10;
                                                                        boolean z12 = heroPlayerSetting3.splitLastSegmentCachekey;
                                                                        boolean z13 = heroPlayerSetting3.skipThumbnailCacheKey;
                                                                        boolean z14 = heroPlayerSetting3.hashCacheKey;
                                                                        C115445br c115445br = heroPlayerSetting3.gen;
                                                                        String strA00 = AbstractC103564sq.A00(uriA07, strA05, str11, z9, z10, z12, z13, z14, c115445br.enable_shortern_uri_cache_key, c115445br.enable_short_cache_key, c115445br.always_consider_exokey_in_cache_key);
                                                                        InterfaceC55794Rpn interfaceC55794Rpn = c115995cu.A01;
                                                                        boolean zBVl = interfaceC55794Rpn.BVl(uriA07, strA00, str11, j11, j12);
                                                                        if (heroPlayerSetting3.checkThumbnailCache && !zBVl && z10) {
                                                                            boolean z15 = heroPlayerSetting3.splitLastSegmentCachekey;
                                                                            boolean z16 = heroPlayerSetting3.skipThumbnailCacheKey;
                                                                            boolean z17 = heroPlayerSetting3.hashCacheKey;
                                                                            C115445br c115445br2 = heroPlayerSetting3.gen;
                                                                            zBVl = interfaceC55794Rpn.BVl(uriA07, AbstractC103564sq.A00(uriA07, strA05, str11, z9, false, z15, z16, z17, c115445br2.enable_shortern_uri_cache_key, c115445br2.enable_short_cache_key, c115445br2.always_consider_exokey_in_cache_key), str11, j11, j12);
                                                                            if (zBVl) {
                                                                                z11 = false;
                                                                            }
                                                                        }
                                                                        if (z4 || zBVl) {
                                                                            EnumC115975cr enumC115975cr = c115995cu.A03;
                                                                            EnumC115985cs enumC115985cs = c115995cu.A04;
                                                                            InterfaceC165167nT interfaceC165167nTA04 = c116265dO.A04(null, null, null, EnumC132956Mw.DASH_VIDEO, new C139526g2(enumC115975cr, enumC115985cs, str11, null, null, null, false, z11), null, null, "initSeg", null, null, AnonymousClass001.A0w(), new AtomicBoolean(false), new AtomicBoolean(false), -1, 0, 0, 0, 0L, false, false, false, heroPlayerSetting3.gen.correct_sponsored_content_type_attribution ? C18O.A1W(enumC115985cs, EnumC115985cs.SPONSORED) : false, false, false, false, true);
                                                                            if ((heroPlayerSetting3.enableHttpPriorityForPrefetch || heroPlayerSetting3.enableHttpPriorityForStreaming) && heroPlayerSetting3.changePriorityForPrefetchRequestOnPlayerStart) {
                                                                                C02M.A05("CacheManager.setPlaybackPriorityForOnGoingPrefetch", -160269632);
                                                                                try {
                                                                                    HeroPlayerSetting heroPlayerSetting4 = c116265dO.A0H;
                                                                                    boolean z18 = heroPlayerSetting4.abrSetting.hashUrlForUnique;
                                                                                    boolean z19 = heroPlayerSetting4.splitLastSegmentCachekey;
                                                                                    boolean z20 = heroPlayerSetting4.skipThumbnailCacheKey;
                                                                                    boolean z21 = heroPlayerSetting4.hashCacheKey;
                                                                                    C115445br c115445br3 = heroPlayerSetting4.gen;
                                                                                    String strA002 = AbstractC103564sq.A00(uriA07, strA05, str11, z18, z10, z19, z20, z21, c115445br3.enable_shortern_uri_cache_key, c115445br3.enable_short_cache_key, c115445br3.always_consider_exokey_in_cache_key);
                                                                                    Map map5 = c116265dO.A09;
                                                                                    if (map5 != null) {
                                                                                        synchronized (map5) {
                                                                                            InterfaceC56106Rw6 interfaceC56106Rw62 = (InterfaceC56106Rw6) map5.get(strA002);
                                                                                            interfaceC56106Rw6 = interfaceC56106Rw62 instanceof InterfaceC165167nT ? interfaceC56106Rw62 : null;
                                                                                        }
                                                                                        if (interfaceC56106Rw6 != null) {
                                                                                            C24750yX.A0C(EnumC139616gB.A00.mHttpPriority);
                                                                                            ((InterfaceC165167nT) interfaceC56106Rw6).D69();
                                                                                        }
                                                                                    }
                                                                                    C02M.A00(-1481673116);
                                                                                } catch (Throwable th) {
                                                                                    C02M.A00(1683060536);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            if (qs46 != null) {
                                                                                if (z4) {
                                                                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                                                    C6OE c6oe = new C6OE();
                                                                                    AbstractC54000QlN abstractC54000QlN3 = qs46.A03;
                                                                                    String strA07 = abstractC54000QlN3.A07();
                                                                                    String strA06 = abstractC54000QlN3.A06();
                                                                                    C6OF c6of = C6OF.A02;
                                                                                    C0OO.A00(c6of);
                                                                                    C6OD c6od = new C6OD(c6of, c6oe, null, strA07, strA06, null, "", "", null, null, 0, 0, -1, 0, -1, -1, -1, -1, -1, -1L, jElapsedRealtime2, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
                                                                                    c53713QYu = new C53713QYu();
                                                                                    c53713QYu.A05 = uriA07;
                                                                                    c53713QYu.A03 = j11;
                                                                                    c53713QYu.A02 = j12;
                                                                                    c53713QYu.A07 = strA05;
                                                                                    c53713QYu.A06 = c6od;
                                                                                } else {
                                                                                    c53713QYu = new C53713QYu(new C6OB(uriA07, strA05, j11, j12));
                                                                                    c53713QYu.A06 = new C6OD();
                                                                                }
                                                                                C51460Oth c51460Oth = new C51460Oth(qs46.A03.A03, new C133116Nm(interfaceC165167nTA04, false), c53713QYu.A00(), qs46.A05, null, 0);
                                                                                try {
                                                                                    c51460Oth.Bds();
                                                                                    rdo.BuO(c51460Oth);
                                                                                } catch (EOFException | IOException | IllegalArgumentException e2) {
                                                                                    AbstractC93734aB.A1X("Failed to load initialization chunk", "Exo2DashChunkSourceAccessor", e2, new Object[0]);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    z4 = true;
                                                                    if (abstractC54000QlN.A06() == null) {
                                                                    }
                                                                    QS4 qs472 = (QS4) map4.get(str12);
                                                                    if (qs472 == null) {
                                                                    }
                                                                    if (c53607QRoA01 != null) {
                                                                        AbstractC103564sq.A01(0, "CachedSegmentManager", "format not valid -- skipping");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            AbstractC103564sq.A02("StitchAbrEvaluator", "completed loading init segments for video: %s", c116015cw2.A03);
                                        } finally {
                                            AbstractC115865ce.A00();
                                        }
                                    }
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    C116085d6 c116085d6 = c116065d42.A08;
                                    int iA04 = c116085d6.A04(null, null, c132756McArr3, -1, -1, z8);
                                    int length2 = c132756McArr3.length;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 >= length2) {
                                            c132756Mc = c132756McArr3[length2 - 1];
                                            break;
                                        }
                                        c132756Mc = c132756McArr3[i15];
                                        if (c132756Mc.A05 <= iA04) {
                                            break;
                                        } else {
                                            i15++;
                                        }
                                    }
                                    C132756Mc c132756Mc11 = c132756McArr3[0];
                                    C116085d6 c116085d62 = c116065d42.A07.A00;
                                    int iA06 = c116085d62.A06(c132756McArr3);
                                    Context context = c116085d62.A05;
                                    if (context != null) {
                                        context.getPackageName();
                                        if (AbstractC57752iI.A00(context.getPackageName(), "com.instagram.android")) {
                                            AbrContextAwareConfiguration abrContextAwareConfiguration = c116085d62.A07;
                                            if (abrContextAwareConfiguration.abrSetting.viewportAwareAbrConfig != null && (str4 = (c116015cw = c116085d62.A06).A05) != null) {
                                                PdV[] pdVArrValues = PdV.values();
                                                int length3 = pdVArrValues.length;
                                                int i16 = 0;
                                                loop8: while (true) {
                                                    if (i16 >= length3) {
                                                        pdV = PdV.A03;
                                                        break;
                                                    }
                                                    pdV = pdVArrValues[i16];
                                                    for (String str13 : pdV.playerOrigins) {
                                                        if (str13.equals(str4)) {
                                                            break loop8;
                                                        }
                                                    }
                                                    i16++;
                                                }
                                                boolean z22 = abrContextAwareConfiguration.isPrefetch;
                                                int iOrdinal = pdV.ordinal();
                                                if (z22) {
                                                    if (iOrdinal == 0) {
                                                        c7z7 = abrContextAwareConfiguration.abrSetting.viewportAwareAbrConfig;
                                                        z3 = c7z7.A06;
                                                    } else if (iOrdinal == 1) {
                                                        c7z7 = abrContextAwareConfiguration.abrSetting.viewportAwareAbrConfig;
                                                        z3 = c7z7.A05;
                                                    }
                                                    if (z3) {
                                                        if (z22) {
                                                            if (length2 != 0) {
                                                                context.getPackageName();
                                                                if (AbstractC57752iI.A00(context.getPackageName(), "com.instagram.android")) {
                                                                    Float f3 = c116015cw.A02;
                                                                    i5 = iA06;
                                                                    if (f3 != null) {
                                                                        float fFloatValue = f3.floatValue();
                                                                        if (fFloatValue > 0.0f) {
                                                                            if (fFloatValue <= i5 && (c7z72 = abrContextAwareConfiguration.abrSetting.viewportAwareAbrConfig) != null && (str5 = c116015cw.A05) != null) {
                                                                                PdV[] pdVArrValues2 = PdV.values();
                                                                                int length4 = pdVArrValues2.length;
                                                                                int i17 = 0;
                                                                                loop10: while (true) {
                                                                                    if (i17 >= length4) {
                                                                                        pdV2 = PdV.A03;
                                                                                        break;
                                                                                    }
                                                                                    pdV2 = pdVArrValues2[i17];
                                                                                    for (String str14 : pdV2.playerOrigins) {
                                                                                        if (str14.equals(str5)) {
                                                                                            break loop10;
                                                                                        }
                                                                                    }
                                                                                    i17++;
                                                                                }
                                                                                int iOrdinal2 = pdV2.ordinal();
                                                                                i5 = (int) (fFloatValue + ((r10 - fFloatValue) * (iOrdinal2 != 0 ? iOrdinal2 != 1 ? 1.0d : c7z72.A00 : c7z72.A01)));
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    i5 = iA06;
                                                                }
                                                                iMin = Math.min(iA06, AbstractC93764aE.A04(c132756McArr3, i5));
                                                                C7Z7 c7z73 = abrContextAwareConfiguration.abrSetting.viewportAwareAbrConfig;
                                                                j4 = c7z73 != null ? c7z73.A03 : 120L;
                                                                iA06 = Math.max(iMin, (int) j4);
                                                            }
                                                        } else if (length2 != 0 && (f = c116015cw.A02) != null) {
                                                            float fFloatValue2 = f.floatValue();
                                                            if (fFloatValue2 > 0.0f) {
                                                                iMin = Math.min(iA06, AbstractC93764aE.A04(c132756McArr3, fFloatValue2));
                                                                j4 = c7z7 != null ? c7z7.A02 : 240L;
                                                                iA06 = Math.max(iMin, (int) j4);
                                                            }
                                                        }
                                                    }
                                                } else if (iOrdinal != 0 && iOrdinal == 1) {
                                                    c7z7 = abrContextAwareConfiguration.abrSetting.viewportAwareAbrConfig;
                                                    z3 = c7z7.A04;
                                                    if (z3) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C132756Mc c132756Mc12 = c7Ya2.A00;
                                    C6P2 c6p2 = c116065d42.A00;
                                    if (c6p2 != null) {
                                        i3 = c6p2.A04;
                                        i4 = c6p2.A09;
                                    } else {
                                        i3 = 0;
                                        i4 = 0;
                                    }
                                    int iA042 = c116085d6.A04(c132756Mc12, arrayListA0t2, c132756McArr3, i3, i4, z8);
                                    InterfaceC1518278m interfaceC1518278m = c116065d42.A0G;
                                    C132756Mc c132756Mc13 = c7Ya2.A00;
                                    String str15 = c116015cw2.A05;
                                    if (c115825ca == null || (str2 = c115825ca.A01) == null) {
                                        str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                    }
                                    boolean zA022 = c115825ca == null ? false : c115825ca.A02();
                                    C6NL c6nl2 = rdo.A0b;
                                    interfaceC1518278m.DBp(c132756Mc13, c132756Mc11, c132756Mc, str15, str2, c6nl2.A0L, c6nl2.A0I, c6nl2.A0K, arrayListA0t2, c132756McArr3, f2, iA06, j, j2, j9, j10, zA022);
                                    if (c116065d42.A01) {
                                        interfaceC1518278m.A5E(EnumC52239Phj.A0K);
                                    }
                                    C6NL c6nl3 = rdo.A0b;
                                    long j13 = c6nl3 != null ? c6nl3.A04 : 0L;
                                    int iA00 = C116065d4.A00(c116065d42, zA02);
                                    C157217Yx c157217Yx = new C157217Yx();
                                    c157217Yx.A01 = j2;
                                    c157217Yx.A02 = j;
                                    c157217Yx.A03 = j13;
                                    c157217Yx.A04 = enumC115515by;
                                    c157217Yx.A00 = iA00;
                                    C132756Mc c132756Mc14 = c7Ya2.A00;
                                    AbrContextAwareConfiguration abrContextAwareConfiguration2 = c116065d42.A0F;
                                    if (!abrContextAwareConfiguration2.abrSetting.skipCachedAsCurrent || (c132756Mc3 = c7Ya2.A01) == null) {
                                        if (c132756Mc14 != null) {
                                        }
                                        if (c116065d42.A0N != null) {
                                            c116065d42.A04(c116065d42.A0N);
                                            c116065d42.A0N = null;
                                        }
                                        str3 = c116065d42.A0M;
                                        if (str3 == null) {
                                            for (C132756Mc c132756Mc15 : c116065d42.A0O) {
                                                if (c132756Mc15.A0Y.equals(str3)) {
                                                    r4a = new R4A(c132756Mc15, c116065d42);
                                                    break;
                                                }
                                            }
                                            synchronized (c116015cw2) {
                                                z = c116015cw2.A0A;
                                            }
                                            if (z) {
                                                r4a = c116065d42.A0A;
                                            } else {
                                                synchronized (c116015cw2) {
                                                    z2 = c116015cw2.A0F;
                                                }
                                                r4a = (z2 || c116015cw2.A0E) ? c116065d42.A0B : abrContextAwareConfiguration2.enableQoERationalGamblerAbr(zA02) ? c116065d42.A0C : c116065d42.A0E;
                                            }
                                            C6NL c6nl4 = rdo.A0b;
                                            boolean zA0A = c6nl4 == null ? false : c6nl4.A0A();
                                            C6NL c6nl5 = rdo.A0b;
                                            Pair pairA08 = c6nl5 == null ? null : c6nl5.A08();
                                            C6NL c6nl6 = rdo.A0b;
                                            String strA09 = c6nl6 == null ? null : c6nl6.A09();
                                            C6NL c6nl7 = rdo.A0b;
                                            Pair pairA05 = c6nl7 == null ? null : c6nl7.A05();
                                            C6NL c6nl8 = rdo.A0b;
                                            Pair pairA07 = c6nl8 == null ? null : c6nl8.A07();
                                            C6NL c6nl9 = rdo.A0b;
                                            Pair pairA06 = c6nl9 == null ? null : c6nl9.A06();
                                            C6NL c6nl10 = rdo.A0b;
                                            Pair pairA03 = c6nl10 == null ? null : c6nl10.A03();
                                            C6NL c6nl11 = rdo.A0b;
                                            C7Pm c7PmASE = r4a.ASE(c132756Mc14, c157217Yx, AbstractC57460Snq.A00(pairA08, pairA05, pairA07, pairA06, pairA03, c6nl11 == null ? null : c6nl11.A04(), strA09, zA0A), c132756McArr3, iA042, iA06);
                                            C132756Mc c132756Mc16 = c7PmASE.A01;
                                            c7Ya2.A01 = c132756Mc16;
                                            if (zA02) {
                                                c116065d42.A0K = c132756Mc16;
                                            } else {
                                                c116065d42.A0L = c132756Mc16;
                                            }
                                            float minMosForCachedQuality = abrContextAwareConfiguration2.getMinMosForCachedQuality();
                                            if (!r4a.D8r() && c115995cu != null && (!r4a.BYB() || z7)) {
                                                C132756Mc c132756Mc17 = c7PmASE.A01;
                                                String str16 = c116015cw2.A03;
                                                C115315be c115315be = abrContextAwareConfiguration2.abrSetting;
                                                boolean z23 = c115315be.hashUrlForUnique;
                                                float f4 = c115315be.minPartiallyCachedSpan;
                                                boolean zShouldAlwaysPlayCachedData = abrContextAwareConfiguration2.shouldAlwaysPlayCachedData();
                                                boolean zShouldUseMosAwareCachedSelection = abrContextAwareConfiguration2.shouldUseMosAwareCachedSelection();
                                                int i18 = (int) minMosForCachedQuality;
                                                int mosDiffPctForCachedQuality = abrContextAwareConfiguration2.getMosDiffPctForCachedQuality();
                                                int minBufferedDurationMsForMosAwareCache = abrContextAwareConfiguration2.getMinBufferedDurationMsForMosAwareCache();
                                                boolean z24 = c116015cw2.A0E;
                                                C157107Yb c157107Yb = new C157107Yb(c132756Mc17);
                                                for (C132756Mc c132756Mc18 : c132756McArr3) {
                                                    String str17 = c132756Mc18.A0Y;
                                                    if (str17 != null) {
                                                        Map map6 = rdo.A0f;
                                                        if (map6.get(str17) != null && (((qs4 = (QS4) map6.get(str17)) == null || qs4.A02 != null) && (qs42 = (QS4) map6.get(str17)) != null && qs42.A02 != null)) {
                                                            long jA026 = rdo.A02(abstractC51459Otg, qs42, j5);
                                                            try {
                                                                long jA004 = qs42.A00();
                                                                if ((jA004 == -1 || jA026 <= jA004) && qs42.A05(j) && (c53607QRoBCg = qs42.A02.BCg(jA026 - qs42.A01)) != null) {
                                                                    Uri uriA072 = AbstractC93744aC.A07(c53607QRoBCg, qs42.A03);
                                                                    long j14 = c53607QRoBCg.A01;
                                                                    long j15 = j14 >= 0 ? (long) (j14 * f4) : 0L;
                                                                    QS4 qs48 = (QS4) map6.get(str17);
                                                                    String strA052 = qs48 != null ? qs48.A03.A05() : null;
                                                                    long j16 = c53607QRoBCg.A02;
                                                                    HeroPlayerSetting heroPlayerSetting5 = c115995cu.A05;
                                                                    boolean z25 = heroPlayerSetting5.splitLastSegmentCachekey;
                                                                    boolean z26 = heroPlayerSetting5.skipThumbnailCacheKey;
                                                                    boolean z27 = heroPlayerSetting5.hashCacheKey;
                                                                    C115445br c115445br4 = heroPlayerSetting5.gen;
                                                                    String strA003 = AbstractC103564sq.A00(uriA072, strA052, str16, z23, z24, z25, z26, z27, c115445br4.enable_shortern_uri_cache_key, c115445br4.enable_short_cache_key, c115445br4.always_consider_exokey_in_cache_key);
                                                                    InterfaceC55794Rpn interfaceC55794Rpn2 = c115995cu.A01;
                                                                    boolean zBVl2 = interfaceC55794Rpn2.BVl(uriA072, strA003, str16, j16, j15);
                                                                    if (heroPlayerSetting5.checkThumbnailCache) {
                                                                        if (zBVl2) {
                                                                            if (zShouldAlwaysPlayCachedData || c132756Mc18.A05 >= c132756Mc17.A05 || j2 < minBufferedDurationMsForMosAwareCache * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                                                                                map6.get(str17);
                                                                                c157107Yb = new C157107Yb(c132756Mc18);
                                                                                break;
                                                                            }
                                                                            C115315be c115315be2 = heroPlayerSetting5.abrSetting;
                                                                            boolean z28 = c115315be2 == null ? false : c115315be2.usePlaybackCsvqm;
                                                                            C132756Mc c132756Mc19 = c132756Mc17;
                                                                            int i19 = iA06;
                                                                            float fA00 = MosScoreCalculation.A00(c132756Mc17, i19, z28);
                                                                            float fA002 = MosScoreCalculation.A00(c132756Mc18, i19, z28);
                                                                            if (fA002 >= i18) {
                                                                                c157107Yb = new C157107Yb(c132756Mc18);
                                                                            } else {
                                                                                if (fA00 <= fA002 + ((mosDiffPctForCachedQuality * fA002) / 100.0f)) {
                                                                                    c132756Mc19 = c132756Mc18;
                                                                                }
                                                                                c157107Yb = new C157107Yb(c132756Mc19);
                                                                            }
                                                                            boolean zEquals = c132756Mc18.equals(c157107Yb.A00);
                                                                            if (!zShouldUseMosAwareCachedSelection || zEquals) {
                                                                                map6.get(str17);
                                                                                break;
                                                                            }
                                                                        } else if (z24) {
                                                                            boolean z29 = heroPlayerSetting5.splitLastSegmentCachekey;
                                                                            boolean z30 = heroPlayerSetting5.skipThumbnailCacheKey;
                                                                            boolean z31 = heroPlayerSetting5.hashCacheKey;
                                                                            C115445br c115445br5 = heroPlayerSetting5.gen;
                                                                            if (!interfaceC55794Rpn2.BVl(uriA072, AbstractC103564sq.A00(uriA072, strA052, str16, z23, false, z29, z30, z31, c115445br5.enable_shortern_uri_cache_key, c115445br5.enable_short_cache_key, c115445br5.always_consider_exokey_in_cache_key), str16, j16, j15)) {
                                                                                continue;
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    } else if (!zBVl2) {
                                                                        continue;
                                                                    }
                                                                }
                                                            } catch (IndexOutOfBoundsException e3) {
                                                                e3.getMessage();
                                                            }
                                                        }
                                                    }
                                                }
                                                C132756Mc c132756Mc20 = c157107Yb.A00;
                                                if (c132756Mc20 != null && !c132756Mc20.equals(c7PmASE.A01)) {
                                                    c7PmASE.A01 = c132756Mc20;
                                                    interfaceC1518278m.A5E(EnumC52239Phj.A0f);
                                                    Iterator it2 = c157107Yb.A02.iterator();
                                                    while (it2.hasNext()) {
                                                        interfaceC1518278m.A5E((EnumC52239Phj) it2.next());
                                                    }
                                                    for (Pair pair : c157107Yb.A01) {
                                                        interfaceC1518278m.A5F((Pfs) pair.first, (String) pair.second);
                                                    }
                                                }
                                            }
                                            C132756Mc c132756Mc21 = c7PmASE.A01;
                                            c7Ya2.A00 = c132756Mc21;
                                            interfaceC1518278m.ARF(c132756Mc21);
                                            C6LF c6lfAWj = interfaceC1518278m.AWj();
                                            if (c6lfAWj != null) {
                                                c7Ya2.A02 = c6lfAWj.A01;
                                            }
                                            while (true) {
                                                if (i11 >= i6) {
                                                    break;
                                                }
                                                if (c132756McArr[i11].A0Y != null && (c132756Mc2 = this.A03.A00) != null && c132756McArr[i11].A0Y.equals(c132756Mc2.A0Y)) {
                                                    this.A01 = i11;
                                                    break;
                                                }
                                                i11++;
                                            }
                                            C132756Mc c132756Mc22 = this.A03.A00;
                                            if (c132756Mc22 != null && c132176Jv2 != null) {
                                                int i20 = this.A01;
                                                String str18 = c132756Mc22.A0X;
                                                if (str18 != null && str18.startsWith("video")) {
                                                    c132176Jv2.A01 = i20;
                                                    c132176Jv2.A06();
                                                }
                                            }
                                            this.A05 = this.A03.A02;
                                        }
                                    } else {
                                        c132756Mc14 = c132756Mc3;
                                    }
                                    z7 = false;
                                    if (c116065d42.A0N != null) {
                                    }
                                    str3 = c116065d42.A0M;
                                    if (str3 == null) {
                                    }
                                }
                            }
                            this.A02 = 3;
                        }
                    };
                }
                interfaceC132646LrArr[i] = c51461Oti;
            }
        }
        return interfaceC132646LrArr;
    }
}
