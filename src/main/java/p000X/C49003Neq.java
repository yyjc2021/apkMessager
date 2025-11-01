package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;

/* renamed from: X.Neq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49003Neq implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$GraphQLPageAccountAuthOperation";
    public final String A00;
    public final /* synthetic */ NjO A01;

    public C49003Neq(NjO njO, String str) {
        this.A01 = njO;
        this.A00 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return (AuthenticationResult) AbstractC44813L6s.A0Y(AbstractC44810L6p.A0F(this.A01.A0Y), AbstractC44812L6r.A0W(), this, this.A00);
    }
}
