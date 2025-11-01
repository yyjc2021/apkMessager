package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.impl.client.RequestWrapper;

/* renamed from: X.2qP */
/* loaded from: classes2.dex */
public final class C61382qP {
    public static final C28051Cd A02 = (C28051Cd) AbstractC28041Cc.A04.A06("zero_debug_http_filter_enabled");
    public final C0M4 A00 = new C271818c(65663);
    public final List A01 = new ArrayList();

    public void A00(RequestWrapper requestWrapper) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        boolean zAc7 = ((FbSharedPreferences) this.A00.get()).Ac7(A02, false);
        List list = this.A01;
        if (zAc7) {
            URI uri = requestWrapper.getURI();
            Preconditions.checkNotNull(uri);
            list.add(0, uri.toString());
        } else {
            if (list.isEmpty()) {
                return;
            }
            list.clear();
        }
    }
}
