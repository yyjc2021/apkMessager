package p000X;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.AmZ */
/* loaded from: classes6.dex */
public final class C22495AmZ implements InterfaceC161917ht {

    /* renamed from: $t */
    public final int f951$t;
    public final Object A00;
    public final String A01;

    public C22495AmZ(String str, AtomicBoolean atomicBoolean, int i) {
        this.f951$t = i;
        this.A01 = str;
        this.A00 = atomicBoolean;
    }

    @Override // p000X.InterfaceC161917ht
    public final void onResult(Object obj) {
        String str = this.A01;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.A00;
        Map map = C5ML.A00;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            C5ML.A08();
        }
    }
}
