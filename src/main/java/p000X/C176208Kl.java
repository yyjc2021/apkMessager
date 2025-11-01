package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8Kl */
/* loaded from: classes5.dex */
public final class C176208Kl extends C8r3 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final AbstractC200799fs A03;
    public final Context A04;
    public final FbUserSession A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176208Kl(FbUserSession fbUserSession, Context context) {
        super("ExpressionListPresenter");
        C18P.A1I(fbUserSession, context);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 66396);
        this.A03 = new C1916591g(this, 4);
    }

    public static final C207039rv A00(C176208Kl c176208Kl) {
        if (!C8r3.A0T(c176208Kl)) {
            return new C207039rv();
        }
        C21226ADh c21226ADh = (C21226ADh) C8r3.A0O(c176208Kl);
        C207039rv c207039rv = new C207039rv();
        c207039rv.A01 = AnonymousClass001.A0x();
        C2N6.A06(c21226ADh);
        c207039rv.A00 = c21226ADh.A00;
        c207039rv.A01 = C18N.A0y(c21226ADh.A02);
        return c207039rv;
    }
}
