package p000X;

import android.os.Handler;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.9i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201939i8 {
    public static final C8E8 A00(Handler handler, InterfaceC22210Ahn interfaceC22210Ahn, InterfaceC55790Rpg interfaceC55790Rpg, InterfaceC22331Ajs interfaceC22331Ajs, InterfaceC22229Ai7 interfaceC22229Ai7) {
        C24750yX.A0G(interfaceC22331Ajs, 1);
        C8E3 c8e3 = new C8E3();
        C8E8 c8e8 = new C8E8(c8e3, interfaceC22229Ai7, new C8E4(handler, interfaceC22331Ajs, interfaceC22229Ai7));
        c8e8.A04 = interfaceC22331Ajs;
        int iAgb = interfaceC22331Ajs.Agb(1012);
        if (iAgb >= 1000 && iAgb <= 20000) {
            c8e8.A00 = iAgb / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        }
        Handler handler2 = c8e8.A08;
        c8e8.A0B.A04 = new C8EC(handler2, interfaceC22331Ajs, interfaceC22229Ai7);
        c8e8.A01(new C8EH(handler2, interfaceC22210Ahn, interfaceC22331Ajs, c8e3, interfaceC22229Ai7));
        c8e8.A01(new C9TV(handler2, interfaceC55790Rpg, interfaceC22331Ajs, c8e3, interfaceC22229Ai7));
        return c8e8;
    }
}
