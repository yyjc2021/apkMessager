package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24849BmQ extends C1H4 {
    public FbUserSession A00;
    public MessengerStoryViewerLoggerData A01;
    public D8M A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public C0WF A09;
    public C0WF A0A;
    public C0WF A0B;
    public C0WF A0C;
    public C0WF A0D;
    public C0WF A0E;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0H;
        C24750yX.A0G(c479229a, 0);
        AbstractC26042CPl abstractC26042CPl = (AbstractC26042CPl) AbstractC51082Nu.A00(c479229a, this.A0E);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C0WF c0wf = this.A0A;
        C0WF c0wf2 = this.A0D;
        Function0 function0 = this.A05;
        Function0 function02 = this.A06;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(migColorScheme, c0wf, c0wf2, function0, function02);
        C24615Bie c24615Bie = new C24615Bie();
        c24615Bie.A00 = fbUserSession;
        c24615Bie.A01 = migColorScheme;
        c24615Bie.A04 = c0wf;
        c24615Bie.A05 = c0wf2;
        c24615Bie.A02 = function0;
        c24615Bie.A03 = function02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24615Bie);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(344.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (C24750yX.areEqual(abstractC26042CPl, C25689C4k.A00)) {
            c1gbA0H = new C24936Bnp(null, EnumC45781zm.A02, this.A03, Float.valueOf(24.0f));
        } else if (abstractC26042CPl instanceof C25688C4i) {
            C28u c28u = C28u.CENTER;
            C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, AbstractC22356AkH.A06()), 0, AbstractC165627oS.A0E());
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            String str = ((C25688C4i) abstractC26042CPl).A00;
            if (str != null) {
                C53402Zq c53402ZqA05 = C53382Zo.A05(c2h4A0V3.A00);
                c53402ZqA05.A2P(this.A00);
                c53402ZqA05.A2S(C18N.A0a(str));
                c53402ZqA05.A2R(this.A03);
                c53402ZqA05.A2Q(AbstractC53282Ze.A0B);
                c53402ZqA05.A01.A09 = EnumC53392Zp.A04;
                c53402ZqA05.A0Z(0.6f);
                c53402ZqA05.A1o(c28u);
                AbstractC22354AkF.A1N(c2h4A0V3, c53402ZqA05);
            }
            C29X c29xA0O = AbstractC165637oT.A0O(null, num, 12.0d, 0);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            AbstractC22355AkG.A1K(c41681s64, c2h4A0V3, c29xA0O);
            C2HE c2heA05 = C2H9.A05(c41681s64, 0);
            AbstractC22356AkH.A1N(c2heA05, 2132018022);
            c2heA05.A2p(this.A03);
            c2heA05.A2S();
            c2heA05.A2M(false);
            AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
            c1gbA0H = C2H5.A07(c41681s63, c2h4A0V3, c29xA0K);
        } else if (C24750yX.areEqual(abstractC26042CPl, C4j.A00)) {
            MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = this.A01;
            if (messengerStoryViewerLoggerData != null) {
                C34351GJl.A00(EnumC81693qi.A1m, C2KN.A05, C2KO.A04, C2KS.A06, null, D8M.A01(this.A02), messengerStoryViewerLoggerData);
            }
            C29X c29xA0K2 = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, AbstractC22356AkH.A06()), 0, AbstractC165627oS.A0E());
            C41681s6 c41681s65 = c2h4A0V2.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, 0);
            AbstractC22356AkH.A1N(c2heA0p, 2132018023);
            c2heA0p.A2S();
            c2heA0p.A2p(this.A03);
            c2heA0p.A2M(false);
            AbstractC93744aC.A1H(c2h4A0V4, c2heA0p);
            c1gbA0H = C2H5.A07(c41681s65, c2h4A0V4, c29xA0K2);
        } else {
            if (!C24750yX.areEqual(abstractC26042CPl, C25690C4l.A00)) {
                throw C18N.A16();
            }
            C41681s6 c41681s66 = c2h4A0V2.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
            MigColorScheme migColorScheme2 = this.A03;
            C0WF c0wf3 = this.A0C;
            int iA0A = AbstractC165627oS.A0A(migColorScheme2, c0wf3, 2);
            C24250Bcl c24250Bcl = new C24250Bcl();
            c24250Bcl.A00 = fbUserSession;
            c24250Bcl.A01 = migColorScheme2;
            c24250Bcl.A02 = c0wf3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V5.A00(c24250Bcl);
            C0WF c0wf4 = this.A0B;
            Function1 function1 = this.A08;
            D8M d8m = this.A02;
            MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2 = this.A01;
            Function0 function03 = this.A07;
            AbstractC22361AkM.A0y(iA0A, c0wf4, function1, d8m);
            C24750yX.A0G(function03, 7);
            C24685Bjm c24685Bjm = new C24685Bjm();
            c24685Bjm.A00 = fbUserSession;
            c24685Bjm.A03 = migColorScheme2;
            c24685Bjm.A06 = c0wf4;
            c24685Bjm.A05 = function1;
            c24685Bjm.A02 = d8m;
            c24685Bjm.A01 = messengerStoryViewerLoggerData2;
            c24685Bjm.A04 = function03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0H = AbstractC165617oR.A0H(c24685Bjm, c41681s66, c2h4A0V5);
        }
        AbstractC22358AkJ.A1D(c1gbA0H, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165637oT.A0O(null, num, 64.0d, 0), AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0B());
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V6.A00(new C25080Bq9(C29959E3a.A00(this, 5), null, EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V6, 2132018020), null, !AbstractC22359AkK.A1b(this.A09)));
        return AbstractC165617oR.A0H(C2H5.A0D(c41681s62, c2h4A0V6, c29xA0L), c41681s6, c2h4A0V);
    }
}
