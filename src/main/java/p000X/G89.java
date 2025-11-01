package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class G89 {
    public final InterfaceC12540aG A00 = (InterfaceC12540aG) C272118f.A01(16518);

    public final void A00(boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "badging_controls");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "badging_controls_toggle_clicked");
            c62112rgA0A.A7f("new_value", z ? "enabled" : "disabled");
            c62112rgA0A.Beo();
        }
    }
}
