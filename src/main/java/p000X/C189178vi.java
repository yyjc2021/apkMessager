package p000X;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* renamed from: X.8vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189178vi implements Handler.Callback {

    /* renamed from: $t */
    public final int f573$t;
    public final Object A00;

    public C189178vi(Object obj, int i) {
        this.f573$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z;
        C176488Lz c176488LzA01;
        switch (this.f573$t) {
            case 0:
                C6LQ c6lq = (C6LQ) this.A00;
                Iterator it = c6lq.A05.iterator();
                do {
                    z = true;
                    if (!it.hasNext()) {
                        return z;
                    }
                    C6MI c6mi = (C6MI) it.next();
                    InterfaceC161717hZ interfaceC161717hZ = c6lq.A04;
                    if (!c6mi.A02 && c6mi.A01) {
                        C132696Lw c132696LwA00 = c6mi.A00.A00();
                        c6mi.A00 = new C132676Lu();
                        c6mi.A01 = false;
                        interfaceC161717hZ.BUm(c132696LwA00, c6mi.A03);
                    }
                } while (!((C6LR) c6lq.A03).A00.hasMessages(1));
                return true;
            case 1:
                C24750yX.A0G(message, 0);
                return false;
            default:
                z = false;
                C24750yX.A0G(message, 0);
                int i = message.what;
                if (i == 1) {
                    C8C1 c8c1 = (C8C1) this.A00;
                    c8c1.A06.A04(true);
                    int i2 = c8c1.A00 + 1;
                    c8c1.A00 = i2;
                    InterfaceC22218Ahv interfaceC22218Ahv = c8c1.A08;
                    if (interfaceC22218Ahv != null) {
                        interfaceC22218Ahv.AMZ("BluetoothConnectionStrategy", AbstractC10760Rg.A0V("startScoAudio attempt #", i2), new Object[0]);
                    }
                    Handler handler = c8c1.A03;
                    handler.removeMessages(2);
                    handler.sendEmptyMessageDelayed(2, 4000L);
                    return false;
                }
                if (i == 2) {
                    C8C1 c8c12 = (C8C1) this.A00;
                    InterfaceC22218Ahv interfaceC22218Ahv2 = c8c12.A08;
                    if (interfaceC22218Ahv2 != null) {
                        interfaceC22218Ahv2.AMZ("BluetoothConnectionStrategy", "onScoTimedOut", new Object[0]);
                    }
                    c8c12.A07.Bin("sco timeout", AbstractC10760Rg.A0V("attempts=", c8c12.A00));
                    C174278Bu c174278Bu = c8c12.A04;
                    if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                        c176488LzA01.A00(AbstractC10760Rg.A0V("sco timeout attempts=", c8c12.A00));
                    }
                    c8c12.A03.removeCallbacksAndMessages(null);
                    C8C1.A01(c8c12, false);
                }
                return z;
        }
    }
}
