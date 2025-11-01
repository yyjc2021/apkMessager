package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.8Ze */
/* loaded from: classes5.dex */
public final class C178148Ze {
    public final C273418w A00 = C273518x.A00(16518);

    public static final void A00(C178148Ze c178148Ze, String str, String str2, String str3, String str4) {
        if (str2 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c178148Ze.A00), "services_booking_mobile_client_event");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("event", str);
                c62112rgA0A.A7f("page_id", str2);
                if (str3 != null) {
                    c62112rgA0A.A7f("referrer_ui_component", str3);
                }
                if (str4 != null) {
                    c62112rgA0A.A7f(TraceFieldType.RequestID, str4);
                }
                c62112rgA0A.Beo();
            }
        }
    }
}
