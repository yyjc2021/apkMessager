package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.MMD;

/* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$2 */
/* loaded from: classes9.dex */
public final class C0034xb96e2c36 extends C0RQ implements Function1 {
    public final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0034xb96e2c36(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController) {
        super(1);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
    }

    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, MMD mmd) {
        C24750yX.A0I(credentialProviderCreatePublicKeyCredentialController, mmd);
        InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
        if (interfaceC50497OVo == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC50497OVo.C3M(mmd);
    }

    public final void invoke(final MMD mmd) {
        C24750yX.A0G(mmd, 0);
        final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
        Executor executor = credentialProviderCreatePublicKeyCredentialController.executor;
        if (executor == null) {
            C24750yX.A0O("executor");
            throw C0RU.createAndThrow();
        }
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C0034xb96e2c36.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, mmd);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MMD) obj);
        return C0Es.A00;
    }
}
