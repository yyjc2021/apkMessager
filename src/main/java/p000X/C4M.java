package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes6.dex */
public final class C4M extends AbstractC71723Rh {
    public final /* synthetic */ B69 A00;

    public C4M(B69 b69) {
        this.A00 = b69;
    }

    @Override // p000X.InterfaceC88804Cb
    public void Cg9(C29B c29b, ThreadViewParams threadViewParams) {
        C24750yX.A0G(threadViewParams, 0);
        B69 b69 = this.A00;
        FbUserSession fbUserSession = b69.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        CXE cxe = (CXE) C1C7.A02(null, fbUserSession, 82793);
        ThreadKey threadKey = threadViewParams.A08;
        cxe.A00(C0RG.A01, threadKey.A04);
        ((C1289265n) C273418w.A0D(b69.A0J)).A05(threadKey, null, EnumC28021Bz.A0g, "open from sub thread list");
    }
}
