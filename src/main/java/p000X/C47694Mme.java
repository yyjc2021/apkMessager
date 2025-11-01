package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mme, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47694Mme {
    public final MW6 A00;

    public C47694Mme(FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, InterfaceC164637mW interfaceC164637mW, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MW6 mw6 = new MW6();
        mw6.A02 = C1Y9.A02;
        mw6.A08 = C1YE.A01;
        mw6.A09 = interfaceC164637mW;
        mw6.A05 = threadKey;
        mw6.A01 = c62082rd;
        mw6.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mw6;
    }
}
