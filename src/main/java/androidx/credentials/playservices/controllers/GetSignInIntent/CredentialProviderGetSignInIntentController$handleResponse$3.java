package androidx.credentials.playservices.controllers.GetSignInIntent;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.MO9;

/* loaded from: classes9.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$3 extends C0RQ implements Function0 {
    public final /* synthetic */ MO9 $response;
    public final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$3(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, MO9 mo9) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.$response = mo9;
    }

    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, MO9 mo9) {
        C24750yX.A0I(credentialProviderGetSignInIntentController, mo9);
        credentialProviderGetSignInIntentController.getCallback().onResult(mo9);
    }

    /* renamed from: invoke */
    public final void m532invoke() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        final MO9 mo9 = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$3.invoke$lambda$0(credentialProviderGetSignInIntentController, mo9);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m532invoke();
        return C0Es.A00;
    }
}
