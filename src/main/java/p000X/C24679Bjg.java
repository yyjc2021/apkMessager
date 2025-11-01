package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bjg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24679Bjg extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public UBW A02;
    public UBW A03;
    public MigColorScheme A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A04.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0V = AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2);
        Integer num2 = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22360AkL.A0T(C61672qw.A00(c29xA0V, num2, 1.0f, 1), zA1b ? 1 : 0, AbstractC480029j.A01(c479229a)), num2, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, this.A04);
        dbbA00.A0J(this.A03, AbstractC480029j.A08(c2h4A0V, 2132025499), this.A06);
        Context context = c41681s62.A0C;
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132025501);
        c0dkA0H.A03(" ");
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        c0dkA0H.A05(AbstractC165627oS.A0p().A01(context, new ViewOnClickListenerC27922DEv(3, context, fbUserSession, AbstractC22354AkF.A0T(), C273318u.A00(67996)), migColorScheme, num), 33);
        AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132025502);
        c0dkA0H.A01();
        dbbA00.A0L(c0dkA0H.A00());
        if (this.A06) {
            dbbA00.A0J(this.A01, AbstractC480029j.A08(c2h4A0V, 2132025503), this.A05);
            dbbA00.A0C(2132025500);
        }
        if (this.A06) {
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA00, c2h4A0V, 2132025498);
            MigColorScheme migColorScheme2 = this.A04;
            C24750yX.A0G(migColorScheme2, zA1b ? 1 : 0);
            c27858DAoA00.A03 = AbstractC22601AoK.A01(EnumC45771zl.SIZE_24, migColorScheme2, "");
            c27858DAoA00.A06(this.A02);
            C27858DAo.A01(dbbA00, c27858DAoA00);
        }
        return DBB.A00(c41681s6, c2h4A0V, c29xA0R, dbbA00);
    }
}
