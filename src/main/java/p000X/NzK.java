package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class NzK implements InterfaceC50476OUn {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public NzK(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.InterfaceC50476OUn
    public final void BwP(MI9 mi9) {
        NQ6 nq6;
        C24750yX.A0G(mi9, 0);
        if (mi9.isError || (nq6 = this.A00.A0F) == null) {
            return;
        }
        nq6.A0V = true;
        NQ6.A04(nq6);
    }
}
