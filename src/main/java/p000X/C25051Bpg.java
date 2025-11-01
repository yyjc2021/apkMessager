package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bpg */
/* loaded from: classes6.dex */
public final class C25051Bpg extends C1H4 {
    public final int A00;
    public final FbUserSession A01;
    public final EnumC34131dQ A02;
    public final C29X A03;
    public final C29V A04;
    public final MigColorScheme A05;
    public final String A06;

    public C25051Bpg(FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, C29X c29x, C29V c29v, MigColorScheme migColorScheme, String str, int i) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A05 = migColorScheme;
        this.A02 = enumC34131dQ;
        this.A06 = str;
        this.A00 = i;
        this.A04 = c29v;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29X c29x = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
        AbstractC22353AkE.A1D(this.A02, c45761zkA0K, c49312FhA0V, this.A00);
        AbstractC22356AkH.A1D(c49312FhA0V);
        c49312FhA0V.A2T(ImageView.ScaleType.CENTER_CROP);
        C28u c28u = C28u.CENTER;
        c49312FhA0V.A1o(c28u);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, AbstractC165627oS.A0C()), C0RG.A09, 0, AbstractC165627oS.A0G()), C0RG.A00, c28u, 1);
        String str = this.A06;
        MigColorScheme migColorScheme = this.A05;
        C29T c29t = C29T.A09;
        C29V c29v = this.A04;
        return AbstractC165617oR.A0J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA01, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29x);
    }
}
