package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class Ff5 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final List A00(List list, boolean z) {
        C24750yX.A0G(list, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BTS bts = (BTS) it.next();
            C31756Es3 c31756Es3 = (C31756Es3) bts.A00;
            C31767EsJ c31767EsJ = (C31767EsJ) bts.A01;
            double d = z ? c31767EsJ.A00 : c31767EsJ.A01;
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(String.valueOf(c31756Es3.A03));
            String str = c31756Es3.A04;
            c1cpA0g.A0v = str;
            c1cpA0g.A0w = c31756Es3.A05;
            c1cpA0g.A0y = c31756Es3.A06;
            String strA03 = ((C0C9) C273418w.A0D(this.A02)).A03(Long.valueOf(c31756Es3.A01), c31756Es3.A08, c31756Es3.A07);
            c1cpA0g.A0h = (strA03 == null || strA03.length() == 0) ? null : new PicSquare(new PicSquareUrlWithSize(C18P.A03(((C30761Pn) C273418w.A0D(this.A03)).A02().A01()), strA03));
            c1cpA0g.A1O = c31756Es3.A0C;
            boolean z2 = c31756Es3.A0D;
            c1cpA0g.A20 = z2;
            c1cpA0g.A2M = c31756Es3.A0G;
            c1cpA0g.A01 = (float) d;
            ECH.A0R(this.A04);
            c1cpA0g.A1W = C18N.A1X(C1CO.A05(this.A01), 72343054744757714L) ? c31756Es3.A09 : "user";
            c1cpA0g.A0P = C1CR.A03;
            c1cpA0g.A03(z2 ? C0RG.A0N : C0RG.A01);
            C273418w.A0G(this.A04);
            if (C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72343054744888788L)) {
                c1cpA0g.A1i = c31756Es3.A0E;
                c1cpA0g.A1w = c31756Es3.A0F;
            }
            if (z2) {
                c1cpA0g.A1X = C18N.A0t(this.A00, 2132032694);
            }
            User userA11 = ECF.A11(c1cpA0g);
            C186438pz c186438pz = new C186438pz(c31756Es3.A0A, c31756Es3.A0B, 1);
            int i = 1;
            if (c31767EsJ.A01 > 0.0d) {
                i = 0;
            }
            arrayListA1R.add(new C123255rC(c186438pz, new C31778EtD(str, null, d, i, c31756Es3.A00, c31756Es3.A02), userA11));
        }
        return arrayListA1R;
    }
}
