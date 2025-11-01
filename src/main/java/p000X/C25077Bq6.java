package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.threadfull.model.CommunityMessagingThreadFullData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bq6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25077Bq6 extends C1H4 {
    public static final CallerContext A08;
    public static final C53F A09;
    public FbUserSession A00;
    public CommunityMessagingThreadFullData A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;

    static {
        C53G c53gA0P = AbstractC165627oS.A0P();
        ((HTF) c53gA0P).A05 = C53U.A01(32.0f, 32.0f, 32.0f, 32.0f);
        A09 = AbstractC22352AkD.A0G(c53gA0P);
        A08 = CallerContext.A0B("CommunityMessagingThreadFullBottomSheetComponent");
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0P;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6A0N);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        CommunityMessagingThreadFullData communityMessagingThreadFullData = this.A01;
        String str = this.A05;
        Uri uriA00 = communityMessagingThreadFullData.A00();
        C24750yX.A0C(uriA00);
        C29X c29xA0N = AbstractC22362AkN.A0N(null, AbstractC165607oQ.A02(enumC45451zD), 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
        c53eA0L.A2T(A08);
        c53eA0L.A0p(60.0f);
        c53eA0L.A0a(60.0f);
        c53eA0L.A2P(uriA00);
        c53eA0L.A2R(A09);
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V2);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(C2H5.A0E(c41681s6, c2h4A0V2, c29xA0N), c41681s6);
        C41681s6 c41681s62 = c2h4A0O.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
        AbstractC22358AkJ.A1T(c2heA0p, str);
        c2heA0p.A2g(2);
        c2heA0p.A2p(this.A02);
        c2heA0p.A2Q();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        AbstractC165617oR.A1C(c2heA0p, enumC45451zD2);
        AbstractC165627oS.A1G(c2heA0p.A2N(), c41681s62, c2h4A0V3, c2h4A0O);
        AbstractC22353AkE.A1I(c41681s6, c2h4A0O, c2h4A0V);
        String str2 = this.A04;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V4, 0);
        AbstractC22358AkJ.A1R(c2heA0p2, str2);
        AbstractC93744aC.A1E(c2heA0p2, AbstractC22356AkH.A0P(this.A02, c2heA0p2));
        AbstractC165617oR.A1G(c2heA0p2, EnumC45451zD.A06);
        AbstractC93744aC.A1D(c2heA0p2, EnumC45451zD.A04);
        c2heA0p2.A2g(5);
        AbstractC165627oS.A1G(c2heA0p2.A2N(), c41681s6, c2h4A0V4, c2h4A0V);
        String str3 = this.A03;
        Function0 function0 = this.A06;
        if (str3 == null || function0 == null) {
            c1gbA0P = AbstractC22352AkD.A0P();
        } else {
            C29X c29xA0S = AbstractC165637oT.A0S(null, C0RG.A00, C28u.FLEX_END);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
            C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V5.A00);
            c22824AsIA05.A2T(str3);
            c22824AsIA05.A2R(this.A02);
            AbstractC22362AkN.A1N(c22824AsIA05, enumC45451zD2, enumC45451zD);
            c22824AsIA05.A01.A03 = DFI.A01(function0, this, 20);
            c1gbA0P = AbstractC165607oQ.A0Y(c22824AsIA05.A2N(), c41681s6, c2h4A0V5, c29xA0S);
        }
        c22826AsKA05.A2R(AbstractC165607oQ.A0Y(c1gbA0P, c41681s6A0N, c2h4A0V, c29xA00));
        return c22826AsKA05.A2N();
    }
}
