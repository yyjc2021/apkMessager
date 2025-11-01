package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bhf */
/* loaded from: classes6.dex */
public final class C24554Bhf extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass277 anonymousClass277;
        int i;
        C2HE c2heA0c = AbstractC165637oT.A0c(c479229a);
        c2heA0c.A2p(this.A01.B0P());
        AbstractC165607oQ.A1S(c2heA0c, c479229a, this.A04 ? 2132033878 : 2132025821);
        AbstractC22352AkD.A1N(c2heA0c);
        c2heA0c.A2R();
        AbstractC165617oR.A1S(c2heA0c, new ECa(this, 18));
        AbstractC22352AkD.A1O(c2heA0c);
        c2heA0c.A2g(1);
        AbstractC165617oR.A1C(c2heA0c, EnumC45451zD.A07);
        c2heA0c.A1N(2132344832);
        c2heA0c.A21(AnonymousClass277.BOTTOM, 2132344832);
        if (this.A03) {
            c2heA0c.A0H();
            c2heA0c.A2l(C29W.A07);
            c2heA0c.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f19001c);
            anonymousClass277 = AnonymousClass277.RIGHT;
            i = C01882._name_removed__res_0x7f190009;
        } else {
            c2heA0c.A0F();
            c2heA0c.A2l(C29W.A08);
            c2heA0c.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190018);
            anonymousClass277 = AnonymousClass277.RIGHT;
            i = C01882._name_removed__res_0x7f190067;
        }
        c2heA0c.A1z(anonymousClass277, i);
        return c2heA0c.A2N();
    }
}
