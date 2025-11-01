package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class Ev5 extends C1H4 {
    public FbUserSession A00;
    public C110055Dw A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        C110055Dw c110055Dw = this.A01;
        ImmutableList immutableList = c110055Dw.A00.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            C18N.A1L(((FSR) it.next()).A00, arrayListA1R);
        }
        FbUserSession fbUserSession = this.A00;
        C56812gb c56812gb = new C56812gb(arrayListA1R, null);
        MigColorScheme migColorScheme = c110055Dw.A01;
        Float fValueOf = Float.valueOf(28.0f);
        Float fValueOf2 = Float.valueOf(3.0f);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), new C123305rI(c2h4A00.A00, EnumC51922Rv.GLOBAL, AbstractC165597oP.A00(546)));
        long jA05 = C18O.A05(EnumC45451zD.A05);
        c2h4A00.A00(new C56822gc(fbUserSession, AbstractC22362AkN.A0Y(c29xA0d, AbstractC165607oQ.A0s(C0RG.A0A, 0, jA05), 0, C18O.A05(EnumC45451zD.A09)), migColorScheme, c56812gb, fValueOf, fValueOf2, null, null, 5, 0, true, false));
        return C2H5.A0T(c41681s6A0N, c2h4A00);
    }
}
