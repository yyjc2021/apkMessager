package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Db4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28456Db4 implements InterfaceC22139AgP {

    /* renamed from: $t */
    public final int f1375$t;
    public final Object A00;

    @NeverInline
    public C28456Db4(C2JG c2jg, int i) {
        this.f1375$t = i;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC22139AgP
    public boolean BaO() {
        return true;
    }

    @Override // p000X.InterfaceC22139AgP
    public void run() {
        int i = this.f1375$t;
        C2JG c2jg = (C2JG) this.A00;
        c2jg.A01();
        C43081up c43081upA10 = AbstractC93754aD.A10();
        if (i != 0) {
            AbstractC22363AkO.A1Z(c2jg, c43081upA10, 20);
        } else {
            C22589Ao8.A09(c2jg, c43081upA10, 33);
        }
    }
}
