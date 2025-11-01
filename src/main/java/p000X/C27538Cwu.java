package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cwu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27538Cwu {
    public boolean A00;
    public final Context A01;
    public final C273418w A02;
    public final String A03;

    public C27538Cwu() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A02 = AbstractC165607oQ.A0M();
        this.A03 = AbstractC93744aC.A0k(contextA0D.getResources(), 2132035193);
    }

    public final CAf A00(FbUserSession fbUserSession, MigColorScheme migColorScheme, EA0 ea0) throws Resources.NotFoundException {
        C24750yX.A0G(fbUserSession, 0);
        int i = AbstractC93944aY.A00;
        String str = this.A03;
        int iAqZ = C18N.A1X(C1CO.A08(), 36324750331107195L) ? -14384340 : migColorScheme.AqZ();
        int iA04 = AbstractC165617oR.A0D(this.A02).A04(this.A00 ? EnumC34131dQ.A1U : EnumC34131dQ.A5X);
        String strA0k = AbstractC93744aC.A0k(this.A01.getResources(), this.A00 ? 2132035435 : 2132035431);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28198DPw c28198DPw = new C28198DPw(this, ea0);
        CAf cAf = new CAf();
        cAf.A03 = str;
        cAf.A00 = iAqZ;
        cAf.A01 = iA04;
        cAf.A04 = strA0k;
        cAf.A02 = c28198DPw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cAf;
    }
}
