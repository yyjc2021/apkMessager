package p000X;

import android.graphics.Typeface;

/* renamed from: X.9LU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LU extends C1H4 {
    public int A00;
    public long A01;
    public Typeface A02;
    public C273418w A03;
    public CharSequence A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A04;
        long j = this.A01;
        CharSequence charSequence2 = (CharSequence) C2J4.A00(c479229a, new C187438rn(14, c479229a, this), new Object[]{charSequence, new C2H6(j)});
        int i = this.A00;
        Typeface typeface = this.A02;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c479229a.A06, charSequence2, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(i);
        AbstractC165637oT.A1D(c479229a, c2imA0h, 0, j);
        AbstractC165647oU.A0r(typeface, c479229a, c2imA0h, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A16(c2imA0h, 1, false);
        AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c479229a, c2imA0h, jA04), true, false);
        return AbstractC165607oQ.A0i(interfaceC90634Ku, c2imA0h);
    }
}
