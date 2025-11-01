package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.ExecutorService;

/* renamed from: X.4nQ */
/* loaded from: classes4.dex */
public final class C100874nQ {
    public final Context A00;
    public final FbSharedPreferences A01;
    public final ExecutorService A02;

    public C100874nQ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        C24750yX.A0G(fbSharedPreferences, 2);
        C24750yX.A0G(executorService, 3);
        this.A00 = contextA00;
        this.A01 = fbSharedPreferences;
        this.A02 = executorService;
    }

    public final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A02.execute(new LWa(fbUserSession, this));
    }
}
