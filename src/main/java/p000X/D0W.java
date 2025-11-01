package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes6.dex */
public final class D0W {
    public static final void A00(CNV cnv, FOO foo, EnumC26014CNo enumC26014CNo) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "yp_messenger_time_limit_client_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(cnv, "event_type");
            c62112rgA0A.A5q(enumC26014CNo, TraceFieldType.AdhocEventName);
            c62112rgA0A.A5q(foo, "module");
            c62112rgA0A.Beo();
        }
    }
}
