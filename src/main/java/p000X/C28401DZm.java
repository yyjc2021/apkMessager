package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DZm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28401DZm implements InterfaceC90574Ko {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        if (this.A01.A13()) {
            return C18N.A1V(C1DO.A0A, C1CO.A03(), 72341650291039632L);
        }
        return false;
    }
}
