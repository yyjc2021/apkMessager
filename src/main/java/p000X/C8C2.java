package p000X;

/* renamed from: X.8C2 */
/* loaded from: classes5.dex */
public final class C8C2 {
    public final /* synthetic */ C8C1 A00;

    public C8C2(C8C1 c8c1) {
        this.A00 = c8c1;
    }

    public void A00(int i) {
        C176488Lz c176488LzA01;
        C8C1 c8c1 = this.A00;
        InterfaceC22218Ahv interfaceC22218Ahv = c8c1.A08;
        if (interfaceC22218Ahv != null) {
            interfaceC22218Ahv.AMZ("BluetoothConnectionStrategy", AbstractC10760Rg.A0V("onConnectionStateChanged to ", i), new Object[0]);
        }
        InterfaceC22175Ah3 interfaceC22175Ah3 = c8c1.A07;
        String str = i != 0 ? i != 1 ? i != 2 ? i != 3 ? "invalid" : "disconnecting" : "connected" : "connecting" : "disconnected";
        interfaceC22175Ah3.Bin("on_connection_state_changed", str);
        C174278Bu c174278Bu = c8c1.A04;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00(AbstractC10760Rg.A0Z("on_bluetooth_connection_state_changed ", str));
        }
        if (i == 0) {
            C8C1.A01(c8c1, true);
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            C8C1.A01(c8c1, true);
        } else if (c8c1.A06.A05()) {
            C8C1.A00(c8c1);
        }
        C8NH c8nh = c8c1.A01;
        if (c8nh == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        c8nh.A00.A08();
    }
}
