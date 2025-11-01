package p000X;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3N implements OVT {
    public /* synthetic */ OVI A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OVT
    public final /* synthetic */ void BwU(AnonymousClass416 anonymousClass416) {
        Status status;
        OVI ovi = this.A00;
        if (anonymousClass416.A0F()) {
            ((BasePendingResult) ovi).A09(Status.A08);
            return;
        }
        if (anonymousClass416.A05) {
            status = Status.A04;
        } else {
            Exception excA04 = anonymousClass416.A04();
            status = excA04 instanceof C682739i ? ((C682739i) excA04).mStatus : Status.A06;
        }
        ovi.Cyy(status);
    }
}
