package p000X;

import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;

/* renamed from: X.REz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54641REz implements InterfaceC55757Ro1 {

    /* renamed from: $t */
    public final int f3198$t;

    public C54641REz(int i) {
        this.f3198$t = i;
    }

    @Override // p000X.InterfaceC55757Ro1
    public Object AHq() {
        switch (this.f3198$t) {
            case 0:
                return new TreeSet();
            case 1:
                return AbstractC165607oQ.A1B();
            case 2:
                return AbstractC50863Ofy.A11();
            case 3:
                return AnonymousClass001.A0t();
            case 4:
                return new ConcurrentSkipListMap();
            case 5:
                return AbstractC50863Ofy.A15();
            case 6:
                return new TreeMap();
            case 7:
                return C18N.A10();
            case 8:
                return new C179838cq();
            default:
                return null;
        }
    }
}
