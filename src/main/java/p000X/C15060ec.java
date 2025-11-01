package p000X;

/* renamed from: X.0ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15060ec implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0CE c0ce = (C0CE) abstractC14600ds;
        double d = c0ce.total.powerMah;
        if (d != 0.0d) {
            interfaceC14920eO.A51("sensor_power_mah", d);
        }
        long j = c0ce.total.activeTimeMs;
        if (j != 0) {
            interfaceC14920eO.A53("sensor_active_time_ms", j);
        }
        long j2 = c0ce.total.wakeUpTimeMs;
        if (j2 != 0) {
            interfaceC14920eO.A53("sensor_wakeup_time_ms", j2);
        }
    }
}
