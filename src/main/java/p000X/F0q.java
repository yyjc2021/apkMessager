package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F0q extends AbstractC51642Owp {
    public static final String __redex_internal_original_name = "NearbyPlacesSearchResultsFragment";
    public C49597NrC A00;
    public C35183Glx A01;

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC51642Owp, p000X.C62082rd
    public void A1S(Bundle bundle) {
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(469));
        try {
            CallerContext callerContext = C49597NrC.A02;
            C24750yX.A0G(fbUserSessionA0L, 2);
            C49597NrC c49597NrC = new C49597NrC();
            c49597NrC.A00 = contextRequireContext;
            c49597NrC.A01 = fbUserSessionA0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A00 = c49597NrC;
            this.A01 = (C35183Glx) AbstractC272018e.A05(99539);
            super.A1S(bundle);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC51642Owp
    public InterfaceC44275Ktw A1X() {
        C49597NrC c49597NrC = this.A00;
        if (c49597NrC != null) {
            return c49597NrC;
        }
        C24750yX.A0O("nearbyPlaceGraphQLFetcher");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC51642Owp
    public InterfaceC55678Rmf A1Y() {
        C35183Glx c35183Glx = this.A01;
        if (c35183Glx != null) {
            return c35183Glx;
        }
        C24750yX.A0O("nearbyPlacesGraphQLTransformer");
        throw C0RU.createAndThrow();
    }
}
