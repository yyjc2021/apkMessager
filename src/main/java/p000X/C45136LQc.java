package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;

/* renamed from: X.LQc */
/* loaded from: classes9.dex */
public final class C45136LQc extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$39";
    public final /* synthetic */ AuthenticationResult A00;
    public final /* synthetic */ N1A A01;
    public final /* synthetic */ C48087MtP A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C45136LQc(AuthenticationResult authenticationResult, N1A n1a, C48087MtP c48087MtP, Class cls) {
        super(cls, "FbQPLAuthListener", "onUserAuthenticated");
        this.A01 = n1a;
        this.A00 = authenticationResult;
        this.A02 = c48087MtP;
    }
}
