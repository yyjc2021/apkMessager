package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashSet;

/* renamed from: X.8f8 */
/* loaded from: classes5.dex */
public final class C180898f8 {
    public ThreadKey A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final HashSet A03;

    public C180898f8(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 69461);
        this.A03 = new HashSet();
    }
}
