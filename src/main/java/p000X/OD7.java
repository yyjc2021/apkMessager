package p000X;

import android.content.Context;
import android.security.KeyChain;
import android.security.KeyChainException;
import android.webkit.ClientCertRequest;

/* loaded from: classes9.dex */
public final class OD7 implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWebViewClient$PrivateCertificateGetter";
    public final ClientCertRequest A00;
    public final String A01;
    public final /* synthetic */ LVI A02;

    public OD7(ClientCertRequest clientCertRequest, LVI lvi, String str) {
        this.A02 = lvi;
        this.A00 = clientCertRequest;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException, KeyChainException {
        try {
            Context context = this.A02.A02;
            String str = this.A01;
            this.A00.proceed(KeyChain.getPrivateKey(context, str), KeyChain.getCertificateChain(context, str));
        } catch (Exception unused) {
            this.A00.ignore();
        }
    }
}
