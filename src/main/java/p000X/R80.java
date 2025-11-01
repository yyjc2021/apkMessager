package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class R80 implements InterfaceC55913RsF {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public C174348Cb A07;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C53467QIr A00(List list, List list2, List list3, int i, int i2) {
        C174378Ce c174378Ce;
        List listA00 = R23.A00(list, 3145728);
        List listA002 = R23.A00(list2, 10485760);
        List listA003 = R23.A00(list3, 2097152);
        C174378Ce c174378Ce2 = new C174378Ce(i, i2);
        C174378Ce c174378Ce3 = new C174378Ce(this.A04, this.A03);
        C174378Ce c174378Ce4 = new C174378Ce(this.A02, this.A00);
        C174378Ce c174378Ce5 = new C174378Ce(this.A06, this.A05);
        int i3 = this.A01;
        int i4 = 0;
        if (i3 > 0) {
            Iterator it = listA002.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C174378Ce c174378Ce6 = (C174378Ce) it.next();
                C174378Ce c174378CeA01 = AbstractC174778Dv.A01(c174378Ce6, c174378Ce2);
                if (c174378CeA01 != null) {
                    c174378Ce6 = c174378CeA01;
                }
                int i5 = c174378Ce6.A01 * c174378Ce6.A00;
                if (i5 > i4) {
                    if (i5 >= i3) {
                        i4 = i3;
                        break;
                    }
                    i4 = i5;
                }
            }
        }
        C174348Cb c174348Cb = this.A07;
        boolean zBXU = c174348Cb.A01.BXU(97);
        C174378Ce c174378Ce7 = c174348Cb.A00;
        if (c174378Ce7 == null) {
            InterfaceC22331Ajs interfaceC22331Ajs = c174348Cb.A01;
            c174378Ce7 = new C174378Ce((int) interfaceC22331Ajs.AoS(6), (int) interfaceC22331Ajs.AoS(7));
            c174348Cb.A00 = c174378Ce7;
        }
        C207249sY c207249sYA01 = A5C.A01(c174378Ce2, c174378Ce3, c174378Ce4, c174378Ce5, c174378Ce7, listA00, listA002, listA003, i4, zBXU);
        C174378Ce c174378Ce8 = c207249sYA01.A02;
        InterfaceC22331Ajs interfaceC22331Ajs2 = c174348Cb.A01;
        int iAgb = interfaceC22331Ajs2.Agb(1010);
        int iAgb2 = interfaceC22331Ajs2.Agb(1011);
        if (iAgb <= 0 || iAgb2 <= 0) {
            c174378Ce = c174378Ce8;
        } else {
            c174378Ce = new C174378Ce(iAgb, iAgb2);
            if (!listA003.contains(c174378Ce)) {
            }
        }
        C174378Ce c174378Ce9 = c207249sYA01.A01;
        C53992Qki c53992Qki = c174378Ce9 != null ? new C53992Qki(c174378Ce9.A01, c174378Ce9.A00) : null;
        C174378Ce c174378Ce10 = c207249sYA01.A00;
        return new C53467QIr(c53992Qki, c174378Ce10 != null ? new C53992Qki(c174378Ce10.A01, c174378Ce10.A00) : null, c174378Ce != null ? new C53992Qki(c174378Ce.A01, c174378Ce.A00) : null);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr AfA(PfD pfD, PfD pfD2, List list, List list2, List list3, int i, int i2, int i3) {
        return A00(list3, list, list2, i, i2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B5Q(List list, List list2, int i, int i2, int i3) {
        return A00(list2, list, null, i, i2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B76(List list, int i, int i2, int i3) {
        return A00(list, null, null, i, i2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr BNM(List list, List list2, int i, int i2, int i3) {
        return A00(list2, null, list, i, i2);
    }
}
