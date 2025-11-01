package p000X;

import android.os.OutcomeReceiver;

/* renamed from: X.NRl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48754NRl implements OutcomeReceiver {
    public final /* synthetic */ InterfaceC50497OVo A00;

    public C48754NRl(InterfaceC50497OVo interfaceC50497OVo) {
        this.A00 = interfaceC50497OVo;
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onError(Throwable th) {
        this.A00.C3M(new LKW("android.credentials.ClearCredentialStateException.TYPE_UNKNOWN", null));
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        this.A00.onResult(null);
    }
}
