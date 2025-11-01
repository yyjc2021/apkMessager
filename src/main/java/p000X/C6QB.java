package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QB extends C158687cO implements InterfaceC162237iP {
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A00 = iA00 != 0 ? byteBuffer.getFloat(iA00) : 0.0f;
        int iA002 = C6Q8.A00(byteBuffer, i, 1);
        this.A01 = iA002 != 0 ? byteBuffer.getFloat(iA002) : 0.0f;
    }
}
