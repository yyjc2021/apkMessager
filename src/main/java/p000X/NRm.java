package p000X;

import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.OutcomeReceiver;

/* loaded from: classes9.dex */
public final class NRm implements OutcomeReceiver {
    public final /* synthetic */ InterfaceC50497OVo A00;
    public final /* synthetic */ LFE A01;

    public NRm(InterfaceC50497OVo interfaceC50497OVo, LFE lfe) {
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
        GetCredentialResponse getCredentialResponse = (GetCredentialResponse) obj;
        C24750yX.A0G(getCredentialResponse, 0);
        this.A00.onResult(LFE.A01(getCredentialResponse));
    }
}
