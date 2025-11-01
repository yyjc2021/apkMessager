package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BfQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24415BfQ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A01.BHB();
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(iBHB), 2);
        Integer num = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22362AkN.A0I(C61672qw.A00(c29xA0V, num, 1.0f, 1), C8t6.A00(r6), zA1b ? 1 : 0), num, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, this.A01);
        dbbA00.A0J(new DRA(this, 5), AbstractC480029j.A08(c2h4A0V, 2132034925), this.A03);
        dbbA00.A0L(AbstractC22361AkM.A0D(c41681s62.A0C, AbstractC480029j.A08(c2h4A0V, 2132034924)).A00());
        return DBB.A00(c41681s6, c2h4A0V, c29xA0R, dbbA00);
    }
}
