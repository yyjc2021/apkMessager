package androidx.credentials.playservices.controllers.CreatePassword;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.MO8;

/* loaded from: classes9.dex */
public final class CredentialProviderCreatePasswordController$handleResponse$3 extends C0RQ implements Function0 {
    public final /* synthetic */ MO8 $response;
    public final /* synthetic */ CredentialProviderCreatePasswordController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreatePasswordController$handleResponse$3(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController, MO8 mo8) {
        super(0);
        this.this$0 = credentialProviderCreatePasswordController;
        this.$response = mo8;
    }

    public static final void invoke$lambda$0(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController, MO8 mo8) {
        C24750yX.A0I(credentialProviderCreatePasswordController, mo8);
        InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePasswordController.callback;
        if (interfaceC50497OVo == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC50497OVo.onResult(mo8);
    }

    /* renamed from: invoke */
    public final void m517invoke() {
        final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = this.this$0;
        Executor executor = credentialProviderCreatePasswordController.executor;
        if (executor == null) {
            C24750yX.A0O("executor");
            throw C0RU.createAndThrow();
        }
        final MO8 mo8 = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$handleResponse$3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePasswordController$handleResponse$3.invoke$lambda$0(credentialProviderCreatePasswordController, mo8);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m517invoke();
        return C0Es.A00;
    }
}
