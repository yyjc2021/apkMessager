package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64472w1 extends AbstractC88564Au {

    /* renamed from: $t */
    public final int f274$t;
    public final Object A00;
    public final Object A01;

    public C64472w1(Object obj, Object obj2, int i) {
        this.f274$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC88564Au
    public void A00() {
        if (3 - this.f274$t != 0) {
            ((C44O) this.A01).A01();
        } else {
            ((AtomicBoolean) this.A01).set(true);
        }
    }
}
