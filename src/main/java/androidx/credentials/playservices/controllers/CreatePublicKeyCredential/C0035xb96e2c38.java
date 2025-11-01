package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.MMD;

/* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$4 */
/* loaded from: classes9.dex */
public final class C0035xb96e2c38 extends C0RQ implements Function0 {
    public final /* synthetic */ MMD $exception;
    public final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0035xb96e2c38(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, MMD mmd) {
        super(0);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
        this.$exception = mmd;
    }

    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, MMD mmd) {
        C24750yX.A0G(credentialProviderCreatePublicKeyCredentialController, 0);
        InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
        if (interfaceC50497OVo == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC50497OVo.C3M(mmd);
    }

    /* renamed from: invoke */
    public final void m520invoke() {
        final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
        Executor executor = credentialProviderCreatePublicKeyCredentialController.executor;
        if (executor == null) {
            C24750yX.A0O("executor");
            throw C0RU.createAndThrow();
        }
        final MMD mmd = this.$exception;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C0035xb96e2c38.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, mmd);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m520invoke();
        return C0Es.A00;
    }
}
