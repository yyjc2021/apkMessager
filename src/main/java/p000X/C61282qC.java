package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpRequest;

/* renamed from: X.2qC */
/* loaded from: classes2.dex */
public final class C61282qC {
    public final Map A00;

    public C61282qC() {
        HashMap map = new HashMap();
        this.A00 = map;
        map.put("X-ZERO-CATEGORY", "dialtone");
    }

    public final void A00(HttpRequest httpRequest) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((Boolean) AbstractC272018e.A05(114732)).booleanValue() || C18N.A1X(C1CO.A08(), 36319497585835372L)) {
            return;
        }
        httpRequest.addHeader("X-ZERO-CATEGORY", "dialtone");
    }
}
