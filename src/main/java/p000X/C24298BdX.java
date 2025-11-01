package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24298BdX extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public BW7 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        BW7 bw7 = this.A02;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C29679DwY.A00(this, c479229a, 49), new Object[]{bw7});
        if (drawable == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        c22594AoDA05.A2R(8.0f);
        c22594AoDA05.A2P();
        MigColorScheme migColorScheme = this.A01;
        C22594AoD.A07(c22594AoDA05, migColorScheme);
        C29Y c29y = C29X.A02;
        int iBCJ = migColorScheme.BCJ();
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, AbstractC165607oQ.A0f(iBCJ), 2);
        long jA0A = AbstractC22357AkI.A0A();
        C29X c29xA00 = C61682qx.A00(c29xA01, num, 0, jA0A);
        Integer num2 = C0RG.A0C;
        C29X c29xA0R = AbstractC165637oT.A0R(C61682qx.A00(c29xA00, num2, 0, jA0A), C0RG.A0u, 2, true);
        String str = bw7.A00;
        if (str != null) {
            c29xA0R = C61692qy.A01(c29xA0R, num2, str, 0);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA0E = AbstractC165627oS.A0E();
        AbstractC22363AkO.A0w(drawable, c2h4A0V.A00, c2h4A0V, C61682qx.A00(C61682qx.A00(null, num, 0, jA0E), num2, 0, jA0E), 0);
        return C22594AoD.A06(c22594AoDA05, C2H5.A0Z(c41681s6, c2h4A0V, c29xA0R));
    }
}
