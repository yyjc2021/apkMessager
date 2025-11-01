package androidx.credentials.playservices.controllers.BeginSignIn;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.MME;

/* loaded from: classes9.dex */
public final class CredentialProviderBeginSignInController$handleResponse$2 extends C0RQ implements Function1 {
    public final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$2(CredentialProviderBeginSignInController credentialProviderBeginSignInController) {
        super(1);
        this.this$0 = credentialProviderBeginSignInController;
    }

    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, MME mme) {
        C24750yX.A0I(credentialProviderBeginSignInController, mme);
        credentialProviderBeginSignInController.getCallback().C3M(mme);
    }

    public final void invoke(final MME mme) {
        C24750yX.A0G(mme, 0);
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$2.invoke$lambda$0(credentialProviderBeginSignInController, mme);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MME) obj);
        return C0Es.A00;
    }
}
