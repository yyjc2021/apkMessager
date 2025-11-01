package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Nes, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49005Nes implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$PartiesPasswordAuthOperation";
    public final PasswordCredentials A00;
    public final /* synthetic */ NjO A01;

    public C49005Nes(PasswordCredentials passwordCredentials, NjO njO) {
        this.A01 = njO;
        this.A00 = passwordCredentials;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NjO njO = this.A01;
        String strA0a = AbstractC44813L6s.A0a(njO);
        String strBGI = AbstractC44812L6r.A0l(njO).BGI(C1YC.A0A, null);
        C48187MvZ c48187MvZ = new C48187MvZ(this.A00, strA0a, strBGI, null, null, null, null, null, C18P.A1Q(101239));
        C1UK c1uk = (C1UK) ECG.A0q();
        C49508Nph c49508Nph = njO.A0C;
        Class<?> cls = getClass();
        FacebookCredentials facebookCredentials = ((AuthenticationResultImpl) ((AuthenticationResult) c1uk.A05(CallerContext.A09(cls, NjO.__redex_internal_original_name), c49508Nph, null, c48187MvZ))).A00;
        return c1uk.A05(CallerContext.A09(cls, NjO.__redex_internal_original_name), c49508Nph, null, new C48187MvZ(new PasswordCredentials(facebookCredentials.A07, C0RG.A04, facebookCredentials.A06), strA0a, strBGI, null, null, null, null, null, C18P.A1Q(101239)));
    }
}
