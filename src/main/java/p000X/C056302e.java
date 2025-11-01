package p000X;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* renamed from: X.02e */
/* loaded from: classes.dex */
public final class C056302e {
    public static C0HV A07;
    public static boolean A08;
    public static final Map A09 = new ConcurrentHashMap();
    public final int A00;
    public final Map A01;
    public final Map A02;
    public final Set A03;
    public final Executor A04;
    public final InterfaceC12750aj A05;
    public final boolean A06;

    public C056302e(Set set, Executor executor, InterfaceC12750aj interfaceC12750aj, int i, boolean z) {
        C24750yX.A0G(set, 4);
        this.A04 = executor;
        this.A05 = interfaceC12750aj;
        this.A00 = i;
        this.A03 = set;
        this.A06 = z;
        this.A02 = new ConcurrentHashMap();
        this.A01 = new HashMap();
    }

    public InterfaceC056402f A00(String str) {
        C24750yX.A0G(str, 0);
        if (A07 != null) {
            AbstractC24340xb.A00.remove(str);
        }
        Map map = A08 ? A09 : this.A02;
        InterfaceC056402f interfaceC056402f = (InterfaceC056402f) map.get(str);
        return interfaceC056402f == null ? (InterfaceC056402f) map.computeIfAbsent(str, new C18C(new C056502g(this, str), 1)) : interfaceC056402f;
    }
}
