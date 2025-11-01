package p000X;

import com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker;

/* renamed from: X.L9z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44883L9z implements C4LW {

    /* renamed from: $t */
    public final int f2673$t;

    public C44883L9z(int i) {
        this.f2673$t = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        switch (this.f2673$t) {
            case 0:
                C24750yX.A0G(th, 0);
                str = FederatedAnalyticsWorker.TAG;
                break;
            case 1:
                C24750yX.A0G(th, 0);
                str = com.facebook.papaya.client.engine.lightweight.FederatedAnalyticsWorker.TAG;
                break;
            case 2:
                C24750yX.A0G(th, 0);
                str = "SimCarrierInfoLogWorker";
                break;
            default:
                return;
        }
        C18960nH.A0H(str, "Background worker schedule failed", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
