package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.New, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49009New implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$8";
    public final /* synthetic */ AuthenticationResult A00;
    public final /* synthetic */ NjO A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ String A03;

    public C49009New(AuthenticationResult authenticationResult, NjO njO, FbUserSession fbUserSession, String str) {
        this.A01 = njO;
        this.A00 = authenticationResult;
        this.A02 = fbUserSession;
        this.A03 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        AuthenticationResult authenticationResult = this.A00;
        return authenticationResult == null ? this.A01.A0N(this.A03) : authenticationResult;
    }
}
