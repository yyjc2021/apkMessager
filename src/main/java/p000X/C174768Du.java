package p000X;

import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.8Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174768Du implements InterfaceC21933Acs {
    public final InterfaceC22090AfY A00;
    public final ConcurrentLinkedQueue A01 = new ConcurrentLinkedQueue();

    public C174768Du(InterfaceC22090AfY interfaceC22090AfY) {
        this.A00 = interfaceC22090AfY;
    }

    public C21139A9v A00() {
        C21139A9v c21139A9v = (C21139A9v) this.A01.poll();
        if (c21139A9v == null) {
            return new C21139A9v(this, this.A00.AIt());
        }
        if (c21139A9v.A02.compareAndSet(0, 1)) {
            return c21139A9v;
        }
        throw AnonymousClass001.A0P("Can only reset a previously released reference.");
    }

    @Override // p000X.InterfaceC21933Acs
    public void COk(C21139A9v c21139A9v, Object obj) {
        this.A00.COv(obj);
        this.A01.offer(c21139A9v);
    }
}
