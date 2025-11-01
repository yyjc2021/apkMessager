package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKX extends C1H4 {
    public J1r A00;
    public JWT A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C37917I0k c37917I0kA06 = AbstractC42040JuP.A06(c41681s6A0N);
        J1r j1r = this.A00;
        I1S i1s = new I1S(c41681s6A0N);
        i1s.A0s(j1r.A00);
        i1s.A0r();
        i1s.A0t(EnumC40079Izt.SIZE_20);
        i1s.A0v(EnumC41571rt.A1A);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40120J1j c40120J1j = new C40120J1j();
        c40120J1j.A00 = i1s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37917I0kA06.A00 = c40120J1j;
        c37917I0kA06.A01 = this.A01.A00();
        c37917I0kA06.A0c(null);
        return c37917I0kA06.A0T(CallerContext.A08);
    }
}
