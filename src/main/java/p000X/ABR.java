package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* loaded from: classes5.dex */
public final class ABR implements InterfaceC36336HOl {
    public final C273418w A00 = C273318u.A00(82849);

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0U;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        C24750yX.A0I(context, fbUserSession);
        C24750yX.A0G(callToActionContextParams, 3);
        return ((C21082A5y) C273418w.A0D(this.A00)).A04(context, fbUserSession, callToActionContextParams.A05, callToActionContextParams.A06, null, null);
    }
}
