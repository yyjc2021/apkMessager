package p000X;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class O2K implements OVG {
    public final /* synthetic */ MYS A00;
    public final /* synthetic */ OVL A01;
    public final /* synthetic */ OSL A02;
    public final /* synthetic */ AnonymousClass415 A03;

    public O2K(MYS mys, OVL ovl, OSL osl, AnonymousClass415 anonymousClass415) {
        this.A00 = mys;
        this.A03 = anonymousClass415;
        this.A01 = ovl;
        this.A02 = osl;
    }

    @Override // p000X.OVG
    public final void BwQ(Status status) {
        if (status.A00 > 0) {
            this.A03.A01(AbstractC47420Mhp.A00(status));
            return;
        }
        MYS mys = this.A00;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        BasePendingResult basePendingResult = (BasePendingResult) mys;
        C1ZW.A09(!basePendingResult.A0C, "Result has already been consumed.");
        try {
            if (!basePendingResult.A0A.await(0L, timeUnit)) {
                basePendingResult.A0A(Status.A0A);
            }
        } catch (InterruptedException unused) {
            basePendingResult.A0A(Status.A07);
        }
        C1ZW.A09(BasePendingResult.A03(basePendingResult), "Result is not ready.");
        this.A03.A02(this.A01.AIM(BasePendingResult.A00(basePendingResult)));
    }
}
