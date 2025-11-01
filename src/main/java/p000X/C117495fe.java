package p000X;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117495fe {
    public final InterfaceC50553OYf A00;
    public final Map A01;

    public C117495fe() {
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(2073600000L, TimeUnit.MILLISECONDS);
        c31701Wa.A06(new C4LO() { // from class: X.5ff
            @Override // p000X.C4LO
            public void CP2(C54772cK c54772cK) {
                C117495fe c117495fe = this.A00;
                C30333EIp c30333EIp = (C30333EIp) c54772cK.getValue();
                synchronized (c117495fe) {
                    String str = c30333EIp.A05;
                    if (str != null) {
                        c117495fe.A01.remove(str);
                    }
                }
            }
        });
        this.A00 = c31701Wa.A02();
        this.A01 = new HashMap();
    }

    public synchronized C30333EIp A00(GLD gld) {
        return (C30333EIp) this.A00.AsH(gld);
    }

    public synchronized void A01(GLD gld) {
        this.A00.BUV(gld);
    }

    public synchronized void A02(GLD gld, C30333EIp c30333EIp) {
        this.A00.Cju(gld, c30333EIp);
        String str = c30333EIp.A05;
        if (str != null) {
            this.A01.put(str, gld);
        }
    }
}
