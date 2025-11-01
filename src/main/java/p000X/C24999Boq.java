package p000X;

import android.text.Layout;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Boq */
/* loaded from: classes6.dex */
public final class C24999Boq extends C1H4 {
    public final LiveData A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final CharSequence A03;
    public final String A04;

    public C24999Boq(LiveData liveData, FbUserSession fbUserSession, MigColorScheme migColorScheme, CharSequence charSequence, String str) {
        AbstractC22363AkO.A1U(fbUserSession, str, charSequence, migColorScheme);
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A03 = charSequence;
        this.A02 = migColorScheme;
        this.A00 = liveData;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC89114Dn interfaceC89114Dn;
        C24750yX.A0G(c479229a, 0);
        LiveData liveData = this.A00;
        if (((liveData == null || (interfaceC89114Dn = (InterfaceC89114Dn) AbstractC41083Jbs.A00(liveData, c479229a)) == null) ? null : interfaceC89114Dn.BeV()) == C21n.A04) {
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A0T(c41681s6, AbstractC165627oS.A0V(c41681s6));
        }
        C41681s6 c41681s62 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0M = AbstractC22363AkO.A0M(null, enumC45451zD, 0);
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA0M, num, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        String str = this.A04;
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A02;
        C29W c29w = C29W.A07;
        C29X c29xA0O = AbstractC22362AkN.A0O(null, AbstractC22352AkD.A00(EnumC45451zD.A07), 0);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0O, num2, 1.0f, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61672qw.A00(null, num2, 1.0f, 1), C29W.A08, enumC49722Gy, c29v, null, C29T.A05, migColorScheme, null, this.A03, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c6g4A05.A2d(C2H5.A0a(c41681s62, c2h4A0V, c29xA0P));
        AbstractC165617oR.A1J(c6g4A05, enumC45451zD, AnonymousClass277.ALL);
        c6g4A05.A2U(0.0f);
        c6g4A05.A2S(AbstractC165607oQ.A02(enumC45451zD));
        c6g4A05.A2X(migColorScheme.BHB());
        c6g4A05.A2W(migColorScheme.Ab7());
        AbstractC49322Fi.A00(c6g4A05, AbstractC165637oT.A0P(null, num, 0));
        return c6g4A05.A2N();
    }
}
