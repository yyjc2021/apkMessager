package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class NzE implements InterfaceC44331Kur {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ QuicksilverWebviewService A01;

    public NzE(FbUserSession fbUserSession, QuicksilverWebviewService quicksilverWebviewService) {
        this.A01 = quicksilverWebviewService;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44331Kur
    public final void onFailure(Throwable th) {
        QuicksilverWebviewService quicksilverWebviewService = this.A01;
        C40294J8p c40294J8p = quicksilverWebviewService.A0L;
        if (c40294J8p != null) {
            c40294J8p.A00();
        }
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A06);
        quicksilverWebviewService.A0W = null;
        quicksilverWebviewService.A0V = null;
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0L("native_templates_error", "Error rendering NT Dialog", th);
    }
}
