package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DZn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28402DZn implements InterfaceC90574Ko {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        if (!this.A01.A1L()) {
            return false;
        }
        C272118f.A01(68117);
        return C18N.A1V(C1DO.A0A, C1CO.A05(this.A00), 72344008227039525L);
    }
}
