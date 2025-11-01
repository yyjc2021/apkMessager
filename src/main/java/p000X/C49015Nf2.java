package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Nf2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49015Nf2 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$SsoAuthOperation";
    public final String A00;
    public final String A01;
    public final /* synthetic */ NjO A02;

    public C49015Nf2(NjO njO, String str, String str2) {
        this.A02 = njO;
        this.A00 = str;
        this.A01 = str2;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        NjO njO = this.A02;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        String str = this.A00;
        boolean zA1Q = C18P.A1Q(101239);
        String str2 = this.A01;
        return (AuthenticationResult) AbstractC44812L6r.A0W().A05(CallerContext.A09(getClass(), (str2.equals("sso_switch_account") && njO.A0v.A00.Ac4(18311940959460403L)) ? "MAGIC_LOGOUT_TAG" : NjO.__redex_internal_original_name), njO.A0D, null, new C48156Muq(str, strA0a, strBGI, str2, zA1Q));
    }
}
