package p000X;

import android.os.SystemClock;
import android.util.LruCache;
import android.util.Pair;
import androidx.media3.common.util.Util;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RDO implements InterfaceC56112RwC {
    public static HashMap A0q = AnonymousClass001.A0w();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public InterfaceC56106Rw6 A0H;
    public InterfaceC55897Rrz A0I;
    public C6N1 A0J;
    public R0D A0K;
    public InterfaceC132646Lr A0L;
    public InterfaceC55611RlY A0M;
    public C52982Pwk A0N;
    public C52748Psj A0O;
    public C115825ca A0P;
    public InterfaceC55707Rn8 A0Q;
    public C7ZD A0R;
    public C132136Jr A0S;
    public C132106Jo A0T;
    public C52538Pp7 A0U;
    public C115755cT A0V;
    public C53892Qi8 A0W;
    public C52482Po7 A0X;
    public C52691Prj A0Y;
    public C6OO A0Z;
    public C54135Qpy A0a;
    public C6NL A0b;
    public IOException A0c;
    public IOException A0d;
    public HashMap A0e;
    public Map A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public int[] A0o;
    public QS4[] A0p;

    public static Pair A01(QS4 qs4, RDO rdo) {
        long jA04;
        InterfaceC56096Rvl interfaceC56096Rvl = qs4.A02;
        long jAow = interfaceC56096Rvl.Aow() + qs4.A01;
        long jBCc = interfaceC56096Rvl.BCc(qs4.A00);
        if (jBCc == -1) {
            long j = rdo.A08;
            long jElapsedRealtime = j != 0 ? SystemClock.elapsedRealtime() + j : System.currentTimeMillis();
            C6NL c6nl = rdo.A0b;
            long j2 = c6nl.A02;
            UUID uuid = AbstractC51151Ol2.A04;
            long jA0B = ((jElapsedRealtime * 1000) - Util.A0B(j2)) - Util.A0B(C6NL.A00(c6nl, rdo.A05).A00);
            long j3 = rdo.A0b.A0D;
            if (j3 != -9223372036854775807L) {
                jAow = Math.max(jAow, qs4.A04(jA0B - Util.A0B(j3)));
            }
            jA04 = qs4.A04(jA0B);
        } else {
            jA04 = jBCc + jAow;
        }
        return AbstractC50864Ofz.A0W(Long.valueOf(jAow), jA04 - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[PHI: r4
      0x0051: PHI (r4v3 long) = (r4v1 long), (r4v4 long), (r4v4 long), (r4v4 long) binds: [B:38:0x00bc, B:10:0x003f, B:12:0x0043, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A02(AbstractC51459Otg abstractC51459Otg, QS4 qs4, long j) {
        long jA00;
        Pair pairCreate;
        int i;
        Pair pairA01 = A01(qs4, this);
        long jA07 = AnonymousClass001.A07(pairA01.first);
        long jA072 = AnonymousClass001.A07(pairA01.second);
        boolean z = false;
        if (abstractC51459Otg != null) {
            jA00 = abstractC51459Otg.A00();
            if (jA00 < jA07) {
                if (this.A0g) {
                    jA00 = jA07;
                } else {
                    jA00 = -1;
                    pairCreate = Pair.create(Long.valueOf(jA00), false);
                }
            }
            return AnonymousClass001.A07(pairCreate.first);
        }
        jA00 = Math.max(jA07, Math.min(qs4.A04(j), jA072));
        if (this.A0R.A0H.enableStartFromCache) {
            long jA03 = A03(qs4, jA00);
            this.A0D = jA00;
            this.A0C = jA03;
            if (jA03 > jA00) {
                this.A0l = true;
                jA00 = jA03;
            }
        }
        C132106Jo c132106Jo = this.A0T;
        if (c132106Jo == null || !c132106Jo.A00) {
            pairCreate = Pair.create(Long.valueOf(jA00), false);
        } else {
            C7ZD c7zd = this.A0R;
            if (!c7zd.A0l || this.A0b.A0Q) {
                if (c7zd.A02 > 0 && (i = c7zd.A03) > 0) {
                    long jA032 = qs4.A03(jA072) - (r8 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    long jMax = Math.max(jA07, Math.min(qs4.A04(jA032 - (i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)), jA072));
                    if (jA00 < jMax) {
                        jA00 = Math.max(jMax, Math.min(qs4.A04(jA032), jA072));
                    }
                } else if (this.A0b.A0R) {
                    long j2 = jA072 - 10;
                    if (jA00 < j2) {
                        jA00 = j2;
                        z = true;
                    }
                }
                pairCreate = Pair.create(Long.valueOf(jA00), Boolean.valueOf(z));
            }
        }
        return AnonymousClass001.A07(pairCreate.first);
    }

    public long A03(QS4 qs4, long j) {
        Set<C51725OzN> setKeySet;
        Map mapSnapshot;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str = this.A0U.A01;
        C24750yX.A0G(str, 0);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C52864Puk c52864Puk = C54243Qyv.A0B;
        synchronized (c52864Puk) {
            LruCache lruCache = (LruCache) c52864Puk.A03.get(str);
            setKeySet = (lruCache == null || (mapSnapshot = lruCache.snapshot()) == null) ? null : mapSnapshot.keySet();
        }
        if (setKeySet != null) {
            for (C51725OzN c51725OzN : setKeySet) {
                int i = c51725OzN.A00;
                int i2 = c51725OzN.A01;
                C52461Pnl c52461Pnl = new C52461Pnl();
                c52461Pnl.A00 = i;
                c52461Pnl.A01 = i2;
                hashSetA0x.add(c52461Pnl);
            }
        }
        Iterator it = hashSetA0x.iterator();
        while (it.hasNext()) {
            C52461Pnl c52461Pnl2 = (C52461Pnl) it.next();
            Integer numValueOf = Integer.valueOf(c52461Pnl2.A00);
            C53543QNi c53543QNi = mapA0w.containsKey(numValueOf) ? (C53543QNi) mapA0w.get(numValueOf) : new C53543QNi(this);
            int i3 = c52461Pnl2.A01;
            if (i3 == 1) {
                c53543QNi.A00 = true;
            } else if (i3 == 2) {
                c53543QNi.A01 = true;
            }
            mapA0w.put(numValueOf, c53543QNi);
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        int iA0G = 0;
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            C53543QNi c53543QNi2 = (C53543QNi) entryA13.getValue();
            if (c53543QNi2.A00 && c53543QNi2.A01 && AbstractC50864Ofz.A0G(entryA13) > iA0G) {
                iA0G = AbstractC50864Ofz.A0G(entryA13);
            }
        }
        int i4 = iA0G;
        while ((iA0G - i4) + 1 < 1 && i4 > 1 && mapA0w.containsKey(Integer.valueOf(i4 - 1))) {
            C53543QNi c53543QNi3 = (C53543QNi) AbstractC50863Ofy.A0o(mapA0w, i4 - 1);
            if (!c53543QNi3.A00 || !c53543QNi3.A01) {
                break;
            }
            i4--;
        }
        long jBCf = qs4.A02.BCf(i4) + qs4.A01;
        return (jBCf <= j || !(this.A0R.A0H.allowLessThanMinSegmentsInCache || (iA0G - i4) + 1 == 1)) ? j : jBCf;
    }

    public QS4 A04(int i) {
        QS4[] qs4Arr = this.A0p;
        QS4 qs4 = qs4Arr[i];
        C52825Pu4 c52825Pu4A02 = this.A0W.A02(qs4.A03.A05);
        if (c52825Pu4A02 == null || c52825Pu4A02.equals(qs4.A07)) {
            return qs4;
        }
        long j = qs4.A04;
        long j2 = qs4.A00;
        AbstractC54000QlN abstractC54000QlN = qs4.A03;
        InterfaceC55607RlU interfaceC55607RlU = qs4.A05;
        long j3 = qs4.A01;
        QS4 qs42 = new QS4(interfaceC55607RlU, qs4.A06, qs4.A02, c52825Pu4A02, abstractC54000QlN, j, j2, j3, qs4.A08);
        qs4Arr[i] = qs42;
        return qs42;
    }

    public ArrayList A05() {
        List listA01 = C6NL.A01(this.A0b, this.A05);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i : this.A0o) {
            arrayListA0t.addAll(AbstractC50863Ofy.A0a(listA01, i).A0D);
        }
        return arrayListA0t;
    }

    public HashMap A06() {
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = this.A07;
        mapA0w.put("track", i == 2 ? "video" : i == 1 ? "audio" : i == 3 ? "text" : String.format("other %s", AnonymousClass001.A1Z(i)));
        return mapA0w;
    }

    public void A07(HashMap map) {
        PM9 pm9;
        C132756Mc c132756Mc;
        String str;
        C6NL c6nl = this.A0b;
        if (c6nl == null) {
            map.put("manifest", StrictModeDI.empty);
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        map.put("manifest_type", c6nl.A0Q ? "dynamic" : "static");
        for (int i = 0; i < this.A0b.A0P.size(); i++) {
            Iterator it = C6NL.A01(this.A0b, i).iterator();
            while (it.hasNext()) {
                Iterator it2 = AbstractC50863Ofy.A0Z(it).A0D.iterator();
                while (it2.hasNext()) {
                    AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it2);
                    if ((abstractC54000QlNA0b instanceof PM9) && (str = (c132756Mc = (pm9 = (PM9) abstractC54000QlNA0b).A03).A0Y) != null) {
                        PMD pmd = pm9.A00;
                        AnonymousClass001.A1E(str, mapA0w, ((pmd instanceof PMB) && pm9.A0A()) ? ((PMB) pmd).A00.A01 : -1);
                        AnonymousClass001.A1E(str, mapA0w2, c132756Mc.A05);
                        AnonymousClass001.A1E(str, mapA0w3, C6PB.A00(c132756Mc).A01);
                    }
                }
            }
        }
        map.put("end_numbers", mapA0w);
        map.put("bitrates", mapA0w2);
        map.put("max_bandwidths", mapA0w3);
    }

    @Override // p000X.InterfaceC55852Rr4
    public long AY9(C116795eF c116795eF, long j) {
        for (QS4 qs4 : this.A0p) {
            if (qs4.A02 != null) {
                long jA04 = qs4.A04(j);
                long jA00 = InterfaceC56096Rvl.A00(qs4, jA04);
                if (jA00 < j && jA04 < qs4.A00()) {
                    jA00 = InterfaceC56096Rvl.A00(qs4, jA04 + 1);
                }
                return c116795eF.A00(j, jA00, jA00);
            }
        }
        return j;
    }

    @Override // p000X.InterfaceC55852Rr4
    public void BuO(R0D r0d) {
        C54307R0b c54307R0b;
        this.A0G = 0L;
        this.A09 = -9223372036854775807L;
        this.A02 = 0;
        this.A0d = null;
        if (r0d instanceof C51460Oth) {
            int iBT8 = this.A0L.BT8(r0d.A04);
            QS4[] qs4Arr = this.A0p;
            QS4 qs4 = qs4Arr[iBT8];
            if (qs4.A02 == null) {
                InterfaceC55607RlU interfaceC55607RlU = qs4.A05;
                InterfaceC164077lX interfaceC164077lX = ((R0T) interfaceC55607RlU).A04;
                if ((interfaceC164077lX instanceof C54307R0b) && (c54307R0b = (C54307R0b) interfaceC164077lX) != null) {
                    boolean z = this.A0R.A0S;
                    AbstractC54000QlN abstractC54000QlN = qs4.A03;
                    long j = abstractC54000QlN.A01;
                    if (z) {
                        RDQ rdq = new RDQ();
                        rdq.A01 = c54307R0b;
                        rdq.A00 = j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qs4Arr[iBT8] = new QS4(interfaceC55607RlU, qs4.A06, rdq, qs4.A07, abstractC54000QlN, qs4.A04, qs4.A00, qs4.A01, qs4.A08);
                    } else {
                        RDQ rdq2 = new RDQ();
                        rdq2.A01 = c54307R0b;
                        rdq2.A00 = j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qs4.A02 = rdq2;
                    }
                }
            }
        }
        C6OO c6oo = this.A0Z;
        if (c6oo != null) {
            long j2 = c6oo.A00;
            if (j2 == -9223372036854775807L || r0d.A02 > j2) {
                c6oo.A00 = r0d.A02;
            }
            c6oo.A05.A06 = true;
        }
        this.A0F = 0L;
        HashMap mapA06 = A06();
        if (r0d instanceof AbstractC51459Otg) {
            mapA06.put("segment_identifier", Long.valueOf(((AbstractC51459Otg) r0d).A00));
        }
        mapA06.put("start_time_us", Long.valueOf(r0d.A03));
        mapA06.put("end_time_us", Long.valueOf(r0d.A02));
        this.A0Q.BfW("segment_received", "DefaultDashChunkSource", mapA06);
    }
}
