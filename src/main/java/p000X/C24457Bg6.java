package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bg6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24457Bg6 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C0DK c0dkA0D;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A01.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0V = AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2);
        Integer num2 = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22362AkN.A0I(C61672qw.A00(c29xA0V, num2, 1.0f, 1), C8t6.A00(num), zA1b ? 1 : 0), num2, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, this.A01);
        dbbA00.A0J(DRS.A00(this, 4), AbstractC480029j.A08(c2h4A0V, 2132026593), this.A04);
        C271918d c271918dA00 = C271918d.A00(101105);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026591);
        String strA09 = AbstractC480029j.A09(c2h4A0V, strA08, 2132026592);
        C272118f.A01(67919);
        if (C18O.A0k(C1CO.A0B(fbUserSession, zA1b ? 1 : 0), 36886716737128123L).length() == 0) {
            c0dkA0D = AbstractC22361AkM.A0D(c41681s62.A0C, strA09);
            c0dkA0D.A07(strA08, "");
        } else {
            EFW efw = (EFW) c271918dA00.get();
            Context contextA00 = C41681s6.A00(c41681s62);
            AbstractC30254EFd abstractC30254EFdA01 = efw.A01(contextA00, DFG.A00(this, 5), this.A01, num);
            c0dkA0D = AbstractC22361AkM.A0D(contextA00, strA09);
            c0dkA0D.A06(abstractC30254EFdA01, strA08, strA08, 33);
        }
        dbbA00.A0L(c0dkA0D.A00());
        return DBB.A00(c41681s6, c2h4A0V, c29xA0R, dbbA00);
    }
}
