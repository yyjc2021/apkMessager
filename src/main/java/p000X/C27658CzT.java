package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* renamed from: X.CzT */
/* loaded from: classes6.dex */
public final class C27658CzT {
    public static final void A00(CNG cng, CNH cnh, FbUserSession fbUserSession, String str, String str2, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1351));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("app_id", Long.valueOf(AbstractC22360AkL.A0A(str)));
            AbstractC22352AkD.A1D(c62112rgA0A, str2);
            c62112rgA0A.A7f("button_type", "tos_root");
            c62112rgA0A.A5q(cng, AbstractC93724aA.A00(143));
            AbstractC22352AkD.A1E(c62112rgA0A, map);
            c62112rgA0A.A7f("logging_session_id", null);
            c62112rgA0A.A5q(cnh, "login_surface");
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "native_tos");
            c62112rgA0A.A7f("ui_surface", "continue_as_gamer");
            c62112rgA0A.Beo();
        }
    }
}
