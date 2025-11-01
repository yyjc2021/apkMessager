package p000X;

import android.os.Handler;

/* renamed from: X.9i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201929i7 {
    public static final C8E8 A00(Handler handler, InterfaceC55790Rpg interfaceC55790Rpg, InterfaceC55641Rm4 interfaceC55641Rm4, InterfaceC22331Ajs interfaceC22331Ajs, InterfaceC22229Ai7 interfaceC22229Ai7) {
        C24750yX.A0G(interfaceC22331Ajs, 1);
        C8E3 c8e3 = new C8E3();
        C8E8 c8e8 = new C8E8(c8e3, interfaceC22229Ai7, new C8E4(handler, interfaceC22331Ajs, interfaceC22229Ai7));
        Handler handler2 = c8e8.A08;
        c8e8.A0B.A04 = new C8EC(handler2, interfaceC22331Ajs, interfaceC22229Ai7);
        C24750yX.A0C(handler2);
        c8e8.A01(new C8EH(handler2, new C8EE(handler2, interfaceC55641Rm4, interfaceC22331Ajs, interfaceC22229Ai7), interfaceC22331Ajs, c8e3, interfaceC22229Ai7));
        c8e8.A01(new C9TV(handler2, interfaceC55790Rpg, interfaceC22331Ajs, c8e3, interfaceC22229Ai7));
        return c8e8;
    }
}
