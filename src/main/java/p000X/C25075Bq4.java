package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.user.model.User;

/* renamed from: X.Bq4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25075Bq4 extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("GIFNoteBubbleComponent");
    public FbUserSession A00;
    public MigColorScheme A01;
    public GIFMetadata A02;
    public EB2 A03;
    public EBA A04;
    public User A05;
    public Integer A06;
    public String A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean zA1S = AnonymousClass001.A1S(this.A04);
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C28u c28u2 = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u2, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (zA1S) {
            AbstractC22353AkE.A1K(c2h4A0V.A00, c2h4A0V, AbstractC165637oT.A0J(null, 60.0d, 0));
        }
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s62);
        User user = this.A05;
        c53402ZqA0g.A2S(user.A0n);
        c53402ZqA0g.A2R(this.A01);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A00);
        c53402ZqA0g.A1o(c28u2);
        if (this.A03 != null) {
            c53402ZqA0g.A2L(AbstractC480029j.A09(c2h4A0V, AbstractC22358AkJ.A0y(user), 2132029291));
            c53402ZqA0g.A01.A03 = AbstractC165607oQ.A0b(C29976E3r.A01(this, 10));
        }
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
        long jA05 = zA1S ? AbstractC22352AkD.A05(C27843D9i.A00(AbstractC480329m.A00(c2h4A0V))) : AbstractC165627oS.A0D();
        Integer num2 = C0RG.A0j;
        C29X c29xA00 = C61682qx.A00(null, num2, 1, jA05);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29x = C81613qa.A0C;
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C22449Alp c22449Alp = new C22449Alp(23, c2h4A0V2, this);
        C29X c29xA0U = C29X.A02;
        String str = this.A07;
        if (str != null) {
            c29xA0U = AbstractC165637oT.A0U(null, str, 0);
        }
        c2h4A0V2.A00(new C81613qa(fbUserSession2, null, AbstractC165607oQ.A0d(c29xA0U != c29xA0U ? c29xA0U : null, AbstractC165607oQ.A0t(num2, Integer.valueOf(EnumC49692Gu.A06.asInt), 0)), migColorScheme, null, c28u2, enumC49622Gn, false, num, null, C29976E3r.A01(this, 9), c22449Alp));
        if (zA1S) {
            C79063lu c79063luA05 = C79053lt.A05(c2h4A0V2.A00);
            c79063luA05.A2R(this.A00);
            AbstractC22356AkH.A1K(c79063luA05);
            c79063luA05.A0p(22.0f);
            c79063luA05.A0a(22.0f);
            c79063luA05.A2Y(this.A01);
            c79063luA05.A2V(EnumC41021qm.A0H);
            c79063luA05.A2W(EnumC50162Iu.A0C);
            c79063luA05.A0R();
            c79063luA05.A1v(AnonymousClass277.END, -6.0f);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            c79063luA05.A1v(anonymousClass277, -22.0f);
            AbstractC22356AkH.A1L(c79063luA05, C29976E3r.A01(this, 8));
            c79063luA05.A1s(anonymousClass277, 16.0f);
            AbstractC22353AkE.A1P(c79063luA05, c2h4A0V2, 2132031577);
            AbstractC22353AkE.A1L(c2h4A0V2, c79063luA05);
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0H(c41681s6, c2h4A0V, c29xA0d, null, null, c28u, enumC49622Gn, null, true);
    }
}
