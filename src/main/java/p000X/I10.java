package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I10 extends AbstractC37931I1b {
    public C40126J1p A00;
    public C40606JKx A01;
    public C40607JKy A02;
    public C40127J1q A03;
    public C37934I1e A04;
    public C89744Gn A05;
    public Integer A06;
    public EnumC39733Iu2 A07;

    public I10(C41681s6 c41681s6) {
        super(c41681s6);
        C37934I1e c37934I1e = new C37934I1e();
        c37934I1e.A00 = 4;
        this.A04 = c37934I1e;
        this.A07 = EnumC39733Iu2.A02;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C40126J1p c40126J1pA00;
        C24750yX.A0G(c40334JAd, 0);
        Integer num = this.A06;
        C41681s6 c41681s6 = super.A04;
        C38627ISt c38627ISt = new C38627ISt();
        IJU iju = new IJU(c38627ISt, c41681s6, 0, 0);
        iju.A03 = new String[]{"componentName", "contentText", "fdsContext", "rightAddOnLayout"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        iju.A02 = bitSetA1D;
        iju.A00 = c38627ISt;
        iju.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38627ISt.A00 = c40334JAd;
        bitSetA1D.set(2);
        c38627ISt.A06 = new C37937I1h(this.A04);
        bitSetA1D.set(1);
        c38627ISt.A08 = "FDSInstantFeedback";
        bitSetA1D.set(0);
        iju.A0K();
        if (num != null) {
            C24750yX.A0G(c41681s6, 0);
            C37913I0g c37913I0g = new C37913I0g(c41681s6);
            c37913I0g.A00 = C0RG.A01;
            c37913I0g.A00 = num;
            c40126J1pA00 = AbstractC41014Jal.A00(c37913I0g);
        } else {
            c40126J1pA00 = this.A00;
        }
        C38627ISt c38627ISt2 = iju.A00;
        c38627ISt2.A02 = c40126J1pA00;
        c38627ISt2.A05 = this.A03;
        c38627ISt2.A03 = this.A01;
        c38627ISt2.A04 = this.A02;
        c38627ISt2.A01 = this.A07;
        iju.A02.set(3);
        if (this.A05 == null) {
            return iju;
        }
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
        iju.A2A("FDSInstantFeedback");
        ((AbstractC37926I0w) i1nA00).A04 = iju;
        i1nA00.A06 = this.A05;
        i1nA00.A08 = this.A04.A02;
        C37911I0e c37911I0eA03 = AbstractC41931Jrw.A03(c41681s6);
        c37911I0eA03.A02 = EnumC39736Iu5.A03;
        c37911I0eA03.A0T(C0RG.A01);
        c37911I0eA03.A0S(C0CS.A01(r2, C41681s6.A00(c41681s6).getResources() != null ? r2.getResources().getDimension(2132344837) : 0.0f));
        i1nA00.A0s(c37911I0eA03);
        AbstractC42040JuP.A0M(i1nA00);
        return i1nA00.A0r();
    }

    public I10 A0q(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C != null) {
            C37934I1e c37934I1e = this.A04;
            c37934I1e.A02 = strA0C;
            c37934I1e.A03 = true;
            this.A04 = c37934I1e;
        }
        return this;
    }
}
