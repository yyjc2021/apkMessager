package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.GSu */
/* loaded from: classes7.dex */
public final class C34446GSu {
    public C34421dv A00;
    public FbUserSession A01;
    public C273418w A02;
    public boolean A03;

    public static final QuickPerformanceLogger A00(C34446GSu c34446GSu) {
        return C273418w.A0C(c34446GSu.A02);
    }

    public static final void A01(C34446GSu c34446GSu) {
        if (A07(c34446GSu)) {
            C273418w.A0C(c34446GSu.A02).markerPoint(948058566, 0, "FETCH_STATUS_ONBOARDED");
            C273418w.A0C(c34446GSu.A02).markerEnd(948058566, 0, (short) 2);
        }
    }

    public static final void A02(C34446GSu c34446GSu) {
        if (A07(c34446GSu)) {
            C273418w.A0C(c34446GSu.A02).markerPoint(948058566, 0, "IS_META_OWNED_EB_ERROR");
            C273418w.A0C(c34446GSu.A02).markerEnd(948058566, 0, (short) 3);
        }
    }

    public static final void A03(C34446GSu c34446GSu, int i) {
        if (A07(c34446GSu)) {
            MarkerEditor markerEditorWithMarker = C273418w.A0C(c34446GSu.A02).withMarker(948059662, 0);
            markerEditorWithMarker.point("SEARCH_ON_RESULT", String.valueOf(i));
            markerEditorWithMarker.markerEditingCompleted();
        }
    }

    public static void A04(C34446GSu c34446GSu, String str, int i, int i2) {
        A00(c34446GSu).markerAnnotate(i, i2, Property.SYMBOL_Z_ORDER_SOURCE, str);
        A00(c34446GSu).markerAnnotate(i, i2, AbstractC76793hO.A00(75), c34446GSu.A00.A01());
    }

    public static void A05(C34446GSu c34446GSu, String str, int i, int i2, boolean z) {
        A00(c34446GSu).markerAnnotate(i, i2, "result", z);
        if (str != null) {
            A00(c34446GSu).markerAnnotate(i, i2, "reason", str);
        }
    }

    public static final void A06(C34446GSu c34446GSu, String str, boolean z) {
        if (A07(c34446GSu)) {
            C273418w.A0C(c34446GSu.A02).markerPoint(948059662, 0, "SEARCH_END");
            A05(c34446GSu, str, 948059662, 0, z);
            C273418w.A0C(c34446GSu.A02).markerEnd(948059662, 0, z ? (short) 2 : (short) 3);
            c34446GSu.A03 = false;
        }
    }

    public static final boolean A07(C34446GSu c34446GSu) {
        C34421dv c34421dv = c34446GSu.A00;
        return c34421dv.A01() || c34421dv.A02();
    }

    public final void A08(int i, String str, boolean z) {
        if (A07(this)) {
            C273418w.A0C(this.A02).markerPoint(948054019, i, "GROUP_CHAT_CREATION_END");
            A05(this, str, 948054019, i, z);
            C273418w.A0C(this.A02).markerEnd(948054019, i, z ? (short) 2 : (short) 3);
        }
    }

    public final void A09(String str) {
        C24750yX.A0G(str, 0);
        if (A07(this)) {
            C273418w.A0C(this.A02).markerStart(948048638, 0);
            C273418w.A0C(this.A02).markerPoint(948048638, 0, "FETCH_CONNECTION_GRAPH_START");
            A04(this, str, 948048638, 0);
        }
    }

    public final void A0A(String str, boolean z) {
        if (A07(this)) {
            C273418w.A0C(this.A02).markerPoint(948047021, 0, "GROUP_CHAT_ADD_MEMBER_END");
            A05(this, str, 948047021, 0, z);
            C273418w.A0C(this.A02).markerEnd(948047021, 0, z ? (short) 2 : (short) 3);
        }
    }

    public final void A0B(boolean z) {
        if (A07(this)) {
            C273418w.A0C(this.A02).markerPoint(948048638, 0, "FETCH_CONNECTION_GRAPH_END");
            C273418w.A0C(this.A02).markerAnnotate(948048638, 0, "result", z);
            C273418w.A0C(this.A02).markerEnd(948048638, 0, z ? (short) 2 : (short) 3);
        }
    }

    public final void A0C(boolean z) {
        if (A07(this)) {
            C273418w.A0C(this.A02).markerPoint(948048638, 0, "FETCH_HAS_SPECTRA_CONTACTS", String.valueOf(z));
        }
    }
}
