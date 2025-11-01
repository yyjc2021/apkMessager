package androidx.credentials.playservices.controllers.BeginSignIn;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.MO9;

/* loaded from: classes9.dex */
public final class CredentialProviderBeginSignInController$handleResponse$3 extends C0RQ implements Function0 {
    public final /* synthetic */ MO9 $response;
    public final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$3(CredentialProviderBeginSignInController credentialProviderBeginSignInController, MO9 mo9) {
        super(0);
        this.this$0 = credentialProviderBeginSignInController;
        this.$response = mo9;
    }

    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, MO9 mo9) {
        C24750yX.A0I(credentialProviderBeginSignInController, mo9);
        credentialProviderBeginSignInController.getCallback().onResult(mo9);
    }

    /* renamed from: invoke */
    public final void m512invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        final MO9 mo9 = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$3.invoke$lambda$0(credentialProviderBeginSignInController, mo9);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m512invoke();
        return C0Es.A00;
    }
}
