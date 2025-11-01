package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Lm */
/* loaded from: classes5.dex */
public final class C195919Lm extends C1H4 {
    public Uri A00;
    public FbUserSession A01;
    public AbstractC90674Kz A02;
    public C1GB A03;
    public C28u A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(68570);
        AbstractC90674Kz abstractC90674Kz = this.A02;
        AbstractC480329m.A00(c479229a);
        C136286aA c136286aA = (C136286aA) AbstractC93744aC.A0e(abstractC90674Kz, 65929);
        Object objA00 = C2J4.A00(c479229a, new C187438rn(46, c136286aA, this), new Object[0]);
        String str = this.A05;
        C2JI.A00(c479229a, new C187348rc(42, objA00, c273418wA00, this), new Object[]{str});
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC165637oT.A0I(AbstractC165647oU.A0P(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A00, 0, Double.doubleToRawLongBits(130.0d)), -13.0d, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1I(new C9O0(str, this.A00), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0I);
        C26T c26tA0O = C2H5.A0O(c41681s6, c2h4A0V, null, enumC49622Gn);
        C28u c28u = this.A04;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C1GB c1gb = this.A03;
        List listA07 = C24750yX.A07(c26tA0O);
        AbstractC93764aE.A0j(1, c1gb, str, c136286aA);
        C9L5 c9l5 = new C9L5();
        c9l5.A00 = c1gb;
        c9l5.A02 = str;
        c9l5.A01 = c136286aA;
        c9l5.A03 = listA07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c9l5);
        return C2H5.A0P(c41681s6, c2h4A0V2, c28u);
    }
}
