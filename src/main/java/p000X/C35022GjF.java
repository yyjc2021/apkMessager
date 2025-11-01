package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;

/* renamed from: X.GjF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35022GjF implements HQX {
    public FbUserSession A00;
    public GDI A01;
    public C34107G5o A02;
    public C40891JWu A03;
    public FiJ A04;
    public MontageViewerControlsContainer A05;
    public boolean A06;

    @Override // p000X.HQX
    public void BrI() {
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
    }

    @Override // p000X.HQX
    public void CG1() {
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
        boolean z2 = this.A06;
        boolean z3 = this.A02.A02;
        if (z2 != z3) {
            this.A06 = z3;
            this.A05.A01(!z3);
        }
    }
}
