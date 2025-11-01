package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.iface.TigonErrorCode;

/* renamed from: X.NqD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49536NqD implements OWQ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C44101wk A01;
    public final /* synthetic */ C49539NqG A02;
    public final /* synthetic */ String A03;

    public C49536NqD(FbUserSession fbUserSession, C44101wk c44101wk, C49539NqG c49539NqG, String str) {
        this.A02 = c49539NqG;
        this.A01 = c44101wk;
        this.A03 = str;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OWQ
    public void onFailure(Exception exc) {
        if (exc instanceof TigonErrorException) {
            TigonErrorException tigonErrorException = (TigonErrorException) exc;
            TigonError tigonError = tigonErrorException.tigonError;
            if (tigonError.category != TigonErrorCode.NONE && "ConnectionStackPlugins".equals(tigonError.errorDomain)) {
                AbstractC44814L6t.A1C(C18N.A0I(this.A02.A00), C09D.A01("DualDirectionalPaginationController", AbstractC10760Rg.A0V("Transcient error from GraphQL service with code ", tigonErrorException.tigonError.domainErrorCode)), exc);
            }
        }
        if (!C18N.A1X(C1CO.A08(), 36315962828728811L)) {
            C49539NqG.A04(this.A01, this.A02, MI5.A05, null, this.A03);
            return;
        }
        C44101wk c44101wk = this.A01;
        C89744Gn c89744GnA02 = C38747IXk.A02(c44101wk);
        C49539NqG c49539NqG = this.A02;
        String str = this.A03;
        MI5 mi5 = c89744GnA02 == null ? MI5.A05 : MI5.A07;
        C48162Muw c48162Muw = new C48162Muw();
        c48162Muw.A05 = str;
        c48162Muw.A04 = exc.getMessage();
        c48162Muw.A02 = exc;
        C49539NqG.A02(c44101wk, c49539NqG, c48162Muw, mi5, null, str);
    }

    @Override // p000X.OWQ
    public void onSuccess() {
        C49539NqG c49539NqG = this.A02;
        C49539NqG.A04(this.A01, c49539NqG, MI5.A04, null, this.A03);
    }
}
