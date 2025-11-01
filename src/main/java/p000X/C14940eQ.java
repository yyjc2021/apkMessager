package p000X;

/* renamed from: X.0eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14940eQ implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0Io c0Io = (C0Io) abstractC14600ds;
        double d = c0Io.userTimeS;
        if (d != 0.0d) {
            interfaceC14920eO.A51("cpu_user_time_s", d);
        }
        double d2 = c0Io.systemTimeS;
        if (d2 != 0.0d) {
            interfaceC14920eO.A51("cpu_system_time_s", d2);
        }
        double d3 = c0Io.childUserTimeS;
        if (d3 != 0.0d) {
            interfaceC14920eO.A51("child_cpu_user_time_s", d3);
        }
        double d4 = c0Io.childSystemTimeS;
        if (d4 != 0.0d) {
            interfaceC14920eO.A51("child_cpu_system_time_s", d4);
        }
    }
}
