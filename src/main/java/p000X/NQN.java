package p000X;

import android.adservices.common.AdServicesOutcomeReceiver;

/* loaded from: classes9.dex */
public final class NQN implements AdServicesOutcomeReceiver {
    public final /* synthetic */ long A00;
    public final /* synthetic */ NFQ A01;

    public NQN(NFQ nfq, long j) {
        this.A01 = nfq;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ void onError(Throwable th) {
        C24750yX.A0G(th, 0);
        AbstractC93744aC.A0O(this.A01.A03).flowEndFail(this.A00, "REGISTRATION_ERROR", th.toString());
    }

    public void onResult(Object obj) {
        AbstractC93744aC.A0O(this.A01.A03).flowEndSuccess(this.A00);
    }
}
