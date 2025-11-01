package p000X;

import android.R;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Evw */
/* loaded from: classes7.dex */
public final class C31930Evw extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC163577kg A02;
    public InterfaceC162297iV A03;
    public UBW A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(AbstractC165627oS.A0o(this.A01));
        String str = this.A05;
        c1083656wA0c.A08(str);
        c1083656wA0c.A02 = this.A03;
        InterfaceC163577kg interfaceC163577kg = this.A02;
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C1GB c1gbAJh = interfaceC163577kg.AJh(fbUserSession, c41681s6, c1083656wA0c.A00());
        C24750yX.A0C(c1gbAJh);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A01, "android.widget.Button", 0);
        if (str != null) {
            c29xA0V = C61692qy.A01(c29xA0V, C0RG.A0N, str, 0);
        }
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA0V, C0RG.A00, AbstractC480029j.A06(c479229a, R.attr.selectableItemBackground), 2), C0RG.A1G, new C22819AsD(this, 16), 2);
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(c1gbAJh);
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA01);
    }
}
