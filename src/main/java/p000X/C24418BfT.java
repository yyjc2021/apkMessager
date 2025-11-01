package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BfT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24418BfT extends C1H4 {
    public FbUserSession A00;
    public BQJ A01;
    public MigColorScheme A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        BQJ bqj = this.A01;
        BTO bto = (BTO) bqj.A01.get(bqj.A00);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        String str = bto.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s62, str, 0);
        c2heA0f.A1o(C28u.CENTER);
        c2heA0f.A2Q();
        c2heA0f.A2d();
        c2heA0f.A2U();
        c2heA0f.A2p(this.A02);
        c2heA0f.A1M(C01882._name_removed__res_0x7f19000e);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0f);
        Iterator itA10 = AbstractC22353AkE.A10(bto.A00);
        while (itA10.hasNext()) {
            String str2 = (String) itA10.next();
            boolean zAreEqual = C24750yX.areEqual(str2, bto.A01);
            C22410AlA c22410AlA = new C22410AlA(str2, this, 32);
            C29X c29xA0K = AbstractC22362AkN.A0K(C61672qw.A00(null, num, 100.0f, 0), AbstractC22353AkE.A02(), 0);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
            c2heA0p.A2q(str2);
            c2heA0p.A2D(true);
            c2heA0p.A2Y();
            c2heA0p.A2U();
            c2heA0p.A2p(this.A02);
            AbstractC22361AkM.A1H(c2h4A0V2, c2heA0p, new C190528y9(c22410AlA, 0));
            c2h4A0V2.A00(new C25064Bpt(fbUserSession, AbstractC165607oQ.A0b(E1H.A00), AbstractC165607oQ.A0b(new C22819AsD(c22410AlA, 49)), null, this.A02, zAreEqual, true));
            c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V2, c29xA0K));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
