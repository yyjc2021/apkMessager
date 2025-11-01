package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.8C1 */
/* loaded from: classes5.dex */
public final class C8C1 {
    public int A00;
    public C8NH A01;
    public boolean A02;
    public final Handler A03;
    public final C174278Bu A04;
    public final C8C2 A05;
    public final C174298Bw A06;
    public final InterfaceC22175Ah3 A07;
    public final InterfaceC22218Ahv A08;
    public final Handler.Callback A09;

    public C8C1(C174278Bu c174278Bu, C174298Bw c174298Bw, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv) {
        C24750yX.A0G(c174298Bw, 1);
        this.A06 = c174298Bw;
        this.A08 = interfaceC22218Ahv;
        this.A04 = c174278Bu;
        C189178vi c189178vi = new C189178vi(this, 2);
        this.A09 = c189178vi;
        this.A07 = new C174318By(interfaceC22175Ah3);
        this.A03 = new Handler(Looper.getMainLooper(), c189178vi);
        this.A05 = new C8C2(this);
    }

    public static final void A00(C8C1 c8c1) {
        c8c1.A02 = true;
        Handler handler = c8c1.A03;
        if (handler.hasMessages(1)) {
            return;
        }
        InterfaceC22218Ahv interfaceC22218Ahv = c8c1.A08;
        if (interfaceC22218Ahv != null) {
            interfaceC22218Ahv.AMZ("BluetoothConnectionStrategy", AbstractC10760Rg.A0V("turnBluetoothOn: send MSG_START_SCO | attempts: ", c8c1.A00), new Object[0]);
        }
        c8c1.A00 = 0;
        handler.sendEmptyMessage(1);
    }

    public static final void A01(C8C1 c8c1, boolean z) {
        C174298Bw c174298Bw = c8c1.A06;
        InterfaceC22218Ahv interfaceC22218Ahv = c8c1.A08;
        if (interfaceC22218Ahv != null) {
            interfaceC22218Ahv.AMZ("BluetoothConnectionStrategy", "turnBluetoothOff: remove MSG_START_SCO messages", new Object[0]);
        }
        if (z) {
            c8c1.A02 = false;
            c8c1.A00 = 0;
        }
        Handler handler = c8c1.A03;
        handler.removeMessages(1);
        handler.removeMessages(2);
        c174298Bw.A04(false);
    }
}
