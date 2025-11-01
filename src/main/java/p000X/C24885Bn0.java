package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bn0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24885Bn0 extends C1H4 {
    public FbUserSession A00;
    public boolean A01;

    public static final void A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q) {
        C8IE c8ie = (C8IE) AbstractC29061Hl.A06(fbUserSession, 67894);
        C06I c06iA0q = AbstractC22359AkK.A0q();
        c06iA0q.A05().A0B(interfaceC881248q.AgU().A0C, AbstractC93734aB.A0D(AbstractC93734aB.A0G(c8ie.A0A)));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66204);
        int i2 = ((C8IE) AbstractC29061Hl.A06(this.A00, 67894)).A00;
        boolean z = this.A01;
        if (!z) {
            if (i2 == 1) {
                i = 2132020968;
            } else if (i2 == 2) {
                i = 2132020969;
            } else if (i2 != 3) {
            }
            if (i2 < 2) {
                C22580Anz c22580Anz = new C22580Anz(this, c479229a, 8);
                C0DK c0dkA0H = AbstractC165637oT.A0H(context);
                AbstractC22354AkF.A1A(c0dkA0H, c479229a, i);
                C2HE c2heA0V = AbstractC22363AkO.A0V(c0dkA0H, c41681s6, AbstractC480029j.A08(c479229a, 2132020967), c22580Anz);
                c2heA0V.A2p(migColorSchemeA0Z);
                c2heA0V.A2o(z ? C29T.A04 : C29T.A0A);
                c2heA0V.A2V();
                c2heA0V.A2l(z ? C29W.A08 : C29W.A02);
                AbstractC165617oR.A1B(c2heA0V, z ? EnumC45451zD.A03 : EnumC45451zD.A04);
                c2heA0V.A10(z ? 4.0f : 0.0f);
                return c2heA0V.A2N();
            }
            C29Y c29y = C29X.A02;
            C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A03, 0, C18O.A05(EnumC45451zD.A04));
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
            c2heA05.A2h(i);
            c2heA05.A2p(migColorSchemeA0Z);
            C29T c29t = C29T.A0A;
            c2heA05.A2o(c29t);
            c2heA05.A2V();
            c2heA05.A2S();
            C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, 0);
            c2heA0e.A2h(2132020967);
            c2heA0e.A2p(migColorSchemeA0Z);
            c2heA0e.A2o(c29t);
            AbstractC22352AkD.A1N(c2heA0e);
            c2heA0e.A2S();
            AbstractC22361AkM.A1H(c2h4A0V, c2heA0e, new C29706Dwz(22, c2h4A0V, this));
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
        }
        i2 = 3;
        i = 2132020970;
        if (i2 < 2) {
        }
    }
}
