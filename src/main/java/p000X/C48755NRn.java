package p000X;

import android.credentials.GetCredentialException;
import android.credentials.PrepareGetCredentialResponse;
import android.os.OutcomeReceiver;

/* renamed from: X.NRn */
/* loaded from: classes9.dex */
public final class C48755NRn implements OutcomeReceiver {
    public final /* synthetic */ InterfaceC50497OVo A00;
    public final /* synthetic */ LFE A01;

    public C48755NRn(InterfaceC50497OVo interfaceC50497OVo, LFE lfe) {
        this.A00 = interfaceC50497OVo;
        this.A01 = lfe;
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onError(Throwable th) {
        GetCredentialException getCredentialException = (GetCredentialException) th;
        C24750yX.A0G(getCredentialException, 0);
        this.A00.C3M(LFE.A04(getCredentialException));
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        PrepareGetCredentialResponse prepareGetCredentialResponse = (PrepareGetCredentialResponse) obj;
        C24750yX.A0G(prepareGetCredentialResponse, 0);
        this.A00.onResult(LFE.A02(prepareGetCredentialResponse));
    }
}
