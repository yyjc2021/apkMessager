package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.9ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202279ig {
    public static final void A00(InterfaceC12540aG interfaceC12540aG, String str, String str2, String str3, long j) {
        C24750yX.A0G(interfaceC12540aG, 0);
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "bmop_in_thread_funnel");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
            c62112rgA0A.A7f("event_type", str2);
            c62112rgA0A.A6Z("extra", null);
            c62112rgA0A.A7f("referrer_component", "not_applicable");
            c62112rgA0A.A7f("ui_component", str3);
            c62112rgA0A.Beo();
        }
    }
}
