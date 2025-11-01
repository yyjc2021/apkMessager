package p000X;

import java.util.IdentityHashMap;

/* renamed from: X.6Nh */
/* loaded from: classes4.dex */
public final class C133066Nh implements InterfaceC161747hc {
    public final /* synthetic */ C133056Ng A00;
    public final /* synthetic */ C6MC A01;

    public C133066Nh(C133056Ng c133056Ng, C6MC c6mc) {
        this.A00 = c133056Ng;
        this.A01 = c6mc;
    }

    @Override // p000X.InterfaceC161747hc
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        C6MC c6mc = this.A01;
        IdentityHashMap identityHashMap = c6mc.A07;
        Object objRemove = identityHashMap.remove(interfaceC165217nY);
        AbstractC116205dI.A01(objRemove);
        C6NB c6nb = (C6NB) objRemove;
        c6nb.A02.Cmz(interfaceC165217nY);
        c6nb.A04.remove(((C133086Nj) interfaceC165217nY).A05);
        if (!identityHashMap.isEmpty()) {
            C6MC.A02(c6mc);
        }
        C6MC.A01(c6nb, c6mc);
    }
}
