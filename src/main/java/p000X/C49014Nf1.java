package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;

/* renamed from: X.Nf1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49014Nf1 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$PageAdminAuthOperation";
    public final ViewerContext A00;
    public final String A01;
    public final /* synthetic */ NjO A02;

    public C49014Nf1(NjO njO, ViewerContext viewerContext, String str) {
        this.A02 = njO;
        this.A00 = viewerContext;
        this.A01 = str;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        String str = this.A01;
        if (AbstractC29281Ij.A0A(str)) {
            NjO njO = this.A02;
            if (!((C34101G5h) njO.A0k.get()).A07) {
                C1UK c1ukA0W = AbstractC44812L6r.A0W();
                C863740i c863740i = new C863740i();
                c863740i.A07 = this.A00.mAuthToken;
                return (AuthenticationResult) c1ukA0W.A05(CallerContext.A09(getClass(), NjO.__redex_internal_original_name), AbstractC44810L6p.A0F(njO.A0a), c863740i, null);
            }
        }
        ViewerContext viewerContext = this.A00;
        String str2 = viewerContext.mUserId;
        return new AuthenticationResultImpl(new FacebookCredentials(str2, viewerContext.mAuthToken, null, null, viewerContext.mSessionCookiesString, viewerContext.mSessionSecret, viewerContext.mSessionKey, viewerContext.mUsername, viewerContext.A00, false), TriState.UNSET, str2, null, str, null);
    }
}
