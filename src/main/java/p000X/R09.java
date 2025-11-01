package p000X;

import java.io.IOException;
import java.util.ConcurrentModificationException;

/* loaded from: classes10.dex */
public final class R09 implements InterfaceC164417m8 {
    public InterfaceC55613Rla A00;

    @Override // p000X.InterfaceC164417m8
    public void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
    }

    @Override // p000X.InterfaceC164417m8
    public void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) throws C52138Pcm {
        boolean z;
        InterfaceC55613Rla interfaceC55613Rla = this.A00;
        if (interfaceC55613Rla != null) {
            synchronized (AbstractC53844QhB.A03) {
                z = AbstractC53844QhB.A01;
            }
            if (z) {
                interfaceC55613Rla.C9N();
            } else {
                C51450OtX.A05(((R0K) interfaceC55613Rla).A00, new IOException(new ConcurrentModificationException()));
            }
        }
    }

    @Override // p000X.InterfaceC164417m8
    public C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) throws C52138Pcm {
        InterfaceC55613Rla interfaceC55613Rla = this.A00;
        if (interfaceC55613Rla != null) {
            C51450OtX.A05(((R0K) interfaceC55613Rla).A00, iOException);
        }
        return C133166Nr.A03;
    }

    @Override // p000X.InterfaceC164417m8
    public /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
    }
}
