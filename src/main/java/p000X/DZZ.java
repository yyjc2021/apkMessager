package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes6.dex */
public final class DZZ implements InterfaceC30112E8y {
    public final FbUserSession A00;
    public final C146636st A01;

    public DZZ(FbUserSession fbUserSession, C146636st c146636st) {
        this.A00 = fbUserSession;
        this.A01 = c146636st;
    }

    @Override // p000X.InterfaceC30112E8y
    public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
        String str = (String) obj;
        if (str == null) {
            return new C1FJ(new C27201CqW(C18N.A0c(), null));
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        this.A01.A00(this.A00, new ALD(settableFutureA0f, 1), str, C18170lm.A00);
        return settableFutureA0f;
    }
}
