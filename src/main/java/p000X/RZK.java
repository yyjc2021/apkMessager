package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZK implements InterfaceC56218RyM {
    public String A00;
    public List A01;
    public InterfaceC55845Rqs A02;

    @Override // p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        Object objA0Y;
        Rl4 rzq;
        Rl4 rl4AVZ = this.A02.AVZ();
        List<C52508Poa> list = this.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C52508Poa c52508Poa : list) {
            Object obj = c52508Poa.A00;
            C51173OlY c51173OlY = new C51173OlY(c52508Poa.A01, 28);
            RZO rzo = new RZO();
            rzo.A00 = obj;
            rzo.A01 = c51173OlY;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(rzo);
        }
        if (arrayListA1R.isEmpty()) {
            objA0Y = RZP.A00;
        } else if (arrayListA1R.size() == 1) {
            objA0Y = AbstractC12100Xa.A0Y(arrayListA1R);
        } else {
            RZN rzn = new RZN();
            rzn.A00 = arrayListA1R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA0Y = rzn;
        }
        if (objA0Y instanceof RZP) {
            C24750yX.A0G(this.A00, 1);
            rzq = new RZQ();
        } else {
            C51173OlY c51173OlY2 = new C51173OlY(objA0Y, 29);
            C24750yX.A0G(this.A00, 1);
            List listA1H = AbstractC16250gj.A1H(C18N.A17(c51173OlY2, new RZQ()), C18N.A17(new C51173OlY(RZP.A00, 30), rl4AVZ));
            RZS rzs = new RZS();
            rzs.A00 = listA1H;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            rzq = rzs;
        }
        return rzq;
    }

    @Override // p000X.InterfaceC55845Rqs
    public QNR Cga() {
        List listA07;
        C17700kr c17700kr = C17700kr.A00;
        QNR qnrCga = this.A02.Cga();
        String str = this.A00;
        C24750yX.A0G(str, 1);
        RZI rzi = new RZI();
        rzi.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QNR qnrCga2 = rzi.Cga();
        if (this.A01.isEmpty()) {
            listA07 = c17700kr;
        } else {
            HV9 hv9 = new HV9(this, 13);
            C55066RZf c55066RZf = new C55066RZf();
            c55066RZf.A00 = hv9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            listA07 = C24750yX.A07(c55066RZf);
        }
        return new QNR(c17700kr, AbstractC16250gj.A1H(qnrCga, AbstractC53812Qbm.A00(AbstractC16250gj.A1H(qnrCga2, new QNR(listA07, c17700kr)))));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZK)) {
            return false;
        }
        RZK rzk = (RZK) obj;
        return C24750yX.areEqual(this.A00, rzk.A00) && C24750yX.areEqual(this.A02, rzk.A02);
    }

    public int hashCode() {
        return C18N.A07(this.A02, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Optional(");
        sbA0k.append(this.A00);
        AnonymousClass001.A1G(sbA0k);
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
