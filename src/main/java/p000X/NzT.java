package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverSubscribeBotOverlayActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class NzT implements InterfaceC50479OUq {
    public final /* synthetic */ LID A00;

    public NzT(LID lid) {
        this.A00 = lid;
    }

    @Override // p000X.InterfaceC50479OUq
    public final void Cgw() {
        LID lid = this.A00;
        QuicksilverWebviewService quicksilverWebviewService = lid.A0M;
        if (quicksilverWebviewService != null) {
            LID.A03(quicksilverWebviewService, lid, QuicksilverSubscribeBotOverlayActivity.class);
        }
    }
}
