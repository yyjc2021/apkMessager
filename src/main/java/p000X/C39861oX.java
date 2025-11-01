package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39861oX implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(68418);
    public final FbUserSession A01;

    public C39861oX(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C0M4 c0m4 = this.A00.A00;
        return (C18N.A1X(C1CO.A04(c0m4), 72340576554128923L) || C18N.A1X(C1CO.A04(c0m4), 72343956687628565L)) ? false : true;
    }
}
