package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DL4 implements E7O {

    /* renamed from: $t */
    public final int f1238$t;
    public final Object A00;

    @NeverInline
    public DL4(Object obj, int i) {
        this.f1238$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E7O
    public void BwK() {
        InterfaceC76213eg interfaceC76213eg;
        if (this.f1238$t == 0) {
            ((C181018fS) this.A00).A05.AGh();
            return;
        }
        C26953CmH c26953CmH = ((C28437DaX) this.A00).A06;
        if (c26953CmH == null || (interfaceC76213eg = c26953CmH.A00.threadViewFragmentListener) == null) {
            return;
        }
        interfaceC76213eg.AGh();
    }
}
