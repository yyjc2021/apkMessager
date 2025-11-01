package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhR */
/* loaded from: classes6.dex */
public final class C24540BhR extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public C23923BRa A02;
    public C26995Cmx A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H1 c2h1;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context contextA00 = C41681s6.A00(c41681s6A0N);
        C23923BRa c23923BRa = this.A02;
        C24750yX.A0G(c23923BRa, 2);
        C28192DPq c28192DPq = new C28192DPq();
        c28192DPq.A00 = contextA00;
        c28192DPq.A01 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26995Cmx c26995Cmx = this.A03;
        C24750yX.A0G(c26995Cmx, 2);
        C28194DPs c28194DPs = new C28194DPs();
        c28194DPs.A00 = contextA00;
        c28194DPs.A02 = c26995Cmx;
        c28194DPs.A01 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28193DPr c28193DPr = new C28193DPr();
        c28193DPr.A00 = contextA00;
        c28193DPr.A01 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA1H = AbstractC16250gj.A1H(c28192DPq, c28194DPs, c28193DPr);
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC22355AkG.A0d(C0RG.A01), 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        int i = 0;
        for (Object obj : listA1H) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EAZ eaz = (EAZ) obj;
            boolean zA1P = AnonymousClass001.A1P(i, AbstractC22353AkE.A05(listA1H, 1));
            C41681s6 c41681s6 = c2h4A0V.A00;
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            AbstractC22353AkE.A1D(eaz.BSq(), this.A01, c49312FhA05, this.A04.BOd());
            c49312FhA05.A17(eaz.AI7());
            c49312FhA05.A28("android.widget.ImageView");
            AbstractC22356AkH.A1D(c49312FhA05);
            C49302Fg c49302FgA2N = c49312FhA05.A2N();
            float f = zA1P ? 0.0f : 16.0f;
            long jA07 = AbstractC22357AkI.A07();
            Integer num = C0RG.A00;
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0G(C61682qx.A00(null, num, 0, jA07), f, 0), C22690Apq.A01(eaz, 42), 2);
            C2H4 c2h4A0O = AbstractC22360AkL.A0O(c49302FgA2N, c41681s6);
            String strDDj = eaz.DDj();
            if (strDDj == null || strDDj.length() == 0) {
                c2h1 = null;
            } else {
                C29T c29t = C29T.A0A;
                C29V c29v = C29V.A0G;
                MigColorScheme migColorScheme = this.A04;
                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0O(null, num, 32.0d, 0), C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strDDj, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
            }
            AbstractC22359AkK.A1K(c2h1, c41681s6, c2h4A0O, c2h4A0V, c29xA0W);
            i = i2;
        }
        return C2H5.A05(c41681s6A0N, c2h4A0V, c29xA0T);
    }
}
