package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bl6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24767Bl6 extends C1H4 {
    public FbUserSession A00;
    public C26942Cm5 A01;
    public C27234Cr8 A02;
    public C27235Cr9 A03;
    public C27591CyC A04;
    public MigColorScheme A05;
    public Integer A06;
    public Long A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A05;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        Integer num = this.A06;
        Long l = this.A07;
        boolean z = this.A08;
        C27234Cr8 c27234Cr8 = this.A02;
        C27235Cr9 c27235Cr9 = this.A03;
        C27591CyC c27591CyC = this.A04;
        C24750yX.A0J(migColorScheme, num);
        AbstractC22361AkM.A0z(6, c27234Cr8, c27235Cr9, c27591CyC);
        C1088959k c1088959k = new C1088959k();
        c1088959k.A01 = c41681s6;
        c1088959k.A05 = migColorScheme;
        c1088959k.A06 = num;
        c1088959k.A07 = l;
        c1088959k.A08 = z;
        c1088959k.A02 = c27234Cr8;
        c1088959k.A03 = c27235Cr9;
        c1088959k.A04 = c27591CyC;
        c1088959k.A00 = C273518x.A00(32777);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DBB.A08(dbbA00, c1088959k);
        dbbA00.A0G(DRS.A00(this, 129), AbstractC480029j.A08(c479229a, 2132024560));
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC480029j.A08(c479229a, 2132024557);
        String strA082 = AbstractC480029j.A08(c479229a, 2132024558);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context context = c41681s6.A0C;
        dbbA00.A0L(AbstractC22360AkL.A0G(AbstractC22361AkM.A0D(context, strA08), AbstractC22352AkD.A0h(context, DFI.A01(c41681s6, fbUserSession, 41), migColorScheme, efwA0p), strA082));
        return dbbA00.A0A();
    }
}
