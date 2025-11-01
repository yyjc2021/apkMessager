package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OGs implements Callable {
    public FbUserSession A00;

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return ((FbUserSessionImpl) this.A00).A02;
    }
}
