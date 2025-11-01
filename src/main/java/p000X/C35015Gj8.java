package p000X;

import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Gj8 */
/* loaded from: classes7.dex */
public final class C35015Gj8 implements InterfaceC36336HOl {
    public UriMatcher A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;
    public Map A05;
    public Set A06;

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0D;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0039  */
    @Override // p000X.InterfaceC36336HOl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) throws NumberFormatException {
        boolean z;
        Uri uri = callToAction.A01;
        if (uri == null) {
            uri = callToAction.A00;
        }
        if (uri == null || !(AnonymousClass001.A1Q(uri, "fb-messenger") || (AnonymousClass001.A1Q(uri, "fb") && "messaging".equals(uri.getHost())))) {
            return false;
        }
        if (uri.getAuthority() != null) {
            z = uri.getAuthority().equals("3pp_checkout");
        }
        if (z) {
            ((C140926iV) this.A03.get()).A0M((Context) this.A01.get(), uri, fbUserSession, "ThirdPartyPlatformOpenNativeHandler.handleCallToAction");
            return true;
        }
        if (uri.getAuthority() != null && uri.getAuthority().equals("p2m_3pp")) {
            ((C140926iV) this.A03.get()).A0L((Context) this.A01.get(), uri, fbUserSession, EnumC93794aH.A15);
            return true;
        }
        int iMatch = this.A00.match(uri);
        if (iMatch == -1 || !((AbstractC32952Ffu) AbstractC93744aC.A0h(this.A05, iMatch)).A03((Context) this.A01.get(), uri, fbUserSession, callToActionContextParams, callToAction)) {
            return ((GSD) this.A02.get()).A05((Context) this.A01.get(), uri.toString());
        }
        return true;
    }
}
