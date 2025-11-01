package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bgc */
/* loaded from: classes6.dex */
public final class C24489Bgc extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public C26813Cjy A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A03;
        View.OnClickListener onClickListener = this.A00;
        Integer num = C0RG.A00;
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(contextA00, onClickListener, migColorScheme, num);
        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
        c0dkA0H.A02(2132033618);
        c0dkA0H.A06(abstractC30254EFdA01, "[[learn more]]", AbstractC480029j.A08(c479229a, 2132033621), 33);
        CharSequence charSequenceA00 = c0dkA0H.A00();
        String strA08 = AbstractC480029j.A08(c479229a, 2132033619);
        if (!this.A04) {
            charSequenceA00 = AbstractC480029j.A08(c479229a, 2132033620);
        }
        C25014Bp5 c25014Bp5 = new C25014Bp5(null, CJ9.A03, new BW5(null, CAZ.A00(COA.A0k, null), charSequenceA00, null, strA08, null, true, true), null, migColorScheme, false);
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(AbstractC165647oU.A0Q(AbstractC165637oT.A0R(null, num2, 2, true), num2, num, 100.0f, 0), num, migColorScheme.BHB(), 2), num, C29963E3e.A00(this, 8));
        C41681s6 c41681s6 = c479229a.A06;
        return C2H5.A0C(c41681s6, AbstractC22360AkL.A0O(c25014Bp5, c41681s6), c29xA0Y);
    }
}
