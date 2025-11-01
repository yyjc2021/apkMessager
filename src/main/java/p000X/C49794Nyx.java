package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* renamed from: X.Nyx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49794Nyx implements InterfaceC44329Kup {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public C49794Nyx(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.InterfaceC44329Kup
    public final void AOs() {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        C40965JZu c40965JZu = quicksilverWebviewService.A0G;
        if (c40965JZu != null) {
            c40965JZu.A01();
        }
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A08);
    }
}
