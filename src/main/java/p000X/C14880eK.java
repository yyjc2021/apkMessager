package p000X;

/* renamed from: X.0eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14880eK implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C09040If c09040If = (C09040If) abstractC14600ds;
        int i = c09040If.bleScanCount;
        if (i != 0) {
            interfaceC14920eO.A52("ble_scan_count", i);
        }
        long j = c09040If.bleScanDurationMs;
        if (j != 0) {
            interfaceC14920eO.A53("ble_scan_duration_ms", j);
        }
        int i2 = c09040If.bleOpportunisticScanCount;
        if (i2 != 0) {
            interfaceC14920eO.A52("ble_opportunistic_scan_count", i2);
        }
        if (c09040If.bleScanDurationMs != 0) {
            interfaceC14920eO.A53("ble_opportunistic_scan_duration_ms", c09040If.bleOpportunisticScanDurationMs);
        }
    }
}
