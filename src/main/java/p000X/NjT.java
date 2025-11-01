package p000X;

import java.util.ArrayDeque;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjT implements InterfaceC14010cr {
    public final N2T A00;

    public NjT() {
        InterfaceC17960lN interfaceC17960lN = N2T.A07;
        C47122Mci c47122Mci = N2T.A06;
        N2T n2t = new N2T();
        n2t.A02 = 4096;
        n2t.A01 = 20;
        n2t.A04 = interfaceC17960lN;
        n2t.A03 = c47122Mci;
        synchronized (n2t) {
            n2t.A05 = new ArrayDeque();
            n2t.A00 = 0;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = n2t;
    }

    @Override // p000X.InterfaceC14010cr
    public String AiE() {
        return this.A00.toString();
    }
}
