package p000X;

import android.view.View;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I1E extends AbstractC37931I1b implements InterfaceC44609KzT {
    public int A00;
    public int A01;
    public View.OnClickListener A02;
    public C40117J1g A03;
    public C37934I1e A04;
    public C37935I1f A05;
    public Runnable A06;
    public boolean A07;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        InterfaceC44609KzT interfaceC44609KzT;
        C24750yX.A0G(c40334JAd, 0);
        C37935I1f c37935I1f = this.A05;
        ((JSV) c37935I1f).A00 = this.A01;
        this.A05 = c37935I1f;
        C37934I1e c37934I1e = this.A04;
        if (c37934I1e != null) {
            c37934I1e.A00 = this.A00;
            this.A04 = c37934I1e;
        }
        C40117J1g c40117J1g = this.A03;
        C40601JKs c40601JKs = null;
        if (c40117J1g != null && (interfaceC44609KzT = c40117J1g.A00) != null) {
            interfaceC44609KzT.A89(C28u.CENTER);
            c40601JKs = new C40601JKs(interfaceC44609KzT);
        }
        C41681s6 c41681s6 = super.A04;
        ISW isw = new ISW();
        IGI igi = new IGI(isw, c41681s6, 0, 0);
        igi.A03 = new String[]{"context", "headlineText", "isEnabled"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        igi.A02 = bitSetA1D;
        igi.A00 = isw;
        igi.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        isw.A04 = this.A05;
        bitSetA1D.set(1);
        isw.A03 = this.A04;
        isw.A01 = c40601JKs;
        isw.A00 = this.A02;
        isw.A06 = this.A07;
        bitSetA1D.set(2);
        isw.A05 = this.A06;
        isw.A02 = c40334JAd;
        bitSetA1D.set(0);
        return igi;
    }

    public final void A0q(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C == null) {
            ((AbstractC42040JuP) this).A00 = true;
            return;
        }
        C37934I1e c37934I1e = new C37934I1e();
        c37934I1e.A02 = strA0C;
        c37934I1e.A03 = true;
        this.A04 = c37934I1e;
    }

    public final void A0r(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C == null) {
            ((AbstractC42040JuP) this).A00 = true;
            return;
        }
        C37935I1f c37935I1f = this.A05;
        c37935I1f.A02 = strA0C;
        c37935I1f.A03 = true;
    }

    public final void A0s(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A05.A02 = charSequence;
    }
}
