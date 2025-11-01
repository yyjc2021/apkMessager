package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ACo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21207ACo implements InterfaceC21959AdI {
    public static final C21207ACo A00 = new C21207ACo();

    @Override // p000X.InterfaceC21959AdI
    public void CL8(FbUserSession fbUserSession, ThreadKey threadKey, long j) {
        C37781kC c37781kC = (C37781kC) C1C7.A05(fbUserSession, 65700);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751e, "runTamClientPollMessageUnsend");
        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59119TiW(c1070751e, c37781kC, iA02, 9, j), false), iA02);
    }
}
