package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Date;
import java.util.Iterator;

/* renamed from: X.Evv */
/* loaded from: classes7.dex */
public final class C31929Evv extends C1H4 {
    public FbUserSession A00;
    public BTF A01;
    public C33726Fub A02;
    public C31747Erm A03;
    public MigColorScheme A04;
    public InterfaceC36401HRb A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        String strA09;
        StringBuilder sbA0k;
        int i2;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C40321pS c40321pS = (C40321pS) AbstractC22355AkG.A0q(c479229a, 16689);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A04;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A00, new C480229l(migColorScheme.BHB()), 2));
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        InterfaceC36401HRb interfaceC36401HRb = this.A05;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A00.A00, false);
        c93934aXA0X.A1m(null);
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2V(interfaceC36401HRb);
        c93934aXA0X.A2X(AbstractC480029j.A08(c2h4A00, 2132020484));
        c93934aXA0X.A2T(migColorScheme);
        c2h4A00.A00(c93934aXA0X.A2N());
        BTF btf = this.A01;
        C33726Fub c33726Fub = this.A02;
        C31747Erm c31747Erm = this.A03;
        boolean z = c31747Erm.A01;
        if (z) {
            i = 2132020472;
            Date date = c31747Erm.A00;
            if (date == null) {
                strA09 = AbstractC480029j.A08(c2h4A00, 2132020471);
            } else {
                String strA03 = c40321pS.A03(AbstractC93734aB.A07(date.getTime()));
                C24750yX.A0C(strA03);
                strA09 = AbstractC480029j.A09(c2h4A00, strA03, 2132020470);
            }
        } else {
            i = 2132020473;
            strA09 = "";
        }
        DBB.A03(null, dbbA00, Gv5.A03(c33726Fub, 19), strA09, AbstractC480029j.A08(c2h4A00, i), 0L, true, !z);
        dbbA00.A0B();
        if (!c31747Erm.A01 && btf != null) {
            String strA08 = AbstractC480029j.A08(c2h4A00, 2132020479);
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
            C24750yX.A0D(interfaceC90634Ku);
            dbbA00.A03.add((Object) new C1086258j(null, null, interfaceC90634Ku, null, migColorScheme, strA08, null, null, null, 1, strA08.hashCode(), true));
            C27808D5i c27808D5i = new C27808D5i();
            c27808D5i.A03(new C35430Gru(btf, c33726Fub, 0));
            int i3 = btf.A00;
            c27808D5i.A01 = Integer.valueOf(i3);
            Iterator itA10 = AbstractC22353AkE.A10(btf.A01);
            while (itA10.hasNext()) {
                IFC ifc = (IFC) itA10.next();
                c27808D5i.A06(AbstractC480029j.A08(c2h4A00, ifc.A01), Integer.valueOf(ifc.A00));
            }
            DBB.A04(c27808D5i, dbbA00);
            String strA082 = AbstractC480029j.A08(c2h4A00, 2132020478);
            if (i3 == 0) {
                sbA0k = AnonymousClass001.A0k();
                i2 = 2132020474;
            } else if (i3 == 1) {
                sbA0k = AnonymousClass001.A0k();
                i2 = 2132020476;
            } else if (i3 != 2) {
                if (i3 == 3) {
                    sbA0k = AnonymousClass001.A0k();
                    i2 = 2132020475;
                }
                dbbA00.A0L(strA082);
            } else {
                sbA0k = AnonymousClass001.A0k();
                i2 = 2132020477;
            }
            sbA0k.append(AbstractC480029j.A08(c2h4A00, i2));
            sbA0k.append(' ');
            strA082 = AnonymousClass001.A0e(strA082, sbA0k);
            dbbA00.A0L(strA082);
        }
        return DBB.A00(c41681s6, c2h4A00, c29xA0d, dbbA00);
    }
}
