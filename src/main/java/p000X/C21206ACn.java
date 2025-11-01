package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ACn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21206ACn implements InterfaceC21959AdI {
    public static final C21206ACn A00 = new C21206ACn();

    @Override // p000X.InterfaceC21959AdI
    public void CL8(FbUserSession fbUserSession, ThreadKey threadKey, long j) {
        TTy tTy = (TTy) AbstractC272018e.A05(163932);
        ((C52742Wq) C1C7.A05(fbUserSession, 65699)).A04(j);
        tTy.A08(fbUserSession, threadKey, String.valueOf(j));
    }
}
