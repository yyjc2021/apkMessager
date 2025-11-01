package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvN */
/* loaded from: classes7.dex */
public final class C31896EvN extends C1H4 {
    public FbUserSession A00;
    public C33708FuF A01;
    public MigColorScheme A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C273418w c273418wA0c = ECF.A0c();
        AbstractC29061Hl.A06(this.A00, 68392);
        DBB dbbA00 = c27464CvYA0T.A00(c479229a.A06, this.A02);
        C33708FuF c33708FuF = this.A01;
        String str = this.A03;
        C27808D5i c27808D5i = new C27808D5i();
        C35431Grv.A00(c27808D5i, c33708FuF, 0);
        c27808D5i.A01 = str;
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132021317), AbstractC33191bS.A00(C0RG.A00));
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132021318), AbstractC33191bS.A00(C0RG.A01));
        if (C33221bV.A00()) {
            c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132021324), AbstractC33191bS.A00(C0RG.A0C));
        }
        DBB.A04(c27808D5i, dbbA00);
        if (C33221bV.A00()) {
            String strA01 = AbstractC65092x8.A01(AbstractC480329m.A00(c479229a), (C45661za) C273418w.A0D(c273418wA0c));
            C24750yX.A0C(strA01);
            dbbA00.A0L(AbstractC480029j.A09(c479229a, strA01, 2132021323));
        }
        return dbbA00.A0A();
    }
}
