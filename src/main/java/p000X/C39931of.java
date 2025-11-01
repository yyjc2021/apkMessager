package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39931of implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C39931of(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        FbUserSession fbUserSession = this.A00;
        C34781ei.A02(c34781ei);
        return C18N.A1X(C1CO.A03(), 72340211478106606L) && C34781ei.A02(c34781ei).A02(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211484463641L);
    }
}
