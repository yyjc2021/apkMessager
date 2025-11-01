package p000X;

/* renamed from: X.0ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15070ed implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        long j = c0j2.realtimeMs;
        if (j != 0) {
            interfaceC14920eO.A53("realtime_ms", j);
        }
        long j2 = c0j2.uptimeMs;
        if (j2 != 0) {
            interfaceC14920eO.A53("uptime_ms", j2);
        }
    }
}
