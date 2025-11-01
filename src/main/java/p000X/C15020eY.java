package p000X;

/* renamed from: X.0eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15020eY implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) {
        C0Iz c0Iz = (C0Iz) abstractC14600ds;
        long j = c0Iz.mobileBytesTx;
        if (j != 0) {
            interfaceC14920eO.A53("mobile_bytes_tx", j);
        }
        long j2 = c0Iz.mobileBytesRx;
        if (j2 != 0) {
            interfaceC14920eO.A53("mobile_bytes_rx", j2);
        }
        long j3 = c0Iz.wifiBytesTx;
        if (j3 != 0) {
            interfaceC14920eO.A53("wifi_bytes_tx", j3);
        }
        long j4 = c0Iz.wifiBytesRx;
        if (j4 != 0) {
            interfaceC14920eO.A53("wifi_bytes_rx", j4);
        }
    }
}
