package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RZE implements InterfaceC55896Rrx {
    public int A00;
    public int A01;
    public List A02;
    public AbstractC52806Pti A03;

    @Override // p000X.InterfaceC55896Rrx
    public Rl4 AVZ() {
        C51173OlY c51173OlY = new C51173OlY(this.A03.A00(), 26);
        int i = this.A01;
        int i2 = this.A00;
        List list = this.A02;
        C24750yX.A0G(list, 4);
        RZW rzw = new RZW();
        rzw.A01 = c51173OlY;
        rzw.A00 = list;
        if (1 > i) {
            throw AbstractC10760Rg.A05("The minimum number of digits (", ") is not in range 1..9", i);
        }
        if (i > i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0q("The maximum number of digits (", ") is not in range ", "..9", i2, i));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rzw;
    }

    @Override // p000X.InterfaceC55896Rrx
    public final AbstractC52806Pti Aoh() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55896Rrx
    public QNR Cga() {
        int i = this.A01;
        int i2 = this.A00;
        AbstractC52806Pti abstractC52806Pti = this.A03;
        RZZ rzzA00 = abstractC52806Pti.A00();
        String str = abstractC52806Pti instanceof C55393Rh9 ? ((C55393Rh9) abstractC52806Pti).A03 : ((C55392Rh8) abstractC52806Pti).A01;
        AbstractC22360AkL.A1O(rzzA00, str);
        Integer numValueOf = i == i2 ? Integer.valueOf(i) : null;
        C55407RhN c55407RhN = new C55407RhN();
        ((J7D) c55407RhN).A00 = numValueOf;
        ((J7D) c55407RhN).A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55407RhN.A01 = i;
        c55407RhN.A00 = i2;
        c55407RhN.A02 = rzzA00;
        if (1 > i) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0I(i, "Invalid minimum length ", " for field ", str, ": expected 1..9"));
        }
        if (i <= i2) {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new QNR(C24750yX.A07(new C43265Kbu(C24750yX.A07(c55407RhN))), C17700kr.A00);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC50864Ofz.A1R("Invalid maximum length ", " for field ", sbA0k, i2);
        sbA0k.append(str);
        sbA0k.append(": expected ");
        sbA0k.append(i);
        throw AnonymousClass001.A0M("..9", sbA0k);
    }
}
