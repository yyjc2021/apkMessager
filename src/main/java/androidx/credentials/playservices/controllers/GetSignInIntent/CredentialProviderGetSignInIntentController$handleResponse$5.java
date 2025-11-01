package androidx.credentials.playservices.controllers.GetSignInIntent;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.MME;

/* loaded from: classes9.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$5 extends C0RQ implements Function0 {

    /* renamed from: $e */
    public final /* synthetic */ MME f3494$e;
    public final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$5(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, MME mme) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.f3494$e = mme;
    }

    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, MME mme) {
        C24750yX.A0I(credentialProviderGetSignInIntentController, mme);
        credentialProviderGetSignInIntentController.getCallback().C3M(mme);
    }

    /* renamed from: invoke */
    public final void m535invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        final MME mme = this.f3494$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$5.invoke$lambda$0(credentialProviderGetSignInIntentController, mme);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m535invoke();
        return C0Es.A00;
    }
}
