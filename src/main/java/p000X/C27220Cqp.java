package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Cqp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27220Cqp {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    @NeverInline
    public C27220Cqp(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 82633);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 67685);
    }
}
