package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Blj */
/* loaded from: classes6.dex */
public final class C24806Blj extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public BRF A02;
    public Member A03;
    public ProfileSheet A04;
    public UBW A05;
    public S2B A06;
    public MigColorScheme A07;
    public InterfaceC36401HRb A08;
    public User A09;
    public ParcelableSecondaryData A0A;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0011  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        ProfileSheet profileSheet = this.A04;
        if (profileSheet != null) {
            z = this.A03 == null;
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A07;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        InterfaceC36401HRb interfaceC36401HRb = this.A08;
        S2B s2b = this.A06;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2V(interfaceC36401HRb);
        c93934aXA0X.A2a(false);
        AbstractC22354AkF.A1W(c93934aXA0X, c2h4A0V, 2132020383);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2Q();
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132020515);
        dbaA01.A02 = migColorScheme;
        dbaA01.A0A(s2b);
        dbaA01.A05 = !z;
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0X, dbaA01.A09());
        if (z) {
            c1gbA2N = AbstractC165607oQ.A0Y(new C24981BoY(null, EnumC45781zm.A02, migColorScheme, EnumC49622Gn.CENTER, null), c41681s62, AbstractC165627oS.A0V(c41681s62), AbstractC165637oT.A0Q(AbstractC22362AkN.A0F(null), num, migColorScheme.BHB(), 2));
        } else {
            C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
            c22826AsKA05.A0J();
            C29X c29xA0I = AbstractC22362AkN.A0I(null, 8.0d, 0);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            User user = this.A09;
            ParcelableSecondaryData parcelableSecondaryData = this.A0A;
            if (profileSheet == null) {
                throw AnonymousClass001.A0O();
            }
            String str = profileSheet.A05;
            BRF brf = this.A02;
            String str2 = brf.A04;
            C0X0 c0x0 = this.A00;
            String str3 = brf.A03;
            if (str3 == null) {
                str3 = brf.A05;
            }
            UBW ubw = this.A05;
            AbstractC22360AkL.A0x(1, 2, fbUserSession, user, parcelableSecondaryData);
            C18O.A1Q(c0x0, 6, ubw);
            C25090BqJ c25090BqJ = new C25090BqJ();
            c25090BqJ.A01 = fbUserSession;
            c25090BqJ.A04 = user;
            c25090BqJ.A05 = parcelableSecondaryData;
            c25090BqJ.A07 = str;
            c25090BqJ.A03 = migColorScheme;
            c25090BqJ.A00 = c0x0;
            c25090BqJ.A06 = str2;
            c25090BqJ.A08 = str3;
            c25090BqJ.A02 = ubw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c25090BqJ);
            String str4 = brf.A06;
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s63);
            c24072BZtA05.A01.A04 = 16385;
            c24072BZtA05.A2P(2132020509);
            c24072BZtA05.A2S(migColorScheme);
            C25503Bxf c25503Bxf = c24072BZtA05.A01;
            c25503Bxf.A05 = 32;
            c25503Bxf.A0U = true;
            c24072BZtA05.A0T();
            c24072BZtA05.A0s(10.0f);
            if (str4 == null) {
                str4 = "";
            }
            C25503Bxf c25503Bxf2 = c24072BZtA05.A01;
            c25503Bxf2.A0M = str4;
            DEV dev = new DEV(fbUserSession, 3);
            List listA0t = c25503Bxf2.A0Q;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c25503Bxf2.A0Q = listA0t;
            }
            listA0t.add(dev);
            C2HE c2heA0e = AbstractC22353AkE.A0e(C24072BZt.A06(c24072BZtA05), c41681s63, c2h4A0V2, 0);
            c2heA0e.A2g(2);
            AbstractC22358AkJ.A1P(c2heA0e, AbstractC480029j.A08(c2h4A0V2, 2132020508));
            AbstractC22358AkJ.A1H(c2h4A0V2, migColorScheme, c2heA0e);
            String str5 = brf.A02;
            C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s63);
            c24073BZuA06.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            c24073BZuA06.A2X(migColorScheme);
            c24073BZuA06.A0s(20.0f);
            c24073BZuA06.A0T();
            c24073BZuA06.A2Z(AbstractC480029j.A08(c2h4A0V2, 2132020505));
            c24073BZuA06.A2P(MapboxConstants.ANIMATION_DURATION_SHORT);
            c24073BZuA06.A2b(true);
            if (str5 == null) {
                str5 = "";
            }
            c24073BZuA06.A2Y(str5);
            c24073BZuA06.A2T(new DEV(fbUserSession, 2));
            C24073BZu.A07(c2h4A0V2, c24073BZuA06);
            C2HE c2heA05 = C2H9.A05(c41681s63, 0);
            c2heA05.A2g(2);
            AbstractC22358AkJ.A1P(c2heA05, AbstractC480029j.A08(c2h4A0V2, 2132020504));
            AbstractC22358AkJ.A1H(c2h4A0V2, migColorScheme, c2heA05);
            c22826AsKA05.A2R(C2H5.A0E(c41681s62, c2h4A0V2, c29xA0I));
            c1gbA2N = c22826AsKA05.A2N();
        }
        return AbstractC165607oQ.A0Y(c1gbA2N, c41681s6, c2h4A0V, c29xA0d);
    }
}
