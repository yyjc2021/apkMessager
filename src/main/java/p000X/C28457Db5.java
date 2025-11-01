package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Db5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28457Db5 implements InterfaceC22139AgP {

    /* renamed from: $t */
    public final int f1376$t;
    public final Object A00;
    public final boolean A01;

    @NeverInline
    public C28457Db5(C2JG c2jg, int i, boolean z) {
        this.f1376$t = i;
        this.A01 = z;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC22139AgP
    public boolean BaO() {
        return !this.A01;
    }

    @Override // p000X.InterfaceC22139AgP
    public void run() {
        int i = this.f1376$t;
        C43081up c43081upA10 = AbstractC93754aD.A10();
        Object obj = this.A00;
        if (i != 0) {
            AbstractC22363AkO.A1Z(obj, c43081upA10, 22);
        } else {
            AbstractC22363AkO.A1Z(obj, c43081upA10, 21);
        }
    }
}
