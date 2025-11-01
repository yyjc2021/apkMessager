package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GvC implements HO6 {
    public final /* synthetic */ FFS A00;

    public GvC(FFS ffs) {
        this.A00 = ffs;
    }

    @Override // p000X.HO6
    public final void CJ3() {
        FFS ffs = this.A00;
        FbUserSession fbUserSession = ffs.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        FFS.A01(fbUserSession, ffs);
    }
}
