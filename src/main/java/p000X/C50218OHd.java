package p000X;

import java.util.function.Consumer;

/* renamed from: X.OHd */
/* loaded from: classes9.dex */
public final class C50218OHd implements Consumer {

    /* renamed from: $t */
    public final int f3025$t;
    public final Object A00;

    public C50218OHd(Object obj, int i) {
        this.f3025$t = i;
        this.A00 = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f3025$t != 0) {
            AbstractC22352AkD.A1V(this.A00, obj);
        } else {
            C46113Lqe c46113Lqe = (C46113Lqe) obj;
            ((C49124Nh4) this.A00).A01.put(c46113Lqe.A04, c46113Lqe);
        }
    }
}
