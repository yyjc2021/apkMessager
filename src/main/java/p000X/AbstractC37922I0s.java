package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0s, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37922I0s extends AbstractC37931I1b {
    public JWP A00;
    public EnumC39929IxC A01;
    public JIT A02;
    public C89744Gn A03;
    public CharSequence A04;
    public CharSequence A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0106  */
    @Override // p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        EnumC41571rt enumC41571rt;
        boolean z;
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = super.A04;
        C38612ISe c38612ISe = new C38612ISe();
        C38382IJf c38382IJf = new C38382IJf(c38612ISe, c41681s6, 0, 0);
        c38382IJf.A03 = new String[]{"checkable", "clickHandler", "contentDescription", "context", "enabled", "iconColor", "iconName", "iconSize", "isActive", "marginBottomPx", "marginEndPx", "marginStartPx", "marginTopPx", "overrides"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
        c38382IJf.A02 = bitSetA1D;
        c38382IJf.A00 = c38612ISe;
        c38382IJf.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38612ISe.A07 = c40334JAd;
        bitSetA1D.set(3);
        Integer num = this.A06;
        if (num == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            enumC41571rt = iIntValue != 1 ? iIntValue == 2 ? this.A08 ? EnumC41571rt.A1V : EnumC41571rt.A1y : EnumC41571rt.A1x : this.A08 ? EnumC41571rt.A1W : EnumC41571rt.A1z;
        } else if (this.A08) {
            enumC41571rt = EnumC41571rt.A01;
        }
        C38612ISe c38612ISe2 = c38382IJf.A00;
        c38612ISe2.A08 = enumC41571rt;
        BitSet bitSet = c38382IJf.A02;
        bitSet.set(5);
        JWP jwp = this.A00;
        if (jwp == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c38612ISe2.A04 = jwp;
        bitSet.set(6);
        EnumC39929IxC enumC39929IxC = this.A01;
        if (enumC39929IxC == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c38612ISe2.A05 = enumC39929IxC;
        bitSet.set(7);
        boolean z2 = this.A08;
        c38612ISe2.A0D = z2;
        bitSet.set(8);
        c38612ISe2.A09 = this.A03;
        bitSet.set(1);
        c38612ISe2.A06 = this.A02;
        bitSet.set(13);
        c38612ISe2.A0A = z2 ? this.A04 : this.A05;
        bitSet.set(2);
        CharSequence charSequence = this.A04;
        if (charSequence != null) {
            z = charSequence.equals(this.A05);
        }
        C38612ISe c38612ISe3 = c38382IJf.A00;
        c38612ISe3.A0B = z;
        BitSet bitSet2 = c38382IJf.A02;
        bitSet2.set(0);
        c38612ISe3.A03 = this.A0C;
        bitSet2.set(12);
        c38612ISe3.A00 = this.A09;
        bitSet2.set(9);
        c38612ISe3.A02 = this.A0B;
        bitSet2.set(11);
        c38612ISe3.A01 = this.A0A;
        bitSet2.set(10);
        c38612ISe3.A0C = this.A07;
        bitSet2.set(4);
        return c38382IJf;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC37931I1b
    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        switch (AbstractC22359AkK.A03(anonymousClass277)) {
            case 1:
                this.A0C = i;
                break;
            case 2:
            default:
                super.A0h(anonymousClass277, i);
                break;
            case 3:
                this.A09 = i;
                break;
            case 4:
                this.A0B = i;
                break;
            case 5:
                this.A0A = i;
                break;
            case 6:
                this.A0B = i;
                this.A0A = i;
                break;
            case 7:
                this.A0C = i;
                this.A09 = i;
                break;
            case 8:
                this.A0C = i;
                this.A09 = i;
                this.A0B = i;
                this.A0A = i;
                break;
        }
    }
}
