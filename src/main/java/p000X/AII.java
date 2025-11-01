package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AII implements InterfaceC22035AeX {

    /* renamed from: $t */
    public final int f811$t;
    public final Object A00;

    @NeverInline
    public AII(Object obj, int i) {
        this.f811$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22035AeX
    public final void Br7(long j) {
        if (2 - this.f811$t != 0) {
            ((InterfaceC22035AeX) this.A00).Br7(0L);
        } else {
            ((C37781kC) C273418w.A0D(((C209029wc) this.A00).A01)).A0I(null, j);
        }
    }
}
