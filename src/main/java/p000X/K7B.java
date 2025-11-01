package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7B implements InterfaceC44233KtF, InterfaceC44235KtH, InterfaceC44239KtL {
    public final SY2 A00;
    public final EnumC39762IuV A01;
    public final EnumC39829Iva A02;
    public final Integer A03;
    public final String A04;
    public final Function1 A05;

    public K7B(SY2 sy2, EnumC39762IuV enumC39762IuV, EnumC39829Iva enumC39829Iva, Integer num, String str, Function1 function1) {
        C18O.A1Q(str, 1, num);
        this.A04 = str;
        this.A02 = enumC39829Iva;
        this.A05 = function1;
        this.A00 = sy2;
        this.A01 = enumC39762IuV;
        this.A03 = num;
    }

    public static final I0O A00(K7B k7b, C41681s6 c41681s6, boolean z) {
        String str = k7b.A04;
        return new C38567IQi(k7b.A00, null, k7b.A01, k7b.A02, k7b.A03, str, k7b.A05, z).A00(c41681s6);
    }

    public final I0R A01(EnumC39762IuV enumC39762IuV, C41681s6 c41681s6, Integer num) {
        boolean zA1Z = AbstractC22357AkI.A1Z(num);
        I0R i0r = new I0R(c41681s6);
        String str = this.A04;
        i0r.A0t(str);
        ((I1C) i0r).A03 = AbstractC40388JCf.A00(this.A02);
        AbstractC42040JuP.A0H(i0r, this.A05);
        i0r.A07 = str;
        i0r.A0A = zA1Z;
        i0r.A0B = false;
        i0r.A0r(this.A00);
        int iOrdinal = enumC39762IuV.ordinal();
        ((I1C) i0r).A02 = iOrdinal != 0 ? iOrdinal != zA1Z ? EnumC39935IxI.A04 : EnumC39935IxI.A03 : EnumC39935IxI.A02;
        ((I1C) i0r).A04 = num.intValue() != 0 ? EnumC39912Iwv.A02 : EnumC39912Iwv.A03;
        i0r.A0c(null);
        return i0r;
    }

    @Override // p000X.InterfaceC44233KtF
    public C40118J1h ACD(C41681s6 c41681s6) {
        I0O i0oA00 = A00(this, c41681s6, true);
        C40118J1h c40118J1h = new C40118J1h();
        c40118J1h.A00 = i0oA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40118J1h;
    }

    @Override // p000X.InterfaceC44235KtH
    public C40160J2z AI9(C41681s6 c41681s6) {
        I0O i0oA00 = A00(this, c41681s6, true);
        C28u c28u = ((I1C) i0oA00).A04 == EnumC39912Iwv.A02 ? C28u.FLEX_START : C28u.STRETCH;
        C40160J2z c40160J2z = new C40160J2z();
        c40160J2z.A01 = C28u.STRETCH;
        c40160J2z.A00 = i0oA00;
        c40160J2z.A01 = c28u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40160J2z;
    }

    @Override // p000X.InterfaceC44239KtL
    public C40602JKt Cst(C41681s6 c41681s6, boolean z, boolean z2) {
        return new C40602JKt(A00(this, c41681s6, AnonymousClass001.A1N(z ? 1 : 0)));
    }
}
