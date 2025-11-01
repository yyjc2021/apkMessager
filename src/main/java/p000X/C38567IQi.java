package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.IQi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38567IQi extends C1H4 {
    public final SY2 A00;
    public final I1L A01;
    public final EnumC39762IuV A02;
    public final EnumC39829Iva A03;
    public final Integer A04;
    public final String A05;
    public final Function1 A06;
    public final boolean A07;

    public C38567IQi(SY2 sy2, I1L i1l, EnumC39762IuV enumC39762IuV, EnumC39829Iva enumC39829Iva, Integer num, String str, Function1 function1, boolean z) {
        C18P.A1J(str, enumC39829Iva);
        C24750yX.A0G(num, 9);
        this.A05 = str;
        this.A03 = enumC39829Iva;
        this.A06 = function1;
        this.A07 = z;
        this.A00 = sy2;
        this.A02 = enumC39762IuV;
        this.A04 = num;
        this.A01 = i1l;
    }

    public final I0O A00(C41681s6 c41681s6) {
        EnumC39935IxI enumC39935IxI;
        EnumC39912Iwv enumC39912Iwv;
        I0O i0o = new I0O(c41681s6);
        String str = this.A05;
        i0o.A0t(str);
        ((I1C) i0o).A03 = AbstractC40388JCf.A00(this.A03);
        Function1 function1 = this.A06;
        i0o.A06 = function1 == null ? null : AbstractC165607oQ.A0b(function1);
        i0o.A07 = str;
        i0o.A0A = this.A07;
        i0o.A0B = false;
        i0o.A0r(this.A00);
        int iA0D = AbstractC36436HSr.A0D(this.A02, 0);
        if (iA0D == 0) {
            enumC39935IxI = EnumC39935IxI.A02;
        } else if (iA0D == 1) {
            enumC39935IxI = EnumC39935IxI.A03;
        } else {
            if (iA0D != 2) {
                throw C18N.A16();
            }
            enumC39935IxI = EnumC39935IxI.A04;
        }
        ((I1C) i0o).A02 = enumC39935IxI;
        int iA0E = AbstractC36436HSr.A0E(this.A04, 0);
        if (iA0E == 0) {
            enumC39912Iwv = EnumC39912Iwv.A03;
        } else {
            if (iA0E != 1) {
                throw C18N.A16();
            }
            enumC39912Iwv = EnumC39912Iwv.A02;
        }
        ((I1C) i0o).A04 = enumC39912Iwv;
        I1L i1l = this.A01;
        i0o.A0c(i1l != null ? i1l.A01 : null);
        return i0o;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c479229a);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43079KXb(c41797JnkA0d, this, c479229a, c03gA0x), "FDSButtonKComponent", c03gA0x);
    }
}
