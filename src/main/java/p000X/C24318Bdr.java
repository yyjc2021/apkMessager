package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bdr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24318Bdr extends C1H4 {
    public FbUserSession A00;
    public AbstractC27651CzM A01;
    public MigColorScheme A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0J;
        AnonymousClass271 anonymousClass271A0Y;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, zA1b);
        c93934aXA0f.A2b(zA1b);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132019786);
        C28261DSh.A01(c2h4A0V, c93934aXA0f, this, 3);
        for (C23949BSm c23949BSm : this.A03) {
            String str = c23949BSm.A02;
            boolean z = c23949BSm.A03;
            Object obj = c23949BSm.A00;
            if (str.length() == 0) {
                anonymousClass271A0J = null;
            } else {
                C5BJ c5bjA00 = D12.A00(migColorScheme, str, "", z);
                DAl dAlA01 = DAl.A01();
                dAlA01.A08(str);
                dAlA01.A05 = c5bjA00;
                C25292Btt c25292BttA00 = C1086558m.A00(fbUserSession, c41681s62, DAl.A02(dAlA01, migColorScheme));
                C24750yX.A0C(c25292BttA00);
                C57A c57aA0V = AbstractC22364AkP.A0V(new DRG(zA1b ? 1 : 0, obj, this, z), migColorScheme);
                anonymousClass271A0J = AbstractC165617oR.A0J(C5E0.A00(fbUserSession, c25292BttA00, c57aA0V), c41681s62, AbstractC165627oS.A0V(c41681s62), C61672qw.A00(null, C0RG.A01, 0.0f, 1));
            }
            c2h4A0V.A00(anonymousClass271A0J);
            String str2 = c23949BSm.A01;
            if (str2 == null || str2.length() == 0) {
                anonymousClass271A0Y = null;
            } else {
                C29X c29xA0L = AbstractC165637oT.A0L(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), AbstractC165607oQ.A0r(zA1b ? 1 : 0, AbstractC22359AkK.A07()), zA1b ? 1 : 0, AbstractC22359AkK.A06());
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C2HE c2heA0n = AbstractC165607oQ.A0n(c2h4A0V2.A00, migColorScheme, zA1b ? 1 : 0);
                AbstractC165627oS.A1O(c2heA0n, str2);
                AbstractC93744aC.A1H(c2h4A0V2, c2heA0n);
                anonymousClass271A0Y = C2H5.A0Y(c41681s62, c2h4A0V2, c29xA0L);
            }
            c2h4A0V.A00(anonymousClass271A0Y);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
