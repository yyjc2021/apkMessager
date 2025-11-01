package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.BoE */
/* loaded from: classes6.dex */
public final class C24961BoE extends C1H4 {
    public final C89744Gn A00;
    public final FbUserSession A01;
    public final SY2 A02;
    public final String A03;

    public C24961BoE(FbUserSession fbUserSession, SY2 sy2, C89744Gn c89744Gn, String str) {
        C18P.A1J(fbUserSession, str);
        this.A01 = fbUserSession;
        this.A00 = c89744Gn;
        this.A03 = str;
        this.A02 = sy2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165647oU.A0P(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), num, 0, AbstractC22358AkJ.A07());
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC22354AkF.A0b(new IRI(this.A02, EnumC40081Izv.FILLED, null, EnumC39925Ix8.A06, EnumC40015Iye.A05, new C40711JPe(this.A03, C29976E3r.A01(this, 25)), num, true), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0P);
    }
}
