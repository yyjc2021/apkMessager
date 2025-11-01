package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.JTm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40811JTm {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;

    public C40811JTm(FbUserSession fbUserSession, Context context) {
        this.A04 = context;
        this.A05 = fbUserSession;
        if (C18N.A1X(C1CO.A08(), 36320949287863286L)) {
            J3S j3s = new J3S();
            j3s.A00 = context;
            j3s.A01 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C22538AnI c22538AnI = new C22538AnI(19, j3s, this);
            C1E6.A0D(new EDM(c22538AnI, 69), AbstractC93744aC.A0T(j3s.A01, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(I5Z.class, null, "HeraMessengerCodecAvatarGetAppPreferenceSettingsQuery", null, "fbandroid", null, -1154183317, 0, 3384942414L, 3384942414L, false, true))));
        }
    }
}
