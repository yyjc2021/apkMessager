package p000X;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes9.dex */
public final class O2J implements OVG {
    public final /* synthetic */ BasePendingResult A00;
    public final /* synthetic */ C35061fG A01;

    public O2J(BasePendingResult basePendingResult, C35061fG c35061fG) {
        this.A01 = c35061fG;
        this.A00 = basePendingResult;
    }

    @Override // p000X.OVG
    public final void BwQ(Status status) {
        this.A01.A00.remove(this.A00);
    }
}
