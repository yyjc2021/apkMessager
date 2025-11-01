package p000X;

import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import redex.C$StoreFenceHelper;

/* renamed from: X.NRp */
/* loaded from: classes9.dex */
public final class C48757NRp implements OutcomeReceiver {
    public final /* synthetic */ MTF A00;
    public final /* synthetic */ InterfaceC50497OVo A01;
    public final /* synthetic */ LFE A02;

    public C48757NRp(MTF mtf, InterfaceC50497OVo interfaceC50497OVo, LFE lfe) {
        this.A01 = interfaceC50497OVo;
        this.A00 = mtf;
        this.A02 = lfe;
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onError(Throwable th) {
        CreateCredentialException createCredentialException = (CreateCredentialException) th;
        C24750yX.A0G(createCredentialException, 0);
        this.A01.C3M(LFE.A03(createCredentialException));
    }

    @Override // android.os.OutcomeReceiver
    public /* bridge */ /* synthetic */ void onResult(Object obj) throws MM2 {
        MO8 lkl;
        CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) obj;
        C24750yX.A0G(createCredentialResponse, 0);
        InterfaceC50497OVo interfaceC50497OVo = this.A01;
        String str = this.A00.A03;
        Bundle data = createCredentialResponse.getData();
        C24750yX.A0C(data);
        try {
            if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                lkl = new LKM();
                lkl.A00 = data;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (!str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    throw new MM2();
                }
                try {
                    String string = data.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
                    C24750yX.A0F(string);
                    lkl = new LKN(string, data);
                } catch (Exception unused) {
                    throw new MM2();
                }
            }
        } catch (MM2 unused2) {
            lkl = new LKL();
            lkl.A00 = data;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (str.length() <= 0) {
                throw AnonymousClass001.A0L("type should not be empty");
            }
        }
        interfaceC50497OVo.onResult(lkl);
    }
}
