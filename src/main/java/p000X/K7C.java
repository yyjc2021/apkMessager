package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7C implements InterfaceC44234KtG, InterfaceC44242KtO {
    public final String A00;
    public final Function1 A01;

    public K7C(Integer num, String str, Function1 function1) {
        C24750yX.A0G(num, 6);
        this.A00 = str;
        this.A01 = function1;
    }

    @Override // p000X.InterfaceC44234KtG
    public C40155J2u ACC(C41681s6 c41681s6) {
        I0U i0u = new I0U(c41681s6);
        i0u.A0s(this.A00);
        ((I16) i0u).A03 = AbstractC165607oQ.A0b(this.A01);
        i0u.A06 = true;
        ((I16) i0u).A02 = EnumC39858Iw3.A03;
        i0u.A0c(null);
        ((I16) i0u).A01 = EnumC39857Iw2.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((I16) i0u).A00 = EnumC39856Iw1.A02;
        C40155J2u c40155J2u = new C40155J2u();
        c40155J2u.A00 = i0u;
        c40155J2u.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40155J2u;
    }

    @Override // p000X.InterfaceC44242KtO
    public C40157J2w BS8(C41681s6 c41681s6) {
        I0U i0u = new I0U(c41681s6);
        i0u.A0s(this.A00);
        ((I16) i0u).A03 = AbstractC165607oQ.A0b(this.A01);
        i0u.A06 = true;
        ((I16) i0u).A02 = EnumC39858Iw3.A03;
        i0u.A0c(null);
        ((I16) i0u).A01 = EnumC39857Iw2.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40157J2w c40157J2w = new C40157J2w();
        c40157J2w.A01 = i0u;
        c40157J2w.A00 = 33.333336f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40157J2w;
    }
}
