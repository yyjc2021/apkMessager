package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28235DRh implements E8O {
    public FbUserSession A00;
    public C207659tM A01;

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
        C35331fn c35331fn = (C35331fn) AbstractC29061Hl.A06(this.A00, 69567);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        CharSequence charSequenceA0K = c41681s6.A0K(2132019155);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29Y c29y = C29X.A02;
        anonymousClass273A01.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61672qw.A00(null, C0RG.A01, 1.0f, zA0Q ? 1 : 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q, false, zA0Q, false, false, false, false));
        CharSequence charSequenceA0K2 = c41681s6.A0K(2132019154);
        boolean zA01 = c35331fn.A01();
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187458rp(this, 40));
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        anonymousClass273A01.A2P(new C25040BpV(c49332FjA0b, AbstractC22362AkN.A0c(C61692qy.A01(null, num, c2gd, zA0Q ? 1 : 0), EnumC45451zD.A05, num, zA0Q ? 1 : 0), EnumC94054aj.A02, migColorScheme, charSequenceA0K2, null, zA01));
        anonymousClass273A01.A2V();
        anonymousClass273A01.A2U();
        anonymousClass273A01.A0a(56.0f);
        AbstractC93744aC.A1D(anonymousClass273A01, EnumC45451zD.A03);
        return anonymousClass273A01.A00;
    }
}
