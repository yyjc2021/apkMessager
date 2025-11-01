package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class INK extends C1H4 {
    public J31 A00;
    public J5W A01;
    public JW1 A02;
    public JWT A03;
    public Integer A04;
    public Integer A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC39905Iwo enumC39905Iwo;
        EnumC39920Ix3 enumC39920Ix3;
        C40129J1t c40129J1tA0u;
        EnumC39945IxS enumC39945IxS;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C37921I0r c37921I0rA00 = AbstractC40390JCh.A00(c41681s6A0N);
        switch (this.A05.intValue()) {
            case 0:
                enumC39905Iwo = EnumC39905Iwo.A03;
                break;
            case 1:
                enumC39905Iwo = EnumC39905Iwo.A07;
                break;
            case 2:
                enumC39905Iwo = EnumC39905Iwo.A06;
                break;
            case 3:
                enumC39905Iwo = EnumC39905Iwo.A09;
                break;
            case 4:
                enumC39905Iwo = EnumC39905Iwo.A05;
                break;
            case 5:
                enumC39905Iwo = EnumC39905Iwo.A04;
                break;
            case 6:
                enumC39905Iwo = EnumC39905Iwo.A08;
                break;
            case 7:
                enumC39905Iwo = EnumC39905Iwo.A02;
                break;
            default:
                throw C18N.A16();
        }
        c37921I0rA00.A01 = enumC39905Iwo;
        JWT jwt = this.A03;
        if (jwt != null) {
            c37921I0rA00.A06 = jwt.A00();
        }
        JW1 jw1 = this.A02;
        if (jw1 != null) {
            c37921I0rA00.A05 = jw1.A00();
        }
        c37921I0rA00.A02 = this.A06 ? EnumC39914Iwx.A02 : EnumC39914Iwx.A03;
        int iIntValue = this.A04.intValue();
        if (iIntValue == 0) {
            enumC39920Ix3 = EnumC39920Ix3.A03;
        } else if (iIntValue == 1) {
            enumC39920Ix3 = EnumC39920Ix3.A05;
        } else if (iIntValue == 2) {
            enumC39920Ix3 = EnumC39920Ix3.A02;
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            enumC39920Ix3 = EnumC39920Ix3.A04;
        }
        c37921I0rA00.A00 = enumC39920Ix3;
        J5W j5w = this.A01;
        if (j5w != null) {
            c37921I0rA00.A04 = j5w;
        }
        J31 j31 = this.A00;
        if (j31 == null) {
            c40129J1tA0u = null;
        } else {
            I0Q i0q = new I0Q(c41681s6A0N);
            i0q.A0t(j31.A00);
            AbstractC42040JuP.A0H(i0q, j31.A01);
            i0q.A07 = "";
            if (j5w != null && (enumC39945IxS = j5w.A00) != null) {
                ((I1C) i0q).A03 = enumC39945IxS;
            }
            c40129J1tA0u = i0q.A0u();
        }
        c37921I0rA00.A03 = c40129J1tA0u;
        c37921I0rA00.A0c(null);
        return c37921I0rA00.A0T(CallerContext.A08);
    }
}
