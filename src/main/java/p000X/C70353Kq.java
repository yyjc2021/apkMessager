package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.3Kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70353Kq {
    public AtomicReference A00 = new AtomicReference();

    @NeverInline
    public C70353Kq() {
    }

    public static final C69733Hc A00(C70353Kq c70353Kq) {
        AtomicReference atomicReference = c70353Kq.A00;
        C69733Hc c69733Hc = (C69733Hc) atomicReference.get();
        if (c69733Hc != null) {
            return c69733Hc;
        }
        C69733Hc c69733Hc2 = new C69733Hc();
        c69733Hc2.A00 = 1;
        c69733Hc2.A01 = new int[0];
        atomicReference.set(c69733Hc2);
        return c69733Hc2;
    }
}
