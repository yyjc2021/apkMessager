package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.GjB */
/* loaded from: classes7.dex */
public final class C35018GjB implements InterfaceC36336HOl {
    public final C35017GjA A00 = (C35017GjA) C273418w.A0D(C273318u.A00(101278));

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A08;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        C24750yX.A0G(context, 0);
        C18Q.A0W(fbUserSession, callToAction, callToActionContextParams);
        if (C18N.A1X(C1CO.A08(), 36318449613420407L)) {
            return this.A00.BQ4(context, fbUserSession, callToActionContextParams, callToAction);
        }
        return false;
    }
}
