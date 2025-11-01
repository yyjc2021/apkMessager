package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.exoserviceclient.FbVpsController;

/* loaded from: classes10.dex */
public final class R41 implements InterfaceC13200bS {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbVpsController A01;

    public R41(FbUserSession fbUserSession, FbVpsController fbVpsController) {
        this.A01 = fbVpsController;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        FbVpsController fbVpsController = this.A01;
        C273418w.A0E(fbVpsController.A0J).execute(new RRS(this.A00, fbVpsController));
    }
}
