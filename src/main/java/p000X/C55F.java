package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.55F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55F extends AbstractC57882iW {
    public static final String __redex_internal_original_name = "KeyframesNetworkDrawable";

    public C55F(C55H c55h) {
        super(c55h);
    }

    @Override // p000X.AnonymousClass486
    public /* bridge */ /* synthetic */ C49x A04(C49x c49x) {
        return new C55H(c49x);
    }

    public C55F(FbUserSession fbUserSession, C2DT c2dt, C61612qq c61612qq, Executor executor) {
        super(new C55H(new C55G(fbUserSession, c2dt, c61612qq, executor)));
    }
}
