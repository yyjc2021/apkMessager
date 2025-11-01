package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.8Lk */
/* loaded from: classes5.dex */
public final class C176378Lk extends AbstractC191438zg {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C176378Lk(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A02 = C273518x.A00(65663);
        this.A04 = C273318u.A00(66518);
        C24750yX.A0C(contextA00);
        this.A03 = C273318u.A01(contextA00, 66121);
    }
}
