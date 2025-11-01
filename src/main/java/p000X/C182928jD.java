package p000X;

/* renamed from: X.8jD */
/* loaded from: classes5.dex */
public final class C182928jD {
    public final C273418w A00 = C273518x.A00(131160);

    public static final void A00(EnumC182938jE enumC182938jE, EnumC182948jF enumC182948jF, C182928jD c182928jD, String str, String str2) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "thread_action_system_activity");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A6X("client_time", Long.valueOf(((InterfaceC17960lN) c182928jD.A00.A00.get()).now()));
            c62112rgA00.A7f("consumer_id", str2);
            c62112rgA00.A5q(enumC182938jE, "event_type");
            c62112rgA00.A5q(enumC182948jF, "flow_step");
            c62112rgA00.A7f("page_id", str);
            c62112rgA00.Beo();
        }
    }
}
