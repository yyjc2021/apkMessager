package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* renamed from: X.Nys, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49789Nys implements InterfaceC50526OWx {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public C49789Nys(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.InterfaceC50526OWx
    public void CRG() {
        C48410N3t c48410N3t = this.A00.A0B;
        if (c48410N3t != null) {
            c48410N3t.A04();
        }
    }

    @Override // p000X.InterfaceC50526OWx
    public void CRH() {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        QuicksilverWebviewService.A00(quicksilverWebviewService).A01();
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0J("webview_service_start_fail", "SDK info fetching failed");
        quicksilverWebviewService.stopSelf();
    }
}
