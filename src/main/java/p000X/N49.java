package p000X;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.CredentialManager;

/* loaded from: classes9.dex */
public abstract /* synthetic */ class N49 {
    public static Object A00(Context context, CredentialManager credentialManager, C48240Mxh c48240Mxh, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        CancellationSignal cancellationSignal = new CancellationSignal();
        c42811uKA0u.BUr(new U3P(cancellationSignal, 46));
        credentialManager.getCredentialAsync(context, c48240Mxh, cancellationSignal, new LBA(0), new LET(c42811uKA0u, 3));
        return c42811uKA0u.A0F();
    }

    public static Object A01(CredentialManager credentialManager, LEU leu, InterfaceC09350Kg interfaceC09350Kg) {
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        CancellationSignal cancellationSignal = new CancellationSignal();
        c42811uKA0u.BUr(new U3P(cancellationSignal, 47));
        credentialManager.prepareGetCredentialAsync(leu, cancellationSignal, new LBA(0), new LET(c42811uKA0u, 4));
        return c42811uKA0u.A0F();
    }
}
