package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I1D extends AbstractC37931I1b implements InterfaceC44609KzT {
    public I1F A00;
    public EnumC39874IwJ A01;
    public C89744Gn A02;
    public boolean A03;
    public boolean A04;
    public CharSequence A05;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        I1F i1f = this.A00;
        if (i1f != null) {
            EnumC39874IwJ enumC39874IwJ = this.A01;
            if (enumC39874IwJ == null) {
                ((AbstractC42040JuP) this).A00 = true;
                enumC39874IwJ = null;
            }
            CharSequence charSequence = this.A05;
            if (charSequence == null) {
                ((AbstractC42040JuP) this).A00 = true;
                charSequence = null;
            }
            if (enumC39874IwJ != null && charSequence != null) {
                C41681s6 c41681s6 = super.A04;
                ISX isx = new ISX();
                C38378IJb c38378IJb = new C38378IJb(isx, c41681s6, 0, 0);
                c38378IJb.A03 = new String[]{"checked", "contentDescription", "fdsContext", "listCell", "toggleType"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                c38378IJb.A02 = bitSetA1D;
                c38378IJb.A00 = isx;
                c38378IJb.A01 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                isx.A05 = this.A03;
                bitSetA1D.set(0);
                isx.A01 = enumC39874IwJ;
                bitSetA1D.set(4);
                isx.A04 = charSequence;
                bitSetA1D.set(1);
                isx.A00 = i1f;
                bitSetA1D.set(3);
                isx.A03 = this.A02;
                isx.A06 = this.A04;
                isx.A02 = c40334JAd;
                bitSetA1D.set(2);
                return c38378IJb;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC37931I1b
    public void A0k(CharSequence charSequence) {
        if (charSequence == null) {
            ((AbstractC42040JuP) this).A00 = true;
            charSequence = null;
        }
        this.A05 = charSequence;
    }
}
