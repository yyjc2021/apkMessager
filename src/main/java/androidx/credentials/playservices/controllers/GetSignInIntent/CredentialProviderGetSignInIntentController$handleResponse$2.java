package androidx.credentials.playservices.controllers.GetSignInIntent;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.MME;

/* loaded from: classes9.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$2 extends C0RQ implements Function1 {
    public final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$2(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController) {
        super(1);
        this.this$0 = credentialProviderGetSignInIntentController;
    }

    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, MME mme) {
        C24750yX.A0I(credentialProviderGetSignInIntentController, mme);
        credentialProviderGetSignInIntentController.getCallback().C3M(mme);
    }

    public final void invoke(final MME mme) {
        C24750yX.A0G(mme, 0);
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$2.invoke$lambda$0(credentialProviderGetSignInIntentController, mme);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MME) obj);
        return C0Es.A00;
    }
}
