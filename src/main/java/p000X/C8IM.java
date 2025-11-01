package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.8IM */
/* loaded from: classes5.dex */
public final class C8IM {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C8IM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = C273318u.A01(contextA00, 67090);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65713);
    }

    public final boolean A00() {
        if (AbstractC165637oT.A0m(this.A01).A0N) {
            return C18N.A1V(C1DO.A0A, C1CO.A08(), 36313149624425276L);
        }
        return false;
    }

    public final synchronized boolean A01() {
        return ((C177188Rj) this.A00.A00.get()).A02(this.A02);
    }
}
