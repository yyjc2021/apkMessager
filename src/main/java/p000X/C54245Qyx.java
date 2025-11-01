package p000X;

import android.os.SystemClock;
import java.io.UnsupportedEncodingException;

/* renamed from: X.Qyx */
/* loaded from: classes10.dex */
public final class C54245Qyx implements InterfaceC55897Rrz {
    public long A00;
    public C139576g7 A01;
    public InterfaceC165187nV A02;

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
        this.A01.BsL(interfaceC56106Rw6, c6ob, i, z);
        InterfaceC165187nV interfaceC165187nV = this.A02;
        if (interfaceC165187nV != null) {
            interfaceC165187nV.BsL(interfaceC56106Rw6, c6ob, i, z);
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        this.A00 = SystemClock.elapsedRealtime();
        InterfaceC165187nV interfaceC165187nV = this.A02;
        if (interfaceC165187nV != null) {
            interfaceC165187nV.CbD(interfaceC56106Rw6, c6ob, z);
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) throws UnsupportedEncodingException {
        this.A01.CbL(interfaceC56106Rw6, c6ob, z);
        InterfaceC165187nV interfaceC165187nV = this.A02;
        if (interfaceC165187nV != null) {
            interfaceC165187nV.CbL(interfaceC56106Rw6, c6ob, z);
        }
    }
}
