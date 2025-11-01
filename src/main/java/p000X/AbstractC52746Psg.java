package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Psg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52746Psg {
    public InterfaceC56102Rvs A00;

    public boolean A03(C6OJ c6oj, long j) throws C152217Ae {
        int i;
        int iA05;
        InterfaceC56102Rvs interfaceC56102Rvs;
        if (!(this instanceof PcA)) {
            if (!(this instanceof PcC)) {
                PcB pcB = (PcB) this;
                int i2 = pcB.A00;
                if (i2 == 2) {
                    iA05 = c6oj.A05();
                    interfaceC56102Rvs = ((AbstractC52746Psg) pcB).A00;
                    interfaceC56102Rvs.CtJ(c6oj, iA05);
                    i = 0;
                } else {
                    int iA0B = c6oj.A0B();
                    i = 0;
                    if (iA0B == 0 && !pcB.A01) {
                        int iA052 = c6oj.A05();
                        byte[] bArr = new byte[iA052];
                        c6oj.A0a(bArr, 0, iA052);
                        C52564PpX c52564PpXA01 = AbstractC53838Qh3.A01(new C133336Oj(bArr), false);
                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                        c133136NoA0M.A01("video/x-flv");
                        c133136NoA0M.A02("audio/mp4a-latm");
                        c133136NoA0M.A0U = c52564PpXA01.A02;
                        c133136NoA0M.A04 = c52564PpXA01.A00;
                        c133136NoA0M.A0J = c52564PpXA01.A01;
                        c133136NoA0M.A0a = Collections.singletonList(bArr);
                        ((AbstractC52746Psg) pcB).A00.AVT(AbstractC50863Ofy.A0O(c133136NoA0M));
                        pcB.A01 = true;
                    } else if (i2 != 10 || iA0B == 1) {
                        iA05 = c6oj.A05();
                        interfaceC56102Rvs = ((AbstractC52746Psg) pcB).A00;
                        interfaceC56102Rvs.CtJ(c6oj, iA05);
                    }
                }
                interfaceC56102Rvs.CtU(null, 1, iA05, i, j);
                return true;
            }
            PcC pcC = (PcC) this;
            if (c6oj.A0B() != 2 || !"onMetaData".equals(PcC.A01(c6oj)) || c6oj.A05() == 0 || c6oj.A0B() != 8) {
                return false;
            }
            HashMap mapA02 = PcC.A02(c6oj);
            Object obj = mapA02.get(TraceFieldType.Duration);
            if (obj instanceof Double) {
                double dA01 = AbstractC50863Ofy.A01(obj);
                if (dA01 > 0.0d) {
                    pcC.A00 = (long) (dA01 * 1000000.0d);
                }
            }
            Object obj2 = mapA02.get("keyframes");
            if (!(obj2 instanceof Map)) {
                return false;
            }
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if (!(obj3 instanceof List) || !(obj4 instanceof List)) {
                return false;
            }
            List list = (List) obj3;
            List list2 = (List) obj4;
            int size = list2.size();
            pcC.A02 = new long[size];
            pcC.A01 = new long[size];
            for (int i3 = 0; i3 < size; i3++) {
                Object obj5 = list.get(i3);
                Object obj6 = list2.get(i3);
                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                    pcC.A02 = new long[0];
                    pcC.A01 = new long[0];
                    return false;
                }
                pcC.A02[i3] = (long) (AbstractC50863Ofy.A01(obj6) * 1000000.0d);
                pcC.A01[i3] = AnonymousClass001.A07(obj5);
            }
            return false;
        }
        PcA pcA = (PcA) this;
        int iA0B2 = c6oj.A0B();
        byte[] bArr2 = c6oj.A02;
        int i4 = c6oj.A01;
        int i5 = i4 + 1;
        c6oj.A01 = i5;
        int i6 = ((bArr2[i4] & 255) << 24) >> 8;
        int i7 = i5 + 1;
        c6oj.A01 = i7;
        int i8 = i6 | ((bArr2[i5] & 255) << 8);
        c6oj.A01 = i7 + 1;
        long jA04 = j + AbstractC22355AkG.A04((bArr2[i7] & 255) | i8);
        if (iA0B2 == 0) {
            if (!pcA.A04) {
                C6OJ c6ojA0P = AbstractC50865Og0.A0P(new byte[c6oj.A05()]);
                c6oj.A0a(c6ojA0P.A02, 0, c6oj.A05());
                C53510QKv c53510QKvA00 = C53510QKv.A00(c6ojA0P);
                pcA.A01 = c53510QKvA00.A08;
                C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                c133136NoA0M2.A01("video/x-flv");
                c133136NoA0M2.A02("video/avc");
                c133136NoA0M2.A0U = c53510QKvA00.A0A;
                c133136NoA0M2.A0O = c53510QKvA00.A09;
                c133136NoA0M2.A0B = c53510QKvA00.A06;
                c133136NoA0M2.A01 = c53510QKvA00.A00;
                c133136NoA0M2.A0a = c53510QKvA00.A0B;
                ((AbstractC52746Psg) pcA).A00.AVT(AbstractC50863Ofy.A0O(c133136NoA0M2));
                pcA.A04 = true;
            }
        } else if (iA0B2 == 1 && pcA.A04) {
            boolean zA1P = AnonymousClass001.A1P(pcA.A00, 1);
            if (pcA.A05 || zA1P) {
                C6OJ c6oj2 = pcA.A02;
                byte[] bArr3 = c6oj2.A02;
                bArr3[0] = 0;
                bArr3[1] = 0;
                bArr3[2] = 0;
                int i9 = 4 - pcA.A01;
                int i10 = 0;
                while (c6oj.A05() > 0) {
                    c6oj.A0a(c6oj2.A02, i9, pcA.A01);
                    int iA0A = AbstractC50865Og0.A0A(c6oj2, 0);
                    C6OJ c6oj3 = pcA.A03;
                    c6oj3.A0X(0);
                    InterfaceC56102Rvs interfaceC56102Rvs2 = ((AbstractC52746Psg) pcA).A00;
                    interfaceC56102Rvs2.CtJ(c6oj3, 4);
                    interfaceC56102Rvs2.CtJ(c6oj, iA0A);
                    i10 = i10 + 4 + iA0A;
                }
                ((AbstractC52746Psg) pcA).A00.CtU(null, zA1P ? 1 : 0, i10, 0, jA04);
                pcA.A05 = true;
                return true;
            }
        }
        return false;
    }
}
