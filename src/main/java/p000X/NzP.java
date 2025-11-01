package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class NzP implements OX2 {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public NzP(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.OX2
    public void BnF() {
        C45007LJn c45007LJn = this.A00.A0Q;
        if (c45007LJn != null) {
            c45007LJn.setVisibility(8);
        }
    }

    @Override // p000X.OX2
    public void onDismiss() {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        if (quicksilverWebviewService.A0Q != null) {
            quicksilverWebviewService.A08();
        }
    }
}
