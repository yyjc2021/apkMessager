package androidx.credentials.playservices.controllers.CreatePassword;

import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import kotlin.jvm.functions.Function2;
import p000X.C0L1;
import p000X.MMD;

/* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1 */
/* loaded from: classes9.dex */
public final /* synthetic */ class C0023x4c19f34c extends C0L1 implements Function2 {
    public C0023x4c19f34c(Object obj) {
        super(2, obj, CredentialProviderBaseController.Companion.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final MMD invoke(String str, String str2) {
        return ((CredentialProviderBaseController.Companion) this.receiver).m40x5e74af(str, str2);
    }
}
