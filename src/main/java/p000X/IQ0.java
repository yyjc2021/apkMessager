package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ0 extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("InstantAvatarNuxComponent");
    public FbUserSession A00;
    public Integer A01;
    public Integer A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C61682qx c61682qxA0s;
        C1GB c1gbA0F;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43476Kg5.A00);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320068816879592L);
        C41681s6 c41681s6 = c479229a.A06;
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0t(AbstractC480029j.A08(c479229a, zA1X ? 2132024225 : 2132024236));
        AbstractC42040JuP.A0H(i0oA04, new C187868si(this, 40));
        i0oA04.A0A = AbstractC165627oS.A1Y(c2jgA00);
        i0oA04.A0l("actionTryIt");
        ((I1C) i0oA04).A03 = EnumC39945IxS.A02;
        I0O i0oA042 = AbstractC42040JuP.A04(c41681s6);
        i0oA042.A0t(AbstractC480029j.A08(c479229a, zA1X ? 2132024226 : 2132024231));
        AbstractC42040JuP.A0H(i0oA042, new C187868si(this, 41));
        i0oA042.A0l("actionNotMine");
        ((I1C) i0oA042).A03 = EnumC39945IxS.A06;
        i0oA042.A0V(1.0f);
        long jA04 = AbstractC165617oR.A04();
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C187868si c187868si = new C187868si(this, 38);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c187868si);
        C187868si c187868si2 = new C187868si(this, 39);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(c29xA0Y, num2, c187868si2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num3 = this.A02;
        C29X c29xA00 = null;
        if (num3 == num2) {
            long jA0C = AbstractC36440HSv.A0C();
            long jA08 = AbstractC22358AkJ.A08();
            c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, jA0C);
            c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0D, 0, jA08);
        } else {
            c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0H, 0, AbstractC165627oS.A0G());
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA00, c61682qxA0s);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C50888OgQ c50888OgQ = new C50888OgQ(c2jgA00, 23);
        int i = num3 == num2 ? 76 : 60;
        Integer num4 = this.A01;
        AbstractC22360AkL.A1N(fbUserSession, num4);
        C24977BoU c24977BoU = new C24977BoU();
        c24977BoU.A01 = fbUserSession;
        c24977BoU.A03 = c50888OgQ;
        c24977BoU.A00 = i;
        c24977BoU.A02 = num4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24977BoU);
        int i2 = num3 == num2 ? -14 : -11;
        C38513IOg c38513IOg = new C38513IOg();
        c38513IOg.A01 = i;
        c38513IOg.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c38513IOg);
        c2h4A0V.A00(C2H5.A0k(c41681s62, c2h4A0V2, c29xA0d, c28u, c28u, null));
        I1A i1aA00 = AbstractC40400JCr.A00(c41681s62);
        i1aA00.A00 = EnumC39791Iuy.A03;
        i1aA00.A09 = AbstractC480029j.A08(c2h4A0V, 2132024235);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132024234);
        Object objA01 = C272118f.A01(3);
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
        c0dkA0H.A02(zA1X ? 2132024233 : 2132024232);
        c0dkA0H.A06(new C37178Hjw(6, objA01, this, c41681s62), "privacy_notice", strA08, 33);
        i1aA00.A08 = c0dkA0H.A00();
        if (num3 != num) {
            C41921Jrm c41921JrmA00 = C41921Jrm.A00();
            c41921JrmA00.A06(EnumC41571rt.A1X);
            C41921Jrm.A01(c41921JrmA00, i1aA00.A0G);
        }
        i1aA00.A0q(Layout.Alignment.ALIGN_CENTER);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        i1aA00.A0e(anonymousClass277, 20.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        i1aA00.A0e(anonymousClass2772, 6.0f);
        i1aA00.A0e(AnonymousClass277.BOTTOM, 4.0f);
        CallerContext callerContext = A07;
        AbstractC42040JuP.A0C(callerContext, i1aA00, c2h4A0V);
        if (num3 == num2 || zA1X) {
            C29X c29xA0Z = AbstractC22362AkN.A0Z(C61672qw.A00(null, num, 100.0f, 0), AbstractC22353AkE.A0n(0, AbstractC165627oS.A0G()), 0, AbstractC165617oR.A06());
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            EnumC39912Iwv enumC39912Iwv = EnumC39912Iwv.A03;
            ((I1C) i0oA04).A04 = enumC39912Iwv;
            i0oA04.A0e(anonymousClass277, 16.0f);
            AbstractC42040JuP.A0C(callerContext, i0oA04, c2h4A0V3);
            ((I1C) i0oA042).A04 = enumC39912Iwv;
            i0oA042.A0e(anonymousClass277, 16.0f);
            i0oA042.A0e(anonymousClass2772, 8.0f);
            AbstractC42040JuP.A0C(callerContext, i0oA042, c2h4A0V3);
            c1gbA0F = C2H5.A0F(c41681s62, c2h4A0V3, c29xA0Z);
        } else {
            C29X c29xA002 = C61682qx.A00(C61672qw.A00(null, num, 100.0f, 0), C0RG.A0H, 0, AbstractC165617oR.A06());
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
            AbstractC37931I1b.A02(i0oA04).A0q(0.5f);
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
            i0oA04.A0e(anonymousClass2773, 12.0f);
            AnonymousClass277 anonymousClass2774 = AnonymousClass277.END;
            i0oA04.A0e(anonymousClass2774, 4.0f);
            AbstractC42040JuP.A0C(callerContext, i0oA04, c2h4A0V4);
            AbstractC37931I1b.A02(i0oA042).A0q(0.5f);
            i0oA042.A0e(anonymousClass2773, 4.0f);
            i0oA042.A0e(anonymousClass2774, 12.0f);
            AbstractC42040JuP.A0C(callerContext, i0oA042, c2h4A0V4);
            c1gbA0F = C2H5.A0Y(c41681s62, c2h4A0V4, c29xA002);
        }
        return new C22828AsM(AbstractC36439HSu.A0R(c1gbA0F, c41681s6, c2h4A0V, c29xA0Y2), null, null, null, null, null, jA04, jA04, false, true, false, false, true, true);
    }
}
