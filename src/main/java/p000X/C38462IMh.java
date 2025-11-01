package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMh */
/* loaded from: classes8.dex */
public final class C38462IMh extends C1H4 {
    public J30 A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC39944IxR enumC39944IxR;
        EnumC39936IxJ enumC39936IxJ;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C37929I0z c37929I0z = new C37929I0z(c41681s6A0N);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            enumC39944IxR = EnumC39944IxR.A02;
        } else if (iIntValue == 1) {
            enumC39944IxR = EnumC39944IxR.A03;
        } else if (iIntValue == 2) {
            enumC39944IxR = EnumC39944IxR.A04;
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            enumC39944IxR = EnumC39944IxR.A05;
        }
        c37929I0z.A01 = enumC39944IxR;
        J30 j30 = this.A00;
        String str = j30.A00;
        if (str == null) {
            c37929I0z.A04 = AbstractC165607oQ.A0b(j30.A01);
        } else {
            I0P i0p = new I0P(c41681s6A0N);
            i0p.A0t(str);
            AbstractC42040JuP.A0H(i0p, j30.A01);
            if (this.A01.intValue() == 3) {
                ((I1C) i0p).A03 = EnumC39945IxS.A04;
            }
            ((I1C) i0p).A02 = EnumC39935IxI.A02;
            ((I1C) i0p).A04 = EnumC39912Iwv.A02;
            C40123J1m c40123J1m = new C40123J1m();
            c40123J1m.A00 = i0p;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37929I0z.A02 = c40123J1m;
        }
        int iIntValue2 = this.A01.intValue();
        if (iIntValue2 == 3) {
            enumC39936IxJ = EnumC39936IxJ.A04;
        } else if (iIntValue2 == 0) {
            enumC39936IxJ = EnumC39936IxJ.A03;
        } else if (iIntValue2 == 1) {
            enumC39936IxJ = EnumC39936IxJ.A05;
        } else {
            if (iIntValue2 != 2) {
                throw C18N.A16();
            }
            enumC39936IxJ = EnumC39936IxJ.A02;
        }
        c37929I0z.A00 = enumC39936IxJ;
        c37929I0z.A08 = null;
        c37929I0z.A07 = this.A04;
        c37929I0z.A05 = this.A03;
        c37929I0z.A0c(null);
        return c37929I0z.A0T(CallerContext.A08);
    }
}
