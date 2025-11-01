package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2uY */
/* loaded from: classes2.dex */
public final class C63722uY extends AbstractC88564Au {

    /* renamed from: $t */
    public final int f242$t;
    public final Object A00;
    public final Object A01;

    public C63722uY(Object obj, Object obj2, int i) {
        this.f242$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC88564Au
    public void A00() {
        if (this.f242$t == 0) {
            ((AtomicBoolean) this.A01).set(true);
            return;
        }
        C44O c44o = (C44O) this.A00;
        c44o.A01();
        ((C50562Kp) this.A01).A01.Co1(c44o);
    }
}
