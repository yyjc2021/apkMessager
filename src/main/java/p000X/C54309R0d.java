package p000X;

import java.io.EOFException;

/* renamed from: X.R0d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54309R0d implements InterfaceC55965RtN {
    public final byte[] A00 = new byte[4096];

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void AQB(long j) {
    }

    @Override // p000X.InterfaceC55965RtN
    public void AVT(C132756Mc c132756Mc) {
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) {
        return CtO(interfaceC55595RlI, i, 0, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        c6oj.A0Y(i);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtK(C6OJ c6oj, int i, int i2) {
        c6oj.A0Y(i);
    }

    @Override // p000X.InterfaceC55965RtN
    public int CtO(InterfaceC55595RlI interfaceC55595RlI, int i, int i2, boolean z) throws EOFException {
        int i3 = interfaceC55595RlI.read(this.A00, 0, Math.min(4096, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw AbstractC50863Ofy.A0c();
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtS(C133386Oo c133386Oo, int i, int i2, int i3, long j) {
    }
}
