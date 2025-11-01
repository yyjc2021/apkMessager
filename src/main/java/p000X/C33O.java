package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.33O, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33O extends C1H4 {
    public static final long A03 = Double.doubleToRawLongBits(5.0d);
    public static final long A04 = Double.doubleToRawLongBits(2.0d);
    public FbUserSession A00;
    public RankingLoggingItem A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29x, num, 100.0f, 0), C0RG.A01, 100.0f, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A0N, 1, jDoubleToRawLongBits), C0RG.A0u, 1, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        String strA0x = C18N.A0x(Locale.US, "score: %.6f", Arrays.copyOf(new Object[]{Float.valueOf(this.A01.A00)}, 1));
        C29V c29v = C29V.A0G;
        C29T c29t = C29T.A0B;
        C29W c29w = C29W.A07;
        long j = A03;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A06, 0, j), C0RG.A07, 0, A04), num, new C480229l(-7829368), 2);
        c2h4A00.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA01, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0x, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        return C2H5.A0F(c41681s6, c2h4A00, c29xA002);
    }
}
