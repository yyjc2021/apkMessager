package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bef */
/* loaded from: classes6.dex */
public final class C24368Bef extends C1H4 {
    public FbUserSession A00;
    public C23882BPj A01;
    public C26884Cl8 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        String strA08;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A03;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        C23882BPj c23882BPj = this.A01;
        int i2 = c23882BPj.A00;
        int i3 = c23882BPj.A01;
        int i4 = c23882BPj.A02;
        C24750yX.A0G(migColorScheme, 1);
        C1089759s c1089759s = new C1089759s();
        c1089759s.A03 = migColorScheme;
        c1089759s.A02 = i2;
        c1089759s.A00 = i3;
        c1089759s.A01 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DBB.A08(dbbA00, c1089759s);
        dbbA00.A0B();
        C27808D5i c27808D5i = new C27808D5i();
        C27808D5i.A00(c27808D5i, this, 2);
        c27808D5i.A01 = this.A01.A03;
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132022169), EnumC25942CKo.A03);
        c27808D5i.A06(AbstractC480029j.A08(c479229a, 2132022167), EnumC25942CKo.A02);
        dbbA00.A0M(AbstractC480029j.A08(c479229a, 2132022166));
        DBB.A04(c27808D5i, dbbA00);
        dbbA00.A0A();
        int iOrdinal = this.A01.A03.ordinal();
        if (iOrdinal == 0) {
            i = 2132022170;
        } else {
            if (iOrdinal != 1) {
                strA08 = "";
                dbbA00.A0L(strA08);
                return dbbA00.A0A();
            }
            i = 2132022168;
        }
        strA08 = AbstractC480029j.A08(c479229a, i);
        dbbA00.A0L(strA08);
        return dbbA00.A0A();
    }
}
