package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.GBi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34184GBi {
    public final void A00(Uri uri) {
        String strA00 = AbstractC93724aA.A00(44);
        if (uri != null) {
            A01(C1BN.A02(), C24750yX.A03(uri), strA00);
        }
    }

    public final void A01(FbUserSession fbUserSession, String str, String str2) {
        C62112rg c62112rgA0A;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36312758781810382L);
        InterfaceC12540aG interfaceC12540aGA00 = AbstractC187008qz.A00();
        if (zA1X) {
            c62112rgA0A = C18O.A0A(interfaceC12540aGA00, "ls_universal_link_click");
            if (!c62112rgA0A.isSampled()) {
                return;
            }
            ERM erm = new ERM();
            AbstractC165607oQ.A1I(erm, Property.SYMBOL_Z_ORDER_SOURCE, 0);
            erm.A07(TraceFieldType.Uri, str);
            AbstractC165607oQ.A1I(erm, "uri_type", zA0Q ? 1 : 0);
            erm.A06("uri_length", C18N.A0l(str.length()));
            c62112rgA0A.A7h(erm, "link");
            AbstractC22363AkO.A1C(new ERN(), c62112rgA0A, "");
        } else {
            c62112rgA0A = C18O.A0A(interfaceC12540aGA00, C18M.A00(1376));
            if (!c62112rgA0A.isSampled()) {
                return;
            }
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", AbstractC36434HSp.A00(118));
            c62112rgA0A.A7f("url", str);
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str2);
        }
        c62112rgA0A.Beo();
    }
}
