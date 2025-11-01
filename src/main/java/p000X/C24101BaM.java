package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BaM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24101BaM extends C1H4 {
    public FbUserSession A00;
    public Function0 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(C41681s6.A00(c41681s6A0N));
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        String strA0C = AbstractC480329m.A01(c479229a).A0C(2132034290);
        C29Y c29y = C29X.A02;
        int iBHB = migColorSchemeA0Y.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC22361AkM.A0d(num, iBHB), num, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C58H c58hA05 = C58G.A05(c41681s6);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorSchemeA0Y);
        if (strA0C == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0W.A08(strA0C);
        c1083656wA0W.A01();
        DRS.A02(c1083656wA0W, this, 14);
        AbstractC22355AkG.A1S(c1083656wA0W, C109255Au.A01(c45761zkA0O.A0B(EnumC34131dQ.A1u, EnumC45771zl.SIZE_24, migColorSchemeA0Y.BCP()), null, strA0C, migColorSchemeA0Y.BCP()));
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0W.A00(), c58hA05);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0Y, 0);
        c2heA0n.A2h(2132034289);
        c2heA0n.A2V();
        c2heA0n.A2W();
        c2heA0n.A0O();
        c2heA0n.A0v(8.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        return C2H5.A0F(c41681s6A0N, c2h4A0V, c29xA0a);
    }
}
