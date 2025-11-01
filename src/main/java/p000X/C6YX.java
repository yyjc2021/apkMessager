package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Collection;

/* renamed from: X.6YX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YX {
    public final FbUserSession A00;
    public final C0K4 A01;
    public final String[] A02;

    public C6YX(Fragment fragment, FbUserSession fbUserSession, String[] strArr) {
        C24750yX.A0G(fragment, 3);
        this.A00 = fbUserSession;
        this.A02 = strArr;
        this.A01 = AnonymousClass016.A01(new C186568qF(fragment, 49));
    }

    public final void A00(Collection collection, long j) {
        C24750yX.A0G(collection, 2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "composer_drag_and_drop");
        if (c62112rgA0A.isSampled() && ((InterfaceC165107nL) this.A01.getValue()).BRi(this.A02) && C18N.A1X(C1CO.A08(), 2342159405832875072L)) {
            c62112rgA0A.A7f("drag_type", "drag_drop");
            c62112rgA0A.A6X("media_count", Long.valueOf(j));
            c62112rgA0A.A7f("mime_type", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, collection, null));
            c62112rgA0A.Beo();
        }
    }
}
