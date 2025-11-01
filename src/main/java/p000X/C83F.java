package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;

/* renamed from: X.83F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83F extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("MigFaviconSpec");
    public final int A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final String A03;
    public final Map A04;
    public final boolean A05;
    public final boolean A06;

    public C83F(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, Map map, int i, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        this.A01 = fbUserSession;
        this.A02 = migColorScheme;
        this.A03 = str;
        this.A00 = i;
        this.A04 = map;
        this.A05 = z;
        this.A06 = z2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A03;
        if (str != null) {
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    if ("ls".equals(uriA04.getScheme())) {
                        MigColorScheme migColorScheme = this.A02;
                        if ("circleicon".equals(uriA04.getAuthority())) {
                            return new C83L(null, C83G.A00(uriA04), migColorScheme);
                        }
                        return null;
                    }
                    MigColorScheme migColorScheme2 = this.A02;
                    int i = this.A00;
                    Map map = this.A04;
                    boolean z = this.A05;
                    boolean z2 = this.A06;
                    C53E c53eA06 = C53C.A06(c479229a.A06);
                    C53G c53gA00 = C53T.A00(C53F.A0P);
                    ((HTF) c53gA00).A05 = C53V.A05;
                    ((HTF) c53gA00).A07 = z2 ? C8AF.A00(i) : null;
                    c53gA00.A07(C83M.A01(migColorScheme2.BCk(), i));
                    c53eA06.A2R(new C53F(c53gA00));
                    c53eA06.A19(i);
                    c53eA06.A1J(i);
                    c53eA06.A2T(A07);
                    c53eA06.A2S(C5LL.A01(uriA04, map));
                    c53eA06.A00.A07 = Boolean.valueOf(z);
                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                        c53eA06.A0D();
                    }
                    C53C c53c = c53eA06.A00;
                    C24750yX.A0C(c53c);
                    return c53c;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }
}
