package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class F0p extends AbstractC51642Owp {
    public static final String __redex_internal_original_name = "AddressPickerLocationSearchResultsFragment";
    public C49596NrB A00;
    public C35185Glz A01;

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC51642Owp, p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(460);
        Context contextRequireContext = requireContext();
        AbstractC272018e.A0F(c4mp);
        try {
            CallerContext callerContext = C49596NrB.A02;
            C24750yX.A0G(fbUserSessionA0L, 2);
            C49596NrB c49596NrB = new C49596NrB();
            c49596NrB.A00 = contextRequireContext;
            c49596NrB.A01 = fbUserSessionA0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A00 = c49596NrB;
            this.A01 = (C35185Glz) AbstractC272018e.A05(99540);
            super.A1S(bundle);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC51642Owp
    public InterfaceC44275Ktw A1X() {
        C49596NrB c49596NrB = this.A00;
        if (c49596NrB != null) {
            return c49596NrB;
        }
        C24750yX.A0O("addressPickerPlacesFetcher");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC51642Owp
    public InterfaceC55678Rmf A1Y() {
        C35185Glz c35185Glz = this.A01;
        if (c35185Glz != null) {
            return c35185Glz;
        }
        C24750yX.A0O("addressPickerPlacesResultTransformer");
        throw C0RU.createAndThrow();
    }
}
