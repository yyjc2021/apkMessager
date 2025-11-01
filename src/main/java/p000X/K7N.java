package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class K7N implements InterfaceC44243KtP {
    public final /* synthetic */ C41885Jr6 A00;
    public final /* synthetic */ J5T A01;
    public final /* synthetic */ FbUserSession A02;

    public K7N(C41885Jr6 c41885Jr6, J5T j5t, FbUserSession fbUserSession) {
        this.A00 = c41885Jr6;
        this.A01 = j5t;
        this.A02 = fbUserSession;
    }

    @Override // p000X.InterfaceC44243KtP
    public void C18() {
        C41885Jr6 c41885Jr6 = this.A00;
        J5T j5t = c41885Jr6.A00;
        if (j5t == null || !C24750yX.areEqual(this.A01, j5t)) {
            return;
        }
        c41885Jr6.A01 = null;
        c41885Jr6.A00 = null;
        c41885Jr6.A02 = false;
        C41885Jr6.A00(c41885Jr6, this.A02);
    }
}
