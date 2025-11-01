package p000X;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class R15 implements InterfaceC161917ht {

    /* renamed from: $t */
    public final int f3158$t;
    public final Object A00;
    public final String A01;

    public R15(String str, AtomicBoolean atomicBoolean, int i) {
        this.f3158$t = i;
        this.A01 = str;
        this.A00 = atomicBoolean;
    }

    @Override // p000X.InterfaceC161917ht
    public final void onResult(Object obj) {
        String str = this.A01;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.A00;
        Map map = AbstractC54061QnR.A00;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC54061QnR.A01);
            if (0 < arrayListA0v.size()) {
                arrayListA0v.get(0);
                throw AnonymousClass001.A0R("onIdleChanged");
            }
        }
    }
}
