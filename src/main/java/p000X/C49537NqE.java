package p000X;

import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.iface.TigonErrorCode;

/* renamed from: X.NqE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49537NqE implements OWQ {

    /* renamed from: $t */
    public final int f2893$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C49537NqE(Object obj, Object obj2, String str, int i) {
        this.f2893$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
    }

    @Override // p000X.OWQ
    public void onFailure(Exception exc) {
        boolean z = exc instanceof TigonErrorException;
        if (this.f2893$t != 0) {
            if (z) {
                TigonErrorException tigonErrorException = (TigonErrorException) exc;
                TigonError tigonError = tigonErrorException.tigonError;
                if (tigonError.category != TigonErrorCode.NONE && "ConnectionStackPlugins".equals(tigonError.errorDomain)) {
                    AbstractC44814L6t.A1C(C18N.A0I(((C49539NqG) this.A00).A00), C09D.A01("DualDirectionalPaginationController", AbstractC10760Rg.A0V("Transcient error from GraphQL service with code ", tigonErrorException.tigonError.domainErrorCode)), exc);
                }
            }
            C44101wk c44101wk = (C44101wk) this.A01;
            C89744Gn c89744GnA02 = C38747IXk.A02(c44101wk);
            C49539NqG c49539NqG = (C49539NqG) this.A00;
            String str = this.A02;
            MI5 mi5 = c89744GnA02 == null ? MI5.A02 : MI5.A09;
            C48162Muw c48162Muw = new C48162Muw();
            c48162Muw.A05 = str;
            c48162Muw.A04 = exc.getMessage();
            c48162Muw.A02 = exc;
            C49539NqG.A01(c44101wk, c49539NqG, c48162Muw, mi5, null, str);
            return;
        }
        if (z) {
            TigonErrorException tigonErrorException2 = (TigonErrorException) exc;
            TigonError tigonError2 = tigonErrorException2.tigonError;
            if (tigonError2.category != TigonErrorCode.NONE && "ConnectionStackPlugins".equals(tigonError2.errorDomain)) {
                AbstractC44814L6t.A1C(C18N.A0I(((C49538NqF) this.A00).A00), C09D.A01("DispatchEventPaginationController", AbstractC10760Rg.A0V("Transcient error from GraphQL service with code ", tigonErrorException2.tigonError.domainErrorCode)), exc);
            }
        }
        C44101wk c44101wk2 = (C44101wk) this.A01;
        C89744Gn c89744GnA022 = C38747IXk.A02(c44101wk2);
        C49538NqF c49538NqF = (C49538NqF) this.A00;
        String str2 = this.A02;
        MI5 mi52 = c89744GnA022 == null ? MI5.A02 : MI5.A09;
        C48162Muw c48162Muw2 = new C48162Muw();
        c48162Muw2.A05 = str2;
        c48162Muw2.A04 = exc.getMessage();
        c48162Muw2.A02 = exc;
        C49538NqF.A01(c44101wk2, c49538NqF, c48162Muw2, mi52, null, str2);
    }

    @Override // p000X.OWQ
    public void onSuccess() {
        int i = this.f2893$t;
        Object obj = this.A00;
        if (i != 0) {
            C49539NqG.A03((C44101wk) this.A01, (C49539NqG) obj, MI5.A01, null, this.A02);
        } else {
            C49538NqF.A02((C44101wk) this.A01, (C49538NqF) obj, MI5.A01, null, this.A02);
        }
    }
}
