package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.OtP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51442OtP extends AbstractC51003OiN {
    public final InterfaceC55599RlM A00;

    public C51442OtP(InterfaceC55599RlM interfaceC55599RlM) {
        AbstractC116205dI.A01(interfaceC55599RlM);
        this.A00 = interfaceC55599RlM;
    }

    @Override // p000X.C6KZ
    public void CkS(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining != 0) {
            this.A00.BPy(byteBuffer.asReadOnlyBuffer());
            ByteBuffer byteBufferA02 = A02(iRemaining);
            byteBufferA02.put(byteBuffer);
            byteBufferA02.flip();
        }
    }
}
