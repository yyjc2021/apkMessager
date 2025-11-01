package androidx.credentials.playservices.controllers.CreatePassword;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.MMD;

/* loaded from: classes9.dex */
public final class CredentialProviderCreatePasswordController$handleResponse$2 extends C0RQ implements Function1 {
    public final /* synthetic */ CredentialProviderCreatePasswordController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreatePasswordController$handleResponse$2(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController) {
        super(1);
        this.this$0 = credentialProviderCreatePasswordController;
    }

    public static final void invoke$lambda$0(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController, MMD mmd) {
        C24750yX.A0I(credentialProviderCreatePasswordController, mmd);
        InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePasswordController.callback;
        if (interfaceC50497OVo == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC50497OVo.C3M(mmd);
    }

    public final void invoke(final MMD mmd) {
        C24750yX.A0G(mmd, 0);
        final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = this.this$0;
        Executor executor = credentialProviderCreatePasswordController.executor;
        if (executor == null) {
            C24750yX.A0O("executor");
            throw C0RU.createAndThrow();
        }
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePasswordController$handleResponse$2.invoke$lambda$0(credentialProviderCreatePasswordController, mmd);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MMD) obj);
        return C0Es.A00;
    }
}
