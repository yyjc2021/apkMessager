package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.Gj6 */
/* loaded from: classes7.dex */
public final class C35014Gj6 implements InterfaceC36336HOl {
    public Context A00;
    public InterfaceC12750aj A01;

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A04;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        C52W c52w = (C52W) this.A01.get();
        N3P n3p = new N3P();
        n3p.A00(this.A00);
        ECK.A1S(n3p, c52w, FN1.A0P);
        return true;
    }
}
