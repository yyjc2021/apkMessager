package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143996o6 implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public C143996o6(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A01.A19() || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319897019301664L);
    }
}
