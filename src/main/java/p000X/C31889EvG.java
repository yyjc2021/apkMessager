package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvG */
/* loaded from: classes7.dex */
public final class C31889EvG extends C1H4 {
    public FbUserSession A00;
    public C34008Fzy A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0P;
        int i;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        Object objA05 = AbstractC272018e.A05(67523);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A02);
        Gv5.A04(dbbA00, c41681s6.A0P(2132026093), this, 0);
        FbUserSession fbUserSession = this.A00;
        if (C18N.A1X(C1CO.A08(), 36317178303098987L)) {
            strA0P = c41681s6.A0P(2132026092);
            i = 1;
        } else {
            strA0P = c41681s6.A0P(2132026090);
            i = 2;
        }
        Gv5.A04(dbbA00, strA0P, this, i);
        Gv5.A04(dbbA00, c41681s6.A0P(2132026127), this, 3);
        Gv5.A04(dbbA00, c41681s6.A0P(2132026091), this, 4);
        if (C18P.A1P(69408) && !C18N.A1X(C1CO.A0B(fbUserSession, 0), 36317049454276611L)) {
            Gv5.A04(dbbA00, c41681s6.A0P(2132021357), this, 5);
        }
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36316572712774884L)) {
            dbbA00.A0G(new Gv2(objA05, this, 0), c41681s6.A0P(2132026278));
        }
        return dbbA00.A0A();
    }
}
