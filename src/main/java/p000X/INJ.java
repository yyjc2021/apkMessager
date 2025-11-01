package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes8.dex */
public final class INJ extends C1H4 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A05;
        C40602JKt c40602JKt = null;
        if (str.length() != 0) {
            String str2 = this.A03;
            if (str2.length() != 0) {
                C2JG c2jgA00 = C2JB.A00(c479229a, C43429KfK.A00);
                C2JG c2jgA002 = C2JB.A00(c479229a, C43428KfJ.A00);
                C2JG c2jgA003 = C2JB.A00(c479229a, C43430KfL.A00);
                C2JG c2jgA004 = C2JB.A00(c479229a, C43431KfM.A00);
                C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 49521);
                C2JI.A00(c479229a, new L8D(9, new C35959H8x(0, c2jgA00, this, c273418wA01, c2jgA002, c2jgA004, c2jgA003), c273418wA01, this), new Object[]{AnonymousClass001.A0S()});
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s62 = c2h4A0V.A00;
                I1F i1fA00 = JCK.A00(c41681s62);
                i1fA00.A0u(str);
                i1fA00.A0t(StringFormatUtil.formatStrLocaleSafe("Expected\n- %s: %s", str2, this.A06));
                i1fA00.A0v(AbstractC165627oS.A1Y(c2jgA003) ? null : StringFormatUtil.formatStrLocaleSafe("Current\n- %s: %s", c2jgA00.A00(), c2jgA002.A00()));
                C41550JjS c41550JjS = C41550JjS.A00;
                SY2 sy2 = AbstractC165627oS.A1Y(c2jgA003) ? SY2.A5E : SY2.A6c;
                EnumC41571rt enumC41571rt = AbstractC165627oS.A1Y(c2jgA003) ? EnumC41571rt.A1G : EnumC41571rt.A0z;
                C24750yX.A0G(c41550JjS, 1);
                AbstractC42040JuP.A0F(sy2, i1fA00, enumC41571rt, c41681s62);
                if (!AbstractC165627oS.A1Y(c2jgA003)) {
                    I0O i0oA04 = AbstractC42040JuP.A04(c41681s62);
                    i0oA04.A0t(AbstractC165627oS.A1Y(c2jgA004) ? "Overriding" : "Override");
                    i0oA04.A0A = !AbstractC165627oS.A1Y(c2jgA004);
                    AbstractC42040JuP.A0H(i0oA04, new HTP(0, c2jgA002, c2jgA00, c2jgA004, this, c2h4A0V, c2jgA003));
                    c40602JKt = new C40602JKt(i0oA04);
                }
                i1fA00.A05 = c40602JKt;
                AbstractC42040JuP.A0C(JIP.A00, i1fA00, c2h4A0V);
                return C2H5.A03(c41681s6, c2h4A0V);
            }
        }
        return null;
    }
}
