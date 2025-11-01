package p000X;

import com.facebook.fds.contextualmessage.FDSContextualMessageImplComponent;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0y */
/* loaded from: classes8.dex */
public final class C37928I0y extends AbstractC37931I1b {
    public EnumC39939IxM A00;
    public EnumC39864Iw9 A01;
    public C40160J2z A02;
    public C40121J1k A03;
    public C37937I1h A04;
    public C37938I1i A05;
    public C89744Gn A06;
    public boolean A07;
    public JIV A08;

    public C37928I0y(C41681s6 c41681s6) {
        super(c41681s6);
        this.A00 = EnumC39939IxM.A03;
        this.A08 = JIV.A00;
        this.A01 = EnumC39864Iw9.A02;
        this.A05 = C37938I1i.A01;
        this.A04 = C37937I1h.A00;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        J7c j7cA02 = c40334JAd.A02();
        j7cA02.A02 = this.A01.hierarchyLevel;
        EnumC39939IxM enumC39939IxM = this.A00;
        if (enumC39939IxM != EnumC39939IxM.A06) {
            j7cA02.A01 = new C41673JlX(enumC39939IxM.style.background);
        }
        C40334JAd c40334JAdA00 = j7cA02.A00();
        C41681s6 c41681s6 = super.A04;
        FDSContextualMessageImplComponent fDSContextualMessageImplComponent = new FDSContextualMessageImplComponent();
        IGQ igq = new IGQ(fDSContextualMessageImplComponent, c41681s6, 0, 0);
        igq.A03 = new String[]{"bodyText", "bottomAddOn", "elevationStyle", "fdsContext", "headlineText", "leftAddOn", "secondaryBottomAddOn", "showCloseButton"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        igq.A02 = bitSetA1D;
        igq.A00 = fDSContextualMessageImplComponent;
        igq.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        fDSContextualMessageImplComponent.A03 = c40334JAdA00;
        bitSetA1D.set(3);
        fDSContextualMessageImplComponent.A00 = this.A00;
        bitSetA1D.set(2);
        fDSContextualMessageImplComponent.A05 = this.A05;
        bitSetA1D.set(4);
        fDSContextualMessageImplComponent.A04 = this.A04;
        bitSetA1D.set(0);
        fDSContextualMessageImplComponent.A07 = this.A07;
        bitSetA1D.set(7);
        fDSContextualMessageImplComponent.A06 = this.A06;
        igq.A1a(null);
        C40121J1k c40121J1k = this.A03;
        FDSContextualMessageImplComponent fDSContextualMessageImplComponent2 = igq.A00;
        fDSContextualMessageImplComponent2.A02 = c40121J1k;
        BitSet bitSet = igq.A02;
        bitSet.set(5);
        fDSContextualMessageImplComponent2.A01 = this.A02;
        bitSet.set(1);
        bitSet.set(6);
        return igq;
    }
}
