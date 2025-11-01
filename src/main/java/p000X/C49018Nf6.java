package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.TriState;

/* renamed from: X.Nf6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49018Nf6 implements InterfaceCallableC50861Ofk {
    public static final String __redex_internal_original_name = "AuthOperations$PageAccountAuthOperation";
    public final ViewerContext A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final /* synthetic */ NjO A04;

    public C49018Nf6(NjO njO, ViewerContext viewerContext, String str, String str2, String str3) {
        this.A04 = njO;
        this.A00 = viewerContext;
        this.A02 = str;
        this.A01 = str2;
        this.A03 = str3;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AuthenticationResult call() {
        String str = this.A01;
        if (!AbstractC29281Ij.A0A(str)) {
            String str2 = this.A03;
            if (!AbstractC29281Ij.A0A(str2) || ((C34101G5h) this.A04.A0k.get()).A07) {
                String str3 = this.A02;
                ViewerContext viewerContext = this.A00;
                return new AuthenticationResultImpl(new FacebookCredentials(str3, str, viewerContext.mUserId, viewerContext.mAuthToken, viewerContext.mSessionCookiesString, null, null, null, viewerContext.A00, false), TriState.UNSET, str3, null, str2, null);
            }
        }
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        C1UK c1ukA0W = AbstractC44812L6r.A0W();
        C863740i c863740i = new C863740i();
        NjO njO = this.A04;
        ViewerContext viewerContextBLm = njO.A05.BLm();
        if (!((C469524r) njO.A0q.get()).A04(fbUserSessionA06) || viewerContextBLm == null) {
            viewerContextBLm = this.A00;
        }
        c863740i.A07 = viewerContextBLm.mAuthToken;
        return (AuthenticationResult) AbstractC44813L6s.A0X(AbstractC44810L6p.A0F(njO.A0Z), c863740i, c1ukA0W, this, this.A02);
    }
}
