package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZL implements InterfaceC56218RyM {
    public Set A00;
    public InterfaceC55845Rqs A01;
    public boolean A02;

    @Override // p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        Rl4 rl4AVZ = this.A01.AVZ();
        C55252Re2 c55252Re2 = new C55252Re2(this);
        C24750yX.A0G(rl4AVZ, 1);
        RZX rzx = new RZX();
        rzx.A01 = rl4AVZ;
        rzx.A00 = c55252Re2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rzx;
    }

    @Override // p000X.InterfaceC55845Rqs
    public QNR Cga() {
        C36488HVg c36488HVg = new C36488HVg(this, 23);
        boolean z = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("sign for ");
        String strA0b = AnonymousClass001.A0b(this.A00, sbA0k);
        C24750yX.A0G(strA0b, 3);
        C43262Kbr c43262Kbr = new C43262Kbr();
        c43262Kbr.A01 = c36488HVg;
        c43262Kbr.A02 = z;
        c43262Kbr.A00 = strA0b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC53812Qbm.A00(AbstractC16250gj.A1H(new QNR(C24750yX.A07(c43262Kbr), C17700kr.A00), this.A01.Cga()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RZL)) {
            return false;
        }
        RZL rzl = (RZL) obj;
        return C24750yX.areEqual(this.A01, rzl.A01) && this.A02 == rzl.A02;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AbstractC56782gY.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SignedFormatStructure(");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
