package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39901ob implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(101287);
    public final FbUserSession A01;

    public C39901ob(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return C18N.A1X(C273418w.A09(this.A00), 36319480406228312L);
    }
}
