package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5Et */
/* loaded from: classes4.dex */
public final class C110285Et extends AbstractC89414Fa {
    public C110255Eq A00;
    public final C49192Ev A01;
    public final C78283kM A02;
    public final C78283kM A03;
    public final HashMap A04;
    public final int[] A05;
    public final C49182Eu[] A06;

    public C110285Et(C49102Em c49102Em, InterfaceC880148d interfaceC880148d, C110255Eq c110255Eq, C2Ee c2Ee) throws C79383mU {
        super(c49102Em, interfaceC880148d, c110255Eq);
        this.A04 = new HashMap();
        this.A00 = c110255Eq;
        C78283kM c78283kMA00 = AbstractC49172Et.A00(c2Ee, c110255Eq.A00);
        this.A02 = c78283kMA00;
        List list = c110255Eq.A01;
        this.A03 = (list == null || list.isEmpty()) ? null : AbstractC49172Et.A00(c2Ee, c110255Eq.A01);
        C49192Ev c49192EvA01 = AbstractC49172Et.A01(c110255Eq.A02);
        this.A01 = c49192EvA01;
        List list2 = c110255Eq.A04;
        int i = c49192EvA01.A00;
        C49182Eu[] c49182EuArr = new C49182Eu[i];
        if (list2 == null || list2.size() != i) {
            throw new C79383mU("Missing default value");
        }
        Iterator it = list2.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            c49182EuArr[i2] = new C49182Eu(c49192EvA01.A02[i2], (String) it.next());
            i2++;
        }
        this.A06 = c49182EuArr;
        int i3 = c78283kMA00.A00;
        if (c110255Eq.A03 == null) {
            throw new C79383mU("Missing vector");
        }
        this.A05 = new int[i3];
        int i4 = 0;
        int i5 = 1;
        for (C110265Er c110265Er : c110255Eq.A00) {
            List list3 = c110265Er.A03;
            if (list3 == null || list3.isEmpty()) {
                throw new C79383mU("Missing buckets", c110265Er.A00);
            }
            this.A05[i4] = c110265Er.A03.size();
            i5 *= this.A05[i4];
            i4++;
        }
        if (c110255Eq.A03.size() != i5 * i) {
            throw new C79383mU("Results vector size mismatch");
        }
    }

    @Override // p000X.InterfaceC49092El
    public C110295Eu[] AgW() {
        return this.A02.A02;
    }

    @Override // p000X.InterfaceC49092El
    public C110295Eu[] B0x() {
        C78283kM c78283kM = this.A03;
        if (c78283kM != null) {
            return c78283kM.A02;
        }
        return null;
    }

    @Override // p000X.InterfaceC49092El
    public int B4K(String str) {
        Number number = (Number) this.A01.A01.get(str);
        if (number == null) {
            return -1;
        }
        return number.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0034, code lost:
    
        if (r1 == (-1)) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0036, code lost:
    
        r7[r3] = r1;
        r14 = (r14 * r21.A05[r3]) + r1;
        r3 = r3 + 1;
     */
    @Override // p000X.InterfaceC49092El
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C49202Ew CsB(InterfaceC162097iB interfaceC162097iB) {
        C49182Eu[] c49182EuArr;
        String[] strArr;
        Integer numValueOf;
        C110345Ez c110345Ez;
        C110275Es c110275Es;
        C78283kM c78283kM = this.A02;
        int i = c78283kM.A00;
        C110305Ev[] c110305EvArr = c78283kM.A01;
        C49182Eu[] c49182EuArrA00 = AbstractC110335Ey.A00(c78283kM, interfaceC162097iB);
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        loop0: while (i2 < i) {
            C49182Eu c49182Eu = c49182EuArrA00[i2];
            if (c49182Eu != null) {
                Iterator it = c110305EvArr[i2].A00.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    if (((InterfaceC163507kZ) it.next()).Bit(c49182Eu)) {
                        break;
                    }
                    i4++;
                }
            }
            i3 = -1;
            break;
        }
        C78283kM c78283kM2 = this.A03;
        C49182Eu[] c49182EuArrA002 = c78283kM2 != null ? AbstractC110335Ey.A00(c78283kM2, interfaceC162097iB) : null;
        if (i3 >= 0) {
            HashMap map = this.A04;
            synchronized (map) {
                numValueOf = Integer.valueOf(i3);
                c110345Ez = (C110345Ez) map.get(numValueOf);
            }
            if (c110345Ez == null) {
                C49192Ev c49192Ev = this.A01;
                int i5 = c49192Ev.A00;
                C110255Eq c110255Eq = this.A00;
                List list = c110255Eq.A03;
                List list2 = c110255Eq.A00;
                C49182Eu[] c49182EuArr2 = new C49182Eu[i5];
                int i6 = 0;
                for (int i7 = 0; i7 < i5; i7++) {
                    c49182EuArr2[i7] = new C49182Eu(c49192Ev.A02[i7], (String) list.get((i3 * i5) + i7));
                }
                String[] strArr2 = new String[i];
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    List list3 = ((C110265Er) it2.next()).A03;
                    strArr2[i6] = (list3 == null || (c110275Es = (C110275Es) list3.get(iArr[i6])) == null) ? "" : c110275Es.A00;
                    i6++;
                }
                c110345Ez = new C110345Ez();
                c110345Ez.A00 = c49182EuArr2;
                c110345Ez.A01 = strArr2;
                synchronized (map) {
                    map.put(numValueOf, c110345Ez);
                }
            }
            c49182EuArr = c110345Ez.A00;
            strArr = c110345Ez.A01;
        } else {
            c49182EuArr = this.A06;
            strArr = new String[]{"n/a"};
        }
        super.A06.ClU(this, c49182EuArrA00, c49182EuArrA002, c49182EuArr, strArr, super.A00);
        return new C49202Ew(this, c49182EuArr);
    }
}
