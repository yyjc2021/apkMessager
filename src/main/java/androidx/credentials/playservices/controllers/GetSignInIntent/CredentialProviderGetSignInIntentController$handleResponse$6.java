package androidx.credentials.playservices.controllers.GetSignInIntent;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C45017LKl;

/* loaded from: classes9.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$6 extends C0RQ implements Function0 {

    /* renamed from: $e */
    public final /* synthetic */ C45017LKl f3495$e;
    public final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$6(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, C45017LKl c45017LKl) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.f3495$e = c45017LKl;
    }

    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, C45017LKl c45017LKl) {
        C24750yX.A0I(credentialProviderGetSignInIntentController, c45017LKl);
        credentialProviderGetSignInIntentController.getCallback().C3M(c45017LKl);
    }

    /* renamed from: invoke */
    public final void m537invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        final C45017LKl c45017LKl = this.f3495$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$6$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$6.invoke$lambda$0(credentialProviderGetSignInIntentController, c45017LKl);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m537invoke();
        return C0Es.A00;
    }
}
