package p000X;

import com.google.android.gms.location.LocationSettingsResult;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O2N implements OVH {
    public final /* synthetic */ J4E A00;
    public final /* synthetic */ L7H A01;
    public final /* synthetic */ SettableFuture A02;

    public O2N(J4E j4e, L7H l7h, SettableFuture settableFuture) {
        this.A00 = j4e;
        this.A01 = l7h;
        this.A02 = settableFuture;
    }

    @Override // p000X.OVH
    public /* bridge */ /* synthetic */ void CQO(C4JL c4jl) {
        LocationSettingsResult locationSettingsResult = (LocationSettingsResult) c4jl;
        try {
            this.A01.A08();
            SettableFuture settableFuture = this.A02;
            Preconditions.checkNotNull(locationSettingsResult);
            int i = locationSettingsResult.A00.A00;
            Integer num = i != 0 ? i != 6 ? i != 8502 ? C0RG.A0Y : C0RG.A01 : C0RG.A0C : C0RG.A00;
            MQY mqy = new MQY();
            mqy.A01 = num;
            mqy.A00 = locationSettingsResult;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFuture.set(mqy);
        } catch (Exception e) {
            this.A02.setException(e);
        }
    }
}
