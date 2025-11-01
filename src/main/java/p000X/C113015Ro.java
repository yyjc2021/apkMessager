package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5Ro */
/* loaded from: classes4.dex */
public final class C113015Ro implements E9N, CallerContextable {
    public static final String __redex_internal_original_name = "ThreadSummaryRepositoryImpl";

    @Override // p000X.E9N
    public LiveData AU7(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        AbstractC272018e.A05(67390);
        return C113025Rp.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, fbUserSessionA06, threadKey);
    }

    @Override // p000X.E9N
    public LiveData AU8(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC272018e.A05(67390);
        return C113025Rp.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, fbUserSession, threadKey);
    }
}
