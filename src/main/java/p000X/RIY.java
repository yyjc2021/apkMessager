package p000X;

import java.io.EOFException;

/* loaded from: classes10.dex */
public final class RIY implements InterfaceC56102Rvs {
    public final byte[] A00 = new byte[4096];

    @Override // p000X.InterfaceC56102Rvs
    public void AVT(C132756Mc c132756Mc) {
    }

    @Override // p000X.InterfaceC56102Rvs
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        c6oj.A0Y(i);
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtK(C6OJ c6oj, int i, int i2) {
        c6oj.A0Y(i);
    }

    @Override // p000X.InterfaceC56102Rvs
    /* renamed from: CtP */
    public int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) throws EOFException {
        int i2 = interfaceC55595RlI.read(this.A00, 0, Math.min(4096, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        throw AbstractC50863Ofy.A0c();
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtU(C52826Pu5 c52826Pu5, int i, int i2, int i3, long j) {
    }
}
