package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.2bh */
/* loaded from: classes2.dex */
public final class C54422bh implements C4H3 {
    public final SettableFuture A00;
    public final FbUserSession A01;

    public C54422bh(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = new SettableFuture();
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A00.cancel(true);
    }
}
