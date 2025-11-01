package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bon, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24996Bon extends C1H4 {
    public final FbUserSession A00;
    public final C23923BRa A01;
    public final C26995Cmx A02;
    public final CSj A03;
    public final MigColorScheme A04;

    public C24996Bon(FbUserSession fbUserSession, C23923BRa c23923BRa, C26995Cmx c26995Cmx, CSj cSj, MigColorScheme migColorScheme) {
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, cSj, c26995Cmx);
        this.A00 = fbUserSession;
        this.A04 = migColorScheme;
        this.A03 = cSj;
        this.A02 = c26995Cmx;
        this.A01 = c23923BRa;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        C27827D8j c27827D8j = C27827D8j.A00;
        C41681s6 c41681s6 = c479229a.A06;
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num2, zA1b ? 1 : 0, c27827D8j.A01(C41681s6.A00(c41681s6)) | 9221401712017801216L);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context contextA00 = C41681s6.A00(c41681s62);
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, zA1b ? 1 : 0, (c27827D8j.A01(contextA00) - AbstractC81593qX.A04(C18N.A0F(contextA00), 64.0f)) | 9221401712017801216L);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        CSj cSj = this.A03;
        C23923BRa c23923BRa = this.A01;
        C18Q.A0W(fbUserSession, cSj, c23923BRa);
        C24270Bd5 c24270Bd5 = new C24270Bd5();
        c24270Bd5.A00 = fbUserSession;
        c24270Bd5.A02 = cSj;
        c24270Bd5.A01 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24270Bd5);
        MigColorScheme migColorScheme = this.A04;
        C26995Cmx c26995Cmx = this.A02;
        C18O.A1M(migColorScheme, 2, c26995Cmx);
        C24539BhQ c24539BhQ = new C24539BhQ();
        c24539BhQ.A00 = fbUserSession;
        c24539BhQ.A04 = migColorScheme;
        c24539BhQ.A03 = cSj;
        c24539BhQ.A02 = c26995Cmx;
        c24539BhQ.A01 = c23923BRa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24539BhQ, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
