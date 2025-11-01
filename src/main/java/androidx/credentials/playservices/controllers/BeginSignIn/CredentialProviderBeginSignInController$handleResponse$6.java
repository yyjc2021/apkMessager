package androidx.credentials.playservices.controllers.BeginSignIn;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C45017LKl;

/* loaded from: classes9.dex */
public final class CredentialProviderBeginSignInController$handleResponse$6 extends C0RQ implements Function0 {

    /* renamed from: $e */
    public final /* synthetic */ C45017LKl f3489$e;
    public final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$6(CredentialProviderBeginSignInController credentialProviderBeginSignInController, C45017LKl c45017LKl) {
        super(0);
        this.this$0 = credentialProviderBeginSignInController;
        this.f3489$e = c45017LKl;
    }

    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, C45017LKl c45017LKl) {
        C24750yX.A0I(credentialProviderBeginSignInController, c45017LKl);
        credentialProviderBeginSignInController.getCallback().C3M(c45017LKl);
    }

    /* renamed from: invoke */
    public final void m515invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        final C45017LKl c45017LKl = this.f3489$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$6$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$6.invoke$lambda$0(credentialProviderBeginSignInController, c45017LKl);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m515invoke();
        return C0Es.A00;
    }
}
