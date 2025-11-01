package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5TU */
/* loaded from: classes4.dex */
public final class C5TU {
    public final FbUserSession A00;
    public final C0K4 A01;

    public C5TU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AnonymousClass016.A01(new C186638qM(this, 4));
    }

    public final boolean A00() {
        return ((Boolean) this.A01.getValue()).booleanValue();
    }
}
