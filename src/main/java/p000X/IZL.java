package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.FbImageView;

/* loaded from: classes8.dex */
public final class IZL extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public C64X A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public JVR A09;
    public KDA A0A;
    public FbImageView A0B;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(FbUserSession fbUserSession, IZL izl) {
        EnumC34131dQ enumC34131dQ;
        boolean z = izl.A0A.A0L.A01;
        MigColorScheme migColorSchemeA0v = ECF.A0v(izl.A06);
        View viewA04 = izl.A04();
        if (viewA04 != null) {
            C0AH.A0B(viewA04, new C37403Hpv(izl, z));
        }
        FbImageView fbImageView = izl.A0B;
        if (fbImageView != null) {
            fbImageView.setEnabled(!z);
            izl.A05.get();
            if (C18N.A1X(C1CO.A05(fbUserSession), 72342152801296718L)) {
                enumC34131dQ = z ? EnumC34131dQ.A4H : EnumC34131dQ.A4I;
            } else if (!A01(izl) || z) {
                enumC34131dQ = EnumC34131dQ.A4G;
            }
            AbstractC36436HSr.A1H(izl.A0B, enumC34131dQ, AbstractC36435HSq.A0q(izl.A07), (A01(izl) || !z) ? migColorSchemeA0v.AYk() : migColorSchemeA0v.Abf());
            if (A01(izl)) {
                C64X c64x = izl.A02;
                c64x.A01(migColorSchemeA0v.Abd());
                izl.A0B.setBackgroundDrawable(c64x);
            }
            C2KC.A01(izl.A0B, C0RG.A06);
            izl.A0B.setBackgroundDrawable(z ? izl.A02 : null);
        }
    }

    public static boolean A01(IZL izl) {
        return C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(izl.A08), 36323023754448622L);
    }
}
