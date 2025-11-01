package androidx.credentials.playservices.controllers.BeginSignIn;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.MME;

/* loaded from: classes9.dex */
public final class CredentialProviderBeginSignInController$handleResponse$5 extends C0RQ implements Function0 {

    /* renamed from: $e */
    public final /* synthetic */ MME f3488$e;
    public final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$5(CredentialProviderBeginSignInController credentialProviderBeginSignInController, MME mme) {
        super(0);
        this.this$0 = credentialProviderBeginSignInController;
        this.f3488$e = mme;
    }

    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, MME mme) {
        C24750yX.A0I(credentialProviderBeginSignInController, mme);
        credentialProviderBeginSignInController.getCallback().C3M(mme);
    }

    /* renamed from: invoke */
    public final void m514invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        final MME mme = this.f3488$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$5.invoke$lambda$0(credentialProviderBeginSignInController, mme);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m514invoke();
        return C0Es.A00;
    }
}
