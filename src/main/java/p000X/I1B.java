package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I1B extends AbstractC37931I1b implements L0K {
    public JWP A00;
    public EnumC39935IxI A01;
    public EnumC39945IxS A02;
    public EnumC39912Iwv A03;
    public JSR A04;
    public EnumC39916Iwz A05;
    public C89744Gn A06;
    public CharSequence A07;
    public CharSequence A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = super.A04;
        C38611ISd c38611ISd = new C38611ISd();
        IJS ijs = new IJS(c38611ISd, c41681s6, 0, 0);
        ijs.A03 = new String[]{"activeContentDescription", "context", "enabled", "fdsOverrides", "icon", "inactiveContentDescription", "invertStyles", "isActive", "isMenuButton", "label", "size", "style", "widthMode"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(13);
        ijs.A02 = bitSetA1D;
        ijs.A00 = c38611ISd;
        ijs.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38611ISd.A05 = c40334JAd;
        bitSetA1D.set(1);
        c38611ISd.A00 = this.A00;
        bitSetA1D.set(4);
        boolean z = this.A0D;
        c38611ISd.A09 = z ? this.A09 : this.A0A;
        bitSetA1D.set(9);
        c38611ISd.A0C = z;
        bitSetA1D.set(7);
        bitSetA1D.set(8);
        c38611ISd.A04 = this.A05;
        bitSetA1D.set(11);
        c38611ISd.A02 = this.A03;
        bitSetA1D.set(12);
        c38611ISd.A01 = this.A01;
        bitSetA1D.set(10);
        c38611ISd.A0A = this.A0B;
        bitSetA1D.set(2);
        c38611ISd.A06 = this.A06;
        c38611ISd.A0B = this.A0C;
        bitSetA1D.set(6);
        c38611ISd.A03 = this.A04;
        bitSetA1D.set(3);
        CharSequence charSequence = this.A07;
        if (charSequence == null) {
            charSequence = this.A09;
        }
        c38611ISd.A07 = charSequence;
        bitSetA1D.set(0);
        CharSequence charSequence2 = this.A08;
        if (charSequence2 == null) {
            charSequence2 = this.A0A;
        }
        c38611ISd.A08 = charSequence2;
        bitSetA1D.set(5);
        return ijs;
    }

    @Override // p000X.L0K
    public EnumC39945IxS BGW() {
        return this.A02;
    }

    @Override // p000X.L0K
    public EnumC39912Iwv BOi() {
        return this.A03;
    }
}
