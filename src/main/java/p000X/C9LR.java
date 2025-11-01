package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9LR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LR extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C206339qZ A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A01.BHB()), 2)), C0RG.A06, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C82W c82w = new C82W(null, null, this.A04, 255, zA1b ? 1 : 0, true, zA1b, zA1b, zA1b, zA1b);
        C9PO c9po = new C9PO();
        C9JC c9jc = new C9JC(c9po, c41681s62, zA1b ? 1 : 0, zA1b ? 1 : 0);
        c9jc.A03 = new String[]{"fbUserSession", "params"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9jc.A02 = bitSetA1D;
        c9jc.A01 = c9po;
        c9jc.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9po.A00 = fbUserSession;
        bitSetA1D.set(zA1b ? 1 : 0);
        c9po.A01 = c82w;
        bitSetA1D.set(1);
        float fA02 = AbstractC165647oU.A02(c9jc, 160.0f);
        AbstractC88894Cm.A05(c9jc.A02, c9jc.A03, 2);
        c9jc.A0D();
        C1GB c1gb = c9jc.A01;
        C24750yX.A0C(c1gb);
        c2h4A0V.A00(c1gb);
        Context contextA00 = C41681s6.A00(c41681s62);
        String strA00 = ((C208829w9) C272118f.A01(67603)).A00(contextA00, this.A03);
        if (strA00 == null) {
            strA00 = "";
        }
        if (strA00.length() == 0) {
            c1gbA2N = null;
        } else {
            C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
            c2heA05.A2p(this.A01);
            String strA002 = ((C208829w9) C272118f.A01(67603)).A00(contextA00, this.A03);
            if (strA002 == null) {
                strA002 = "";
            }
            c2heA05.A2q(strA002);
            c2heA05.A2V();
            c2heA05.A2c();
            c2heA05.A2Q();
            c2heA05.A0r(fA02);
            c1gbA2N = c2heA05.A2N();
        }
        c2h4A0V.A00(c1gbA2N);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s62);
        c22824AsIA05.A2R(this.A01);
        c22824AsIA05.A2T(AbstractC480029j.A08(c2h4A0V, 2132023150));
        c22824AsIA05.A0r(8.0f);
        c22824AsIA05.A01.A03 = A8B.A00(this, 71);
        return AbstractC165607oQ.A0Y(c22824AsIA05.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
