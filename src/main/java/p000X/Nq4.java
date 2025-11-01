package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class Nq4 implements L0J {
    public static final String __redex_internal_original_name = "QuicksilverWebviewService$zeroDialogControllerListener$1";
    public final /* synthetic */ QuicksilverWebviewService A00;

    public Nq4(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.L0J
    public void Bt5() {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0A(EnumC46668MKu.A07);
        ((C79Y) C273418w.A0D(quicksilverWebviewService.A1B)).A00.remove("instant_games_interstitial");
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A0C);
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("webview_service_start_fail", "User cancelled zero rating");
        quicksilverWebviewService.stopSelf();
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C48215Mw4 c48215Mw4;
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0A(EnumC46668MKu.A08);
        ((C79Y) C273418w.A0D(quicksilverWebviewService.A1B)).A00.remove("instant_games_interstitial");
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A0C);
        NH0 nh0 = quicksilverWebviewService.A0E;
        if (nh0 != null && (c48215Mw4 = nh0.A09) != null) {
            QuicksilverWebviewService.A03(C18P.A0K(), c48215Mw4, quicksilverWebviewService);
        } else {
            ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("webview_service_start_fail", "Game Info load failed for Internet.org");
            quicksilverWebviewService.stopSelf();
        }
    }
}
