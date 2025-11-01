package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BkJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24718BkJ extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C23944BRv A02;
    public C29X A03;
    public MigColorScheme A04;
    public Function2 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A03;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29x.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A1G, C29962E3d.A00(this, 38), 2)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        AbstractC22354AkF.A1G(c53eA06, this.A02.A02);
        c53eA06.A0q(100.0f);
        c53eA06.A0V(1.0f);
        c53eA06.A0z(1.0f);
        AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
        if (this.A07) {
            MigColorScheme migColorScheme = this.A04;
            int iA06 = AbstractC43351vP.A06(migColorScheme.BOc(), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            Integer num = C0RG.A00;
            C29X c29xA0Q = AbstractC165637oT.A0Q(null, num, iA06, 2);
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num2 = C0RG.A0Y;
            AbstractC22353AkE.A1K(c41681s62, c2h4A0V, C61692qy.A01(C61672qw.A00(AbstractC22361AkM.A0M(c29xA0Q, AbstractC165607oQ.A0t(num2, c2gd, 1), num, 100.0f, 0), num2, 1.0f, 1), num, C28u.CENTER, 1));
            c2h4A0V.A00(new C25064Bpt(this.A01, null, null, C61692qy.A01(C61692qy.A01(null, num2, c2gd, 1), num, C28u.FLEX_END, 1), migColorScheme, this.A06, true));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
