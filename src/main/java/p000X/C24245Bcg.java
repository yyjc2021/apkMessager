package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bcg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24245Bcg extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0J;
        MigColorScheme migColorScheme = this.A01;
        Drawable drawableA09 = AbstractC22356AkH.A09(enumC34131dQ, c45761zkA0K, migColorScheme);
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0B()), C0RG.A0Y, 0, Double.doubleToRawLongBits(77.0d)), 44.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132025443);
        EnumC44601xd enumC44601xd = EnumC44601xd.A0B;
        C29V c29v = C29V.A0A;
        return AbstractC165607oQ.A0Z(new C22767ArJ(drawableA09, DFH.A01(this, 35), fbUserSession, enumC44601xd, c29v, EnumC44601xd.A03, C29V.A05, null, EnumC94054aj.A02, migColorScheme, strA08, null, 24, true), c41681s6, c2h4A0V, c29xA0J);
    }
}
