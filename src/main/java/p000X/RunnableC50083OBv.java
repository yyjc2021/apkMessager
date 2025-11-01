package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;

/* renamed from: X.OBv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50083OBv implements Runnable {
    public static final String __redex_internal_original_name = "PhotosUploadAuthOperationHandler$onAuthCompleteInternal$1";
    public final /* synthetic */ AuthenticationResult A00;
    public final /* synthetic */ C48087MtP A01;

    public RunnableC50083OBv(AuthenticationResult authenticationResult, C48087MtP c48087MtP) {
        this.A00 = authenticationResult;
        this.A01 = c48087MtP;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((InterfaceC50523OWr) C273518x.A01(196912)).AAd(this.A00);
    }
}
