package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bh4 */
/* loaded from: classes6.dex */
public final class C24517Bh4 extends C1H4 {
    public C273418w A00;
    public C26173CVz A01;
    public MigColorScheme A02;
    public String A03;
    public List A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List<BVu> list = this.A04;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        for (BVu bVu : list) {
            C58H c58hA05 = C58G.A05(c479229a.A06);
            C27549CxH c27549CxH = new C27549CxH();
            String str = bVu.A03;
            C24750yX.A0G(str, 0);
            c27549CxH.A06 = str;
            String str2 = bVu.A01;
            C24750yX.A0G(str2, 0);
            c27549CxH.A05 = str2;
            EnumC25922CJu enumC25922CJu = bVu.A00;
            EnumC25922CJu enumC25922CJu2 = EnumC25922CJu.A02;
            c27549CxH.A07 = enumC25922CJu == enumC25922CJu2 ? bVu.A04 : null;
            c27549CxH.A04 = enumC25922CJu == enumC25922CJu2 ? bVu.A02 : AbstractC480029j.A08(c479229a, 2132030373);
            MigColorScheme migColorScheme = this.A02;
            C24750yX.A0G(migColorScheme, 0);
            c27549CxH.A03 = migColorScheme;
            c27549CxH.A00 = new BTM(AbstractC480029j.A08(c479229a, 2132030365), AbstractC480029j.A08(c479229a, 2132030366), Boolean.valueOf(C18O.A1W(enumC25922CJu, enumC25922CJu2)), AbstractC76793hO.A00(130));
            EnumC25922CJu enumC25922CJu3 = EnumC25922CJu.A04;
            String strA08 = AbstractC480029j.A08(c479229a, enumC25922CJu == enumC25922CJu3 ? 2132030367 : 2132030371);
            int i = 2132030372;
            if (enumC25922CJu == enumC25922CJu3) {
                i = 2132030368;
            }
            c27549CxH.A01 = new BTM(strA08, AbstractC480029j.A08(c479229a, i));
            c27549CxH.A02 = new DPS(this, bVu);
            c58hA05.A2P(c27549CxH.A00());
            C29Y c29y = C29X.A02;
            AbstractC22360AkL.A1D(c58hA05, AbstractC22360AkL.A0V(null, C29974E3p.A00(this, bVu, 29)), C0RG.A01, C22597AoG.A00(this, 25));
            arrayListA1S.add(c58hA05.A2N());
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, C22597AoG.A00(this, 26));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!arrayListA1S.isEmpty()) {
            c2h4A0V.A00(new C24954Bo7(this.A02, AbstractC480029j.A08(c2h4A0V, 2132030370), AbstractC480029j.A08(c2h4A0V, 2132030369), C22415AlF.A00(this, 44)));
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
            Iterator it = arrayListA1S.iterator();
            while (it.hasNext()) {
                AbstractC22357AkI.A1J(c2h4A0V, it);
                AbstractC22352AkD.A1X(arrayListA1S2);
            }
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
