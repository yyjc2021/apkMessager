package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195819Lc extends C1H4 {
    public int A00;
    public int A01;
    public View.OnClickListener A02;
    public FbUserSession A03;
    public EnumC34141dR A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, AbstractC165627oS.A0C());
        Integer num = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0I(C61692qy.A01(C61692qy.A01(c29xA00, num, true, 2), C0RG.A00, C28u.FLEX_START, 1), 75.0d, zA1b ? 1 : 0), C0RG.A1G, new C22597AoG(this, 5), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC34141dR enumC34141dR = this.A04;
        C2JK c2jk = C2JK.SIZE_36;
        MigColorScheme migColorScheme = this.A05;
        String strA08 = AbstractC480029j.A08(c2h4A0V, this.A00);
        c2h4A0V.A00(new C79043ls(enumC34141dR, c2jk, AbstractC165607oQ.A0b(new C22597AoG(this, 6)), null, C61692qy.A01(null, num, true, 2), null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, strA08, true));
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A09;
        String strA082 = AbstractC480029j.A08(c2h4A0V, this.A01);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07));
        return AbstractC165607oQ.A0Z(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA002, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, 2, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA01);
    }
}
