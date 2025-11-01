package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195739Ku extends C1H4 {
    public FbUserSession A00;
    public C5AK A01;
    public MigColorScheme A02;
    public QuickPromotionDefinition.Creative A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        C1931399g c1931399g = new C1931399g(this, 4);
        C41681s6 c41681s6 = c479229a.A06;
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
        QuickPromotionDefinition.Creative creative = this.A03;
        c0dkA0H.A03(creative.content);
        c0dkA0H.A03(" ");
        c0dkA0H.A05(c1931399g, 33);
        QuickPromotionDefinition.Action action = creative.primaryAction;
        if (action == null || (str = action.title) == null) {
            str = "";
        }
        c0dkA0H.A03(str);
        c0dkA0H.A01();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A02;
        C29Y c29y = C29X.A02;
        return AbstractC165617oR.A0H(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A08, 0, C18O.A05(EnumC45451zD.A03)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V);
    }
}
