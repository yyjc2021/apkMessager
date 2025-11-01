package p000X;

import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;

/* renamed from: X.GjE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35021GjE implements HQX {
    public int A00;
    public GDI A01;
    public SingleMontageAd A02;
    public MontageProgressIndicatorView A03;

    @Override // p000X.HQX
    public void BrI() {
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        this.A02 = singleMontageAd;
        MontageProgressIndicatorView montageProgressIndicatorView = this.A03;
        montageProgressIndicatorView.A02();
        montageProgressIndicatorView.setPosition(i, this.A00);
    }

    @Override // p000X.HQX
    public void CG1() {
        this.A03.A02();
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
        MontageProgressIndicatorView montageProgressIndicatorView = this.A03;
        if (z) {
            montageProgressIndicatorView.A03();
        } else {
            montageProgressIndicatorView.A01();
        }
    }
}
