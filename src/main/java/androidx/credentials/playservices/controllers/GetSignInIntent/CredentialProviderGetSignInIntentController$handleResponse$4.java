package androidx.credentials.playservices.controllers.GetSignInIntent;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C03G;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$4 extends C0RQ implements Function0 {
    public final /* synthetic */ C03G $exception;
    public final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$4(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, C03G c03g) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.$exception = c03g;
    }

    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, C03G c03g) {
        C24750yX.A0I(credentialProviderGetSignInIntentController, c03g);
        credentialProviderGetSignInIntentController.getCallback().C3M(c03g.element);
    }

    /* renamed from: invoke */
    public final void m534invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        final C03G c03g = this.$exception;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$4.invoke$lambda$0(credentialProviderGetSignInIntentController, c03g);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m534invoke();
        return C0Es.A00;
    }
}
