package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bm1 */
/* loaded from: classes6.dex */
public final class C24824Bm1 extends C1H4 {
    public SpannableString A00;
    public FbUserSession A01;
    public C273418w A02;
    public BT9 A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0A;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A04.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, new ECa(this, 11));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2X(this.A09);
        AbstractC22357AkI.A1M(this.A04, c93934aXA05, zA1b);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, (InterfaceC36401HRb) this.A03.A01);
        if (this.A03.A05) {
            C29X c29xA0F = AbstractC22362AkN.A0F(null);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            BZP bzpA05 = C25452Bwq.A05(c2h4A0V2.A00);
            bzpA05.A2Q(this.A01);
            bzpA05.A2P();
            bzpA05.A0G();
            bzpA05.A2R(this.A04);
            c1gbA0A = AbstractC22355AkG.A0I(bzpA05.A2N(), c41681s62, c2h4A0V2, c29xA0F);
        } else {
            DBB dbbA00 = ((C27464CvY) C273418w.A0D(this.A02)).A00(c41681s62, this.A04);
            int i = D9Y.A01;
            LightColorScheme.A00();
            SpannableString spannableString = this.A00;
            C24750yX.A0G(spannableString, zA1b ? 1 : 0);
            int iA01 = AbstractC22353AkE.A01();
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            int iA00 = enumC45451zD.A00();
            int iA002 = enumC45451zD.A00();
            MigColorScheme migColorScheme = this.A04;
            C24750yX.A0G(migColorScheme, zA1b ? 1 : 0);
            DBB.A08(dbbA00, D9Y.A01(migColorScheme, spannableString, iA00, iA01, iA002));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            String str = this.A08;
            C24750yX.A0G(str, zA1b ? 1 : 0);
            arrayListA0t.add(C27312CsS.A00(str, "", "OFF", true));
            String str2 = this.A0B;
            String str3 = this.A0A;
            C24750yX.A0G(str2, zA1b ? 1 : 0);
            C24750yX.A0G(str3, 1);
            arrayListA0t.add(C27312CsS.A00(str2, str3, "SAFE_WEBSITE_BROWSING", true));
            String str4 = this.A06;
            String str5 = this.A05;
            C24750yX.A0G(str4, zA1b ? 1 : 0);
            C24750yX.A0G(str5, 1);
            arrayListA0t.add(C27312CsS.A00(str4, str5, "ADVANCED_SAFE_WEBSITE_BROWSING", true));
            String strName = ((EnumC122555pn) this.A03.A02).name();
            DQG dqg = new DQG(this, 5);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                C27312CsS c27312CsS = (C27312CsS) it.next();
                c27312CsS.A03 = Objects.equal(strName, c27312CsS.A02);
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            DBB.A05(dqg, dbbA00, immutableListA0d);
            c1gbA0A = dbbA00.A0A();
        }
        return AbstractC165607oQ.A0Y(c1gbA0A, c41681s6, c2h4A0V, c29xA0Y);
    }
}
