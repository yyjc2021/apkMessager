package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.exoserviceclient.FbVpsController;

/* loaded from: classes10.dex */
public final class RRS implements Runnable {
    public static final String __redex_internal_original_name = "FbVpsController$1$onAppLeftForeground$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbVpsController A01;

    public RRS(FbUserSession fbUserSession, FbVpsController fbVpsController) {
        this.A01 = fbVpsController;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        FbVpsController fbVpsController = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (AbstractC44812L6r.A1Y(fbVpsController.A0Q)) {
            C53882Qhu.A07.A01(fbUserSession, fbVpsController.A02);
        }
    }
}
