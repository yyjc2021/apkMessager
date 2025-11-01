package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9X4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9X4 extends AbstractC187958sr {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;

    @NeverInline
    public C9X4(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(threadKey, fbUserSession);
        this.A04 = threadKey;
        this.A00 = fbUserSession;
        this.A03 = C273518x.A00(98362);
        this.A01 = C273318u.A00(147);
        this.A02 = C273318u.A00(68998);
    }
}
