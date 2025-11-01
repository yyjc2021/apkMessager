package androidx.credentials.playservices.controllers.BeginSignIn;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C03G;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class CredentialProviderBeginSignInController$handleResponse$4 extends C0RQ implements Function0 {
    public final /* synthetic */ C03G $exception;
    public final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$4(CredentialProviderBeginSignInController credentialProviderBeginSignInController, C03G c03g) {
        super(0);
        this.this$0 = credentialProviderBeginSignInController;
        this.$exception = c03g;
    }

    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, C03G c03g) {
        C24750yX.A0I(credentialProviderBeginSignInController, c03g);
        credentialProviderBeginSignInController.getCallback().C3M(c03g.element);
    }

    /* renamed from: invoke */
    public final void m513invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        final C03G c03g = this.$exception;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$4.invoke$lambda$0(credentialProviderBeginSignInController, c03g);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m513invoke();
        return C0Es.A00;
    }
}
