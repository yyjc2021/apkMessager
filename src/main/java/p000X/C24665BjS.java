package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BjS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24665BjS extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29682Dwb.A01(this, 26));
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA01 = C61692qy.A01(c29xA0d, C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132018302);
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132018300);
        dbaA01.A02 = migColorScheme;
        DBA.A08(dbaA01, c2jgA0T, this, 6);
        DBA.A04(c93934aXA0f, dbaA01);
        C28261DSh.A01(c2h4A0V, c93934aXA0f, this, 15);
        FbUserSession fbUserSession = this.A00;
        C5BJ c5bjA00 = D12.A00(this.A01, "profile_state_toggle", "switch accessory", AbstractC165627oS.A1Y(c2jgA0T));
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(null, num, 2, true), C29967E3i.A00(c2jgA0T, 29), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C27650CzL c27650CzL = new C27650CzL();
        c27650CzL.A03(this.A01);
        c27650CzL.A06(AbstractC480029j.A08(c2h4A0V2, 2132018303));
        c27650CzL.A07 = CKD.DEFAULT;
        c27650CzL.A02(c5bjA00);
        AbstractC165627oS.A1H(C24063BZk.A06(fbUserSession, c41681s63, new C1087058r(c27650CzL), 0), c41681s62, c2h4A0V2, c2h4A0V, c29xA0W);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0B());
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018299);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0L, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        AbstractC22362AkN.A1O(c41681s62, c2h4A0V, C61672qw.A00(null, num, 1.0f, 1));
        if (this.A05 && AbstractC165627oS.A1Y(c2jgA0T)) {
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132018301);
            c2h4A0V.A00(new C25098BqR(null, c29v, DSI.A01(this, 16), EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132018301), strA082, null, null, true));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
