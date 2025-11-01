package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.87F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C87F implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C87F(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return C18N.A0B(C1CO.A03(), 72624267727996499L) > 0;
    }
}
