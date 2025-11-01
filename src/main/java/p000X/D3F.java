package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.PointEditor;

/* loaded from: classes6.dex */
public final class D3F {
    public final C273418w A00 = C273318u.A00(82415);
    public final C273418w A03 = C273518x.A00(67398);
    public final C273418w A02 = C273318u.A00(82416);
    public final C273418w A01 = C273318u.A00(67896);

    public static final void A00(FbUserSession fbUserSession, Long l, String str, int i) {
        PointEditor pointEditorAddPointData;
        C26112CSg c26112CSg = (C26112CSg) C1C7.A05(fbUserSession, 82414);
        if (l == null) {
            pointEditorAddPointData = AbstractC93744aC.A0O(c26112CSg.A01).markPointWithEditor(c26112CSg.A00, "toggle_off_confirm").addPointData("pause_options", str).addPointData("pause_option_chosen", i);
        } else {
            pointEditorAddPointData = AbstractC93744aC.A0O(c26112CSg.A01).markPointWithEditor(c26112CSg.A00, "toggle_off_confirm").addPointData("pause_options", str).addPointData("pause_option_chosen", i).addPointData("presence_disabled_duration_ms", l.longValue());
        }
        pointEditorAddPointData.markerEditingCompleted();
    }
}
