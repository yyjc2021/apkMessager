package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bi8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24583Bi8 extends C1H4 {
    public Uri A00;
    public FbUserSession A01;
    public C45761zk A02;
    public MigColorScheme A03;
    public String A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A06)), zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C45761zk c45761zk = this.A02;
        MigColorScheme migColorScheme = this.A03;
        c2h4A0V.A00(new C31966EwW(fbUserSession, c45761zk, new C28942DjI(this.A05), C28067DKm.A00, migColorScheme, zA1b));
        c2h4A0V.A00(new C31956EwM(this.A00, c45761zk, migColorScheme));
        c2h4A0V.A00(new C31954EwK(migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132030139)));
        String strA09 = AbstractC480029j.A09(c2h4A0V, this.A04, 2132030138);
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme2 = this.A03;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA06 = AbstractC22359AkK.A06();
        return AbstractC165607oQ.A0Y(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(zA1b ? 1 : 0, jA06), zA1b ? 1 : 0, C18O.A05(enumC45451zD)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, strA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0L);
    }
}
