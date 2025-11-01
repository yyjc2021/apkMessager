package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.4Wb */
/* loaded from: classes3.dex */
public final class C92764Wb implements InterfaceC36336HOl {
    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0L;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        C24750yX.A0G(callToAction, 2);
        return callToAction.A04 != null;
    }
}
