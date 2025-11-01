package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144306ob implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C144306ob(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C271918d c271918d = new C271918d(68355);
        if (!C5OR.A06(ThreadKey.A00(this.A01.A06))) {
            return false;
        }
        c271918d.get();
        return C149516xq.A00(this.A00);
    }
}
