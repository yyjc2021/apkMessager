package p000X;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QQH {
    public long A00;
    public long A01;
    public InterfaceC56077RvR A02;
    public C53926Qj3 A03;
    public C54044Qmv A04;
    public C52890PvC A05;
    public C52476Po0 A06;
    public AbstractC53766Qae A07;
    public AbstractC53766Qae A08;
    public QJ5 A09;
    public QZ6 A0A;
    public InterfaceC55826RqM A0B;
    public C53980QkI A0C;
    public Map A0D;
    public Map A0E;
    public ExecutorService A0F;
    public boolean A0G;
    public boolean A0H;
    public volatile boolean A0I;

    private final void A00(List list) throws Throwable {
        HashMap mapA0w = AnonymousClass001.A0w();
        Map map = this.A0E;
        mapA0w.putAll(map);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mapA0w.remove(it.next());
        }
        QZR qzr = new QZR();
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            qzr.A01((InterfaceC56028RuZ) C18P.A0g(itA10)).A00.A00();
        }
        qzr.A02();
        map.keySet().removeAll(mapA0w.keySet());
    }

    public final void A01() throws Throwable {
        QZ6 qz6;
        C54044Qmv c54044Qmv;
        AbstractC53794QbQ.A01("MultipleTrackCooridnator.demuxAndDecodeMediaPosition");
        try {
            AbstractC54086QoK.A09(AnonymousClass001.A1S(this.A05), "MultiOutputCoordinator cannot be null");
            C54044Qmv c54044Qmv2 = this.A04;
            PfR pfR = PfR.A05;
            long jA03 = AbstractC54082QoB.A03(this.A02, pfR, c54044Qmv2, this.A0A.A0E.A2I());
            Map map = this.A0D;
            QZ6 qz62 = this.A0A;
            map.put(pfR, C54063QnV.A04(this.A02, pfR, qz62));
            Object obj = map.get(pfR);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Map map2 = (Map) obj;
            C54044Qmv c54044Qmv3 = qz62.A0C;
            if (c54044Qmv3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C24750yX.A0G(map2, 1);
            C52476Po0 c52476Po0 = new C52476Po0();
            c52476Po0.A00 = AnonymousClass001.A0w();
            c52476Po0.A01 = AnonymousClass001.A0t();
            Map map3 = (Map) c54044Qmv3.A02.get(pfR);
            Iterator itA12 = AnonymousClass001.A12(map2);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c52476Po0.A01.add(AbstractC50864Ofz.A0W(map3 != null ? map3.get(entryA13.getKey()) : null, ((C51764P1g) entryA13.getValue()).A02(TimeUnit.MICROSECONDS)));
            }
            C0VB.A02(c52476Po0.A01, RX5.A00);
            int size = c52476Po0.A01.size();
            for (int i = 0; i < size; i++) {
                c52476Po0.A00.put(((Pair) c52476Po0.A01.get(i)).first, Integer.valueOf(i));
            }
            this.A06 = c52476Po0;
            C52890PvC c52890PvC = this.A05;
            if (c52890PvC == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A08 = C54063QnV.A01(new C54570RBf(c52890PvC), new C54572RBh(c52890PvC), this.A0A.A0E, this.A0D);
            C52890PvC c52890PvC2 = this.A05;
            if (c52890PvC2 != null && (c54044Qmv = (qz6 = this.A0A).A0C) != null) {
                this.A07 = C54063QnV.A02(c54044Qmv, new C54565RBa(c52890PvC2), new C54568RBd(c52890PvC2), qz6.A0E);
                A02(jA03);
                C52890PvC c52890PvC3 = this.A05;
                if (c52890PvC3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c52890PvC3.A00();
                c52890PvC3.A01();
                this.A01 = 0L;
                A00(AnonymousClass001.A0t());
                AbstractC53794QbQ.A00();
            }
        } catch (Throwable th) {
            A00(AnonymousClass001.A0t());
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x01bd, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(long j) throws Throwable {
        boolean z;
        C53448QHu c53448QHu;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        AbstractC53794QbQ.A01("MultipleTrackCooridnator.demuxAndDecodeMediaPosition");
        C54063QnV c54063QnV = C54063QnV.A00;
        PfR pfR = PfR.A05;
        long j2 = this.A01;
        Map map = this.A0D;
        QZ6 qz6 = this.A0A;
        QSX qsx = qz6.A0E;
        ArrayList arrayListA06 = c54063QnV.A06(pfR, qsx, map, j2);
        while (this.A01 < j && !this.A0I) {
            AbstractC53794QbQ.A01("MultipleTrackCooridnator.demux");
            long j3 = this.A01;
            AbstractC53766Qae abstractC53766Qae = this.A08;
            if (abstractC53766Qae != null) {
                abstractC53766Qae.A01(j3);
            }
            AbstractC53766Qae abstractC53766Qae2 = this.A07;
            if (abstractC53766Qae2 != null) {
                abstractC53766Qae2.A01(j3);
            }
            Iterator it = arrayListA06.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                AbstractC53794QbQ.A01("MultipleTrackCooridnator.createOrGetDemuxDecodeWrapper");
                C54044Qmv c54044Qmv = this.A04;
                C24750yX.A0H(str, 0, c54044Qmv);
                Map map2 = this.A0E;
                InterfaceC56028RuZ interfaceC56028RuZA03 = (InterfaceC56028RuZ) map2.get(str);
                if (interfaceC56028RuZA03 == null) {
                    C53980QkI c53980QkI = this.A0C;
                    QZ6 qz62 = this.A0A;
                    interfaceC56028RuZA03 = C54063QnV.A03(this.A03, pfR, c54044Qmv, qz62, this.A0B, c53980QkI, str, this.A0D, this.A0F, this.A00, false);
                    C54044Qmv c54044Qmv2 = qz62.A0C;
                    if (c54044Qmv2 == null || (numValueOf2 = Integer.valueOf(c54044Qmv2.A05(pfR, str))) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int iIntValue = numValueOf2.intValue();
                    interfaceC56028RuZA03.AHT(iIntValue);
                    interfaceC56028RuZA03.start();
                    C52890PvC c52890PvC = this.A05;
                    if (c52890PvC == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Map mapAyQ = interfaceC56028RuZA03.AyQ();
                    C24750yX.A0G(mapAyQ, 1);
                    c52890PvC.A0I.put(Integer.valueOf(iIntValue), mapAyQ);
                    map2.put(str, interfaceC56028RuZA03);
                }
                AbstractC53794QbQ.A00();
                if (!interfaceC56028RuZA03.BWP()) {
                    C53778Qax c53778QaxA08 = c54044Qmv.A08(pfR, str);
                    if (c53778QaxA08 == null) {
                        throw new P6I();
                    }
                    long j4 = c53778QaxA08.A00;
                    if (j4 < 0) {
                        j4 = 0;
                    }
                    C53734QZx c53734QZx = qz6.A0A;
                    if (c53734QZx != null) {
                        boolean z3 = this.A0G;
                        int size = arrayListA06.size();
                        long j5 = this.A01;
                        long jB1w = interfaceC56028RuZA03.B1w() + j4;
                        QJ5 qj5 = this.A09;
                        C52476Po0 c52476Po0 = this.A06;
                        if (c52476Po0 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (size > 1 || this.A0A.A0R || ((c53448QHu = c53734QZx.A0F) != null && c53448QHu.A01)) {
                            z = true;
                            this.A0H = z;
                            if (z) {
                                AbstractC53794QbQ.A01("MultipleTrackCooridnator.decodeFrameAndAdvanceCustomClock");
                                interfaceC56028RuZA03.AMu(this.A01 - j4);
                            } else {
                                AbstractC53794QbQ.A01("MultipleTrackCooridnator.decodeFrameAndAdvanceNormalClock");
                                long jAMt = interfaceC56028RuZA03.AMt();
                                if (jAMt >= 0) {
                                    this.A01 = j4 + jAMt;
                                }
                            }
                            AbstractC53794QbQ.A00();
                        } else {
                            C24750yX.A0G(qj5, 3);
                            if (jB1w > j5) {
                                TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                                C51764P1g c51764P1g = new C51764P1g(timeUnit, j5, jB1w);
                                while (true) {
                                    int i = qj5.A00;
                                    List list = qj5.A02;
                                    if (i >= list.size()) {
                                        break;
                                    }
                                    C51764P1g c51764P1g2 = (C51764P1g) list.get(qj5.A00);
                                    QSX qsx2 = qj5.A01;
                                    if (c51764P1g.A04(c51764P1g2, qsx2.A2H())) {
                                        z2 = true;
                                        break;
                                    }
                                    boolean zA2H = qsx2.A2H();
                                    C51764P1g c51764P1g3 = (C51764P1g) list.get(qj5.A00);
                                    TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                                    if (zA2H) {
                                        if (c51764P1g3.A01(timeUnit2) >= c51764P1g.A01(timeUnit2)) {
                                            break;
                                        } else {
                                            qj5.A00++;
                                        }
                                    } else if (c51764P1g3.A02(timeUnit2) > c51764P1g.A01(timeUnit2)) {
                                        break;
                                    } else {
                                        qj5.A00++;
                                    }
                                }
                                QZ6 qz63 = this.A0A;
                                C54044Qmv c54044Qmv3 = qz63.A0C;
                                if (c54044Qmv3 == null || (numValueOf = Integer.valueOf(c54044Qmv3.A05(pfR, str))) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                HashMap map3 = c52476Po0.A00;
                                if (map3.containsKey(numValueOf)) {
                                    Object obj = map3.get(numValueOf);
                                    if (obj == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    int iA01 = AnonymousClass001.A01(obj);
                                    List list2 = c52476Po0.A01;
                                    if (iA01 != AnonymousClass001.A05(list2)) {
                                        Object obj2 = ((Pair) list2.get(iA01 + 1)).second;
                                        C24750yX.A0F(obj2);
                                        long jA07 = AnonymousClass001.A07(obj2);
                                        if (jA07 <= 0 || !c51764P1g.A05(timeUnit, jA07, qz63.A0E.A2H())) {
                                        }
                                        z = true;
                                        this.A0H = z;
                                        if (z) {
                                        }
                                        AbstractC53794QbQ.A00();
                                    }
                                } else if (!z2) {
                                    if (AnonymousClass001.A0v(c53778QaxA08.A05).isEmpty() && (!z3 || jB1w >= j5)) {
                                        z = false;
                                        if (this.A0H) {
                                            this.A0H = false;
                                        }
                                        AbstractC53794QbQ.A01("MultipleTrackCooridnator.decodeFrameAndAdvanceCustomClock");
                                        interfaceC56028RuZA03.AMu(this.A01 - j4);
                                        AbstractC53794QbQ.A00();
                                    }
                                    this.A0H = z;
                                    if (z) {
                                    }
                                    AbstractC53794QbQ.A00();
                                }
                            }
                        }
                    }
                }
            }
            AbstractC53794QbQ.A01("MultipleTrackCooridnator.render");
            long j6 = this.A01;
            if (j6 >= 0) {
                C52890PvC c52890PvC2 = this.A05;
                if (c52890PvC2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c52890PvC2.A04(j6);
            }
            long j7 = this.A01 + this.A00;
            this.A01 = j7;
            arrayListA06 = c54063QnV.A06(pfR, qsx, map, j7);
            A00(arrayListA06);
            C52890PvC c52890PvC3 = this.A05;
            if (c52890PvC3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c52890PvC3.A06()) {
                throw new C52313PkT("Muxer stopped even before EOS is enqueued");
            }
            AbstractC53794QbQ.A00();
            AbstractC53794QbQ.A00();
        }
        AbstractC53794QbQ.A00();
    }
}
