package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BfF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24404BfF extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C0DK c0dk;
        C24750yX.A0G(c479229a, 0);
        String str = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        if (str != null) {
            c0dk = new C0DK(resourcesA0E);
            c0dk.A02(2132019928);
            c0dk.A07("[violation_description]", str);
        } else {
            c0dk = new C0DK(resourcesA0E);
            c0dk.A02(2132019929);
        }
        String strA08 = AbstractC480029j.A08(c479229a, 2132019930);
        String str2 = this.A02;
        if (str2 == null) {
            str2 = "https://www.facebook.com/communitystandards";
        }
        C99o c99o = new C99o(str2);
        c99o.A02 = true;
        c99o.A03 = false;
        MigColorScheme migColorScheme = this.A01;
        c99o.A00 = migColorScheme.AwF();
        c0dk.A06(c99o, "[learn_more]", strA08, 33);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1R(c2heA05, c0dk.A00());
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AbstractC93744aC.A1E(c2heA05, EnumC45451zD.A04);
        AbstractC165617oR.A1H(c2heA05, EnumC45451zD.A03);
        return c2heA05.A2N();
    }
}
