package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.2BK */
/* loaded from: classes2.dex */
public final class C2BK {
    public final FbUserSession A00;
    public final C273418w A01;

    public C2BK(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(16445);
    }

    public final C180828f0 A00(InterfaceC75783dc interfaceC75783dc) {
        return new C180828f0(interfaceC75783dc, (Executor) this.A01.A00.get());
    }
}
