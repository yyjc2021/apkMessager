package p000X;

import android.os.OutcomeReceiver;

/* renamed from: X.NRo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48756NRo implements OutcomeReceiver {
    public final /* synthetic */ long A00;
    public final /* synthetic */ NFQ A01;

    public C48756NRo(NFQ nfq, long j) {
        this.A01 = nfq;
        this.A00 = j;
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onError(Throwable th) {
        C24750yX.A0G(th, 0);
        AbstractC93744aC.A0O(this.A01.A03).flowEndFail(this.A00, "REGISTRATION_ERROR", th.toString());
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(Object obj) {
        AbstractC93744aC.A0O(this.A01.A03).flowEndSuccess(this.A00);
    }
}
