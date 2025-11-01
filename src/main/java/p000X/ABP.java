package p000X;

import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* loaded from: classes5.dex */
public final class ABP implements InterfaceC22330Ajr {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ CallToAction A01;

    public ABP(C41681s6 c41681s6, CallToAction callToAction) {
        this.A01 = callToAction;
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC22330Ajr
    public void BsN() {
        C3jX c3jX = this.A01.A07;
        if (c3jX == null || c3jX != C3jX.A0N) {
            return;
        }
        C41681s6 c41681s6 = this.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC165627oS.A0W(true, 0), "updateState:MigXmaCtaLayout.onUpdateButtonDisabled");
        }
    }
}
