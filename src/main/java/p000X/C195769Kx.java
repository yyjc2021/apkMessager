package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Kx */
/* loaded from: classes5.dex */
public final class C195769Kx extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C27247CrL A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass277 anonymousClass277;
        int i;
        C2HE c2heA0c = AbstractC165637oT.A0c(c479229a);
        AbstractC165607oQ.A1S(c2heA0c, c479229a, 2132028770);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA0c);
        c2heA0c.A2W();
        boolean z = this.A03;
        c2heA0c.A1o(z ? C28u.FLEX_END : C28u.FLEX_START);
        if (z) {
            anonymousClass277 = AnonymousClass277.END;
            i = C01882._name_removed__res_0x7f190014;
        } else {
            anonymousClass277 = AnonymousClass277.START;
            i = 2132344848;
        }
        c2heA0c.A1z(anonymousClass277, i);
        AbstractC165617oR.A1R(c2heA0c, interfaceC187048r6.BOW());
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2heA0c, AbstractC165627oS.A0Y(null, C0RG.A00, new C22439Ald(this, 25)));
        return c2heA0c.A2N();
    }
}
