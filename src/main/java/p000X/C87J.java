package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.87J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87J implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C87J(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A01.A1J() && C273418w.A0B(((C205889ph) C271918d.A00(67451).get()).A00).Ac7(C1DM.A1E, true);
    }
}
