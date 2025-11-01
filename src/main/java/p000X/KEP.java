package p000X;

import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes8.dex */
public final class KEP implements InterfaceC44455Kwx {
    public int A00;
    public int A01;
    public int A02;
    public WeakReference A03;

    @Override // p000X.InterfaceC44455Kwx
    public void Bmf(C0L8 c0l8, List list) {
        L02 l02A02;
        C42033JuD.A05();
        C118825ig c118825ig = (C118825ig) this.A03.get();
        if (c118825ig == null || (l02A02 = AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A02)) == null || AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A00) == null) {
            return;
        }
        AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43127KYx(c0l8, this, l02A02, c118825ig, list));
    }

    @Override // p000X.InterfaceC44455Kwx
    public void Bmg(Object obj) {
        C42033JuD.A07(new RunnableC43066KWo(this, this, obj));
    }
}
