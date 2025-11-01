package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144296oa implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C144296oa(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        if (!this.A01.A1P()) {
            return false;
        }
        C4A5 c4a5A03 = C1CO.A03();
        C1DO c1do = C1DO.A0A;
        return C18N.A1V(c1do, c4a5A03, 72343595910178878L) || C18N.A1V(c1do, C1CO.A03(), 72343591615211577L) || C18N.A1V(c1do, C1CO.A08(), 36326549921750164L);
    }
}
