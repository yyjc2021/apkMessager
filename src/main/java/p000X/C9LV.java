package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9LV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LV extends C1H4 {
    public Uri A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (this.A00 == null) {
            return null;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0T(null, C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB())), C0RG.A06, 0, C18O.A05(EnumC45451zD.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2P(this.A00);
        float fA02 = AbstractC165647oU.A02(c53eA06, 160.0f);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2p(this.A02);
        String strA00 = ((C208829w9) C272118f.A01(67603)).A00(C41681s6.A00(c41681s62), this.A03);
        if (strA00 == null) {
            strA00 = "";
        }
        c2heA05.A2q(strA00);
        c2heA05.A2V();
        c2heA05.A2c();
        c2heA05.A2Q();
        c2heA05.A0r(fA02);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s62);
        c22824AsIA05.A2R(this.A02);
        c22824AsIA05.A2Q(2132023150);
        c22824AsIA05.A0r(8.0f);
        c22824AsIA05.A01.A03 = A8B.A00(this, 76);
        return AbstractC165607oQ.A0Y(c22824AsIA05.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
