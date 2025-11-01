package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class CXX {
    public Context A00;
    public C0X0 A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;

    public final DialogInterfaceC37358Hog A00(FbUserSession fbUserSession, E9I e9i, MigColorScheme migColorScheme, String str) {
        C18O.A1K(fbUserSession, 0, migColorScheme);
        C25658C0p c25658C0p = null;
        C25656C0n c25656C0n = ((C34331dm) C273418w.A0D(this.A02)).A03(fbUserSession, 37) ? new C25656C0n(e9i, this, this.A00.getResources().getString(2132020493)) : null;
        Context context = this.A00;
        C25657C0o c25657C0o = new C25657C0o(e9i, this, context.getResources().getString(2132020491));
        C273418w.A0G(this.A04);
        if (!AbstractC31971Xk.A00(context) && C18N.A1X(C1CO.A08(), 36320283567210665L)) {
            c25658C0p = new C25658C0p(fbUserSession, e9i, this, str, context.getResources().getString(2132020492));
        }
        List listA1E = AbstractC93734aB.A1E(new AbstractC26080CQx[]{c25656C0n, c25657C0o, c25658C0p});
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA1E);
        Iterator it = listA1E.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((AbstractC26080CQx) it.next()).A00);
        }
        String[] strArrA1b = C18N.A1b(arrayListA1R, 0);
        C273418w.A0G(this.A03);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132020494);
        c23061AwO.A0N(new DDF(listA1E, 25), strArrA1b);
        c23061AwO.A06(DBR.A00);
        return c23061AwO.A0L();
    }
}
