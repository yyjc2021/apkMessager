package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RZD implements InterfaceC55896Rrx {
    public Integer A00;
    public Integer A01;
    public AbstractC52806Pti A02;

    @Override // p000X.InterfaceC55896Rrx
    public Rl4 AVZ() {
        C51173OlY c51173OlY = new C51173OlY(this.A02.A00(), 31);
        int iA03 = C18P.A03(this.A00);
        RZT rzt = new RZT();
        rzt.A00 = c51173OlY;
        if (iA03 < 0) {
            throw AbstractC10760Rg.A05("The minimum number of digits (", ") is negative", iA03);
        }
        if (iA03 > 9) {
            throw AbstractC10760Rg.A05("The minimum number of digits (", ") exceeds the length of an Int", iA03);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rzt;
    }

    @Override // p000X.InterfaceC55896Rrx
    public final AbstractC52806Pti Aoh() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55896Rrx
    public QNR Cga() {
        QNR qnrA00;
        Integer num = this.A00;
        AbstractC52806Pti abstractC52806Pti = this.A02;
        RZZ rzzA00 = abstractC52806Pti.A00();
        String str = abstractC52806Pti instanceof C55393Rh9 ? ((C55393Rh9) abstractC52806Pti).A03 : ((C55392Rh8) abstractC52806Pti).A01;
        Integer num2 = this.A01;
        AbstractC22360AkL.A1O(rzzA00, str);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(QTo.A00(num, null, str, rzzA00, true));
        if (num2 != null) {
            arrayListA1E.add(QTo.A00(num, num2, str, rzzA00, false));
            qnrA00 = new QNR(AbstractC16250gj.A1H(new C43264Kbt("+"), new C43265Kbu(C24750yX.A07(new C55409RhP(Integer.valueOf(num2.intValue() + 1), null, str, rzzA00, false)))), C17700kr.A00);
        } else {
            qnrA00 = QTo.A00(num, null, str, rzzA00, false);
        }
        arrayListA1E.add(qnrA00);
        return new QNR(C17700kr.A00, arrayListA1E);
    }
}
