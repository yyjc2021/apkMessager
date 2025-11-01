package p000X;

import android.content.Context;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.RzG */
/* loaded from: classes11.dex */
public final class C56264RzG implements Supplier {

    /* renamed from: $t */
    public final int f3278$t;
    public final Object A00;

    public C56264RzG(Object obj, int i) {
        this.f3278$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        C58766TcK c58766TcK;
        boolean z;
        switch (this.f3278$t) {
            case 7:
                Context context = (Context) this.A00;
                synchronized (C58766TcK.class) {
                    c58766TcK = C58766TcK.A0F;
                    if (c58766TcK == null) {
                        Context applicationContext = context == null ? null : context.getApplicationContext();
                        InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
                        HashMap map = new HashMap(8);
                        map.put(AbstractC93734aB.A10(), 1000000L);
                        map.put(2, -9223372036854775807L);
                        AbstractC56224RyX.A1K(-9223372036854775807L, map, 3);
                        AbstractC56224RyX.A1K(-9223372036854775807L, map, 4);
                        AbstractC56224RyX.A1K(-9223372036854775807L, map, 5);
                        AbstractC56224RyX.A1K(-9223372036854775807L, map, 10);
                        AbstractC56224RyX.A1K(-9223372036854775807L, map, 9);
                        AbstractC56224RyX.A1K(-9223372036854775807L, map, 7);
                        c58766TcK = new C58766TcK();
                        c58766TcK.A07 = applicationContext == null ? null : applicationContext.getApplicationContext();
                        c58766TcK.A0B = ImmutableMap.copyOf((Map) map);
                        c58766TcK.A09 = new TER();
                        c58766TcK.A0A = new C111295Jr();
                        c58766TcK.A08 = interfaceC111315Jt;
                        c58766TcK.A0D = true;
                        if (applicationContext != null) {
                            C6NO c6noA00 = C6NO.A00(applicationContext);
                            int iA04 = c6noA00.A04();
                            c58766TcK.A00 = iA04;
                            c58766TcK.A02 = C58766TcK.A00(c58766TcK, iA04);
                            C58765TcJ c58765TcJ = new C58765TcJ(c58766TcK);
                            Executor executorA00 = C6N6.A00();
                            C6NO.A02(c6noA00);
                            TCU tcu = new TCU(c58765TcJ, c6noA00, executorA00);
                            synchronized (c6noA00.A02) {
                                c6noA00.A03.add(tcu);
                                z = c6noA00.A00;
                            }
                            if (z) {
                                tcu.A01.execute(new RunnableC59592Tsz(tcu));
                            }
                        } else {
                            c58766TcK.A00 = 0;
                            c58766TcK.A02 = 1000000L;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C58766TcK.A0F = c58766TcK;
                    }
                }
                return c58766TcK;
            case 8:
            default:
                return this.A00;
            case 9:
                return Integer.valueOf(((C104994wE) this.A00).A00.A02());
            case 10:
                return AbstractC29061Hl.A06((AnonymousClass473) this.A00, 66420);
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                return Long.valueOf(((C132946Mv) this.A00).A00);
        }
    }
}
