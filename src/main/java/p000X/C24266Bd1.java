package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bd1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24266Bd1 extends C1H4 {
    public FbUserSession A00;
    public EnumC25946CKs A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        EnumC25946CKs enumC25946CKs = this.A01;
        View.OnClickListener onClickListener = (View.OnClickListener) C2J4.A00(c479229a, new C22490AmU(34, this, c479229a), new Object[]{enumC25946CKs});
        int iOrdinal = enumC25946CKs.ordinal();
        if (iOrdinal == 1) {
            i = 2132029536;
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            i = 2132029537;
        }
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A02;
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, onClickListener, migColorScheme, efwA0p);
        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
        c0dkA0H.A02(i);
        c0dkA0H.A06(abstractC30254EFdA0h, "[[learn more]]", AbstractC480029j.A08(c479229a, 2132029528), 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        C29Y c29y = C29X.A02;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC165627oS.A0D()), 0, AbstractC22359AkK.A06()), C0RG.A08, 0, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        return AbstractC165617oR.A0J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, true, true, false, false, false, false), c41681s6, c2h4A0V, c29xA0R);
    }
}
