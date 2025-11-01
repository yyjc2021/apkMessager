package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes8.dex */
public final class IK5 extends C1H4 {
    public FbUserSession A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0f(c29xA00, num, mobileConfigUnsafeContext.Ac4(72343548666062865L) ? -14342360 : mobileConfigUnsafeContext.Ac4(72343548666128402L) ? -13421772 : AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A0X)), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(new IRE(AbstractC40402JCt.A00(SY2.AL1), EnumC40079Izt.SIZE_20, EnumC40081Izv.OUTLINE, EnumC41571rt.A1W, null, EnumC39822IvT.A03));
        Context contextA00 = AbstractC480329m.A00(c2h4A0V2);
        C1BN.A0A();
        c2h4A0V2.A00(new FDSText(EnumC41571rt.A1Z, HTO.A00((HTO) HTO.A00.A0P(c28u), AbstractC22352AkD.A0f(AbstractC165627oS.A0G())), EnumC39850Ivv.A06, null, null, C18N.A0t(contextA00, C18N.A1X(C1CO.A03(), 72341641703071109L) ? 2132022794 : 2132022793)));
        c2h4A0V2.A00(new C38567IQi(SY2.AHy, null, EnumC39762IuV.A03, EnumC39829Iva.A07, num2, C18N.A0t(AbstractC480329m.A00(c2h4A0V2), 2132019083), C43846KmI.A00, true));
        return AbstractC22354AkF.A0b(C2H5.A01(c41681s62, c2h4A0V2), c41681s6, c2h4A0V, c29xA01);
    }
}
