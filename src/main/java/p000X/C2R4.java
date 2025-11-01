package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.2R4 */
/* loaded from: classes2.dex */
public final class C2R4 {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public volatile C4EB A03;

    public C2R4(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A00 = C27791Ba.A00(contextA00, 65619);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16585);
    }
}
