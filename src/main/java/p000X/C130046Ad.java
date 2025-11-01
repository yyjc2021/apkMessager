package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6Ad */
/* loaded from: classes4.dex */
public final class C130046Ad {
    public final FbUserSession A00;

    public C130046Ad(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public final boolean A00(ThreadKey threadKey) {
        return threadKey.A15() && C18N.A1X(C1CO.A03(), 72341736189337170L) && C18N.A1X(C1CO.A03(), 72341736189795927L);
    }
}
