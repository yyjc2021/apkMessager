package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QI extends C58929TfC implements InterfaceC162237iP {
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A03 = (iA00 != 0 ? byteBuffer.get(iA00) : (byte) 0) & 255;
        int iA002 = C6Q8.A00(byteBuffer, i, 1);
        this.A02 = (iA002 != 0 ? byteBuffer.get(iA002) : (byte) 0) & 255;
        int iA003 = C6Q8.A00(byteBuffer, i, 2);
        this.A01 = (iA003 != 0 ? byteBuffer.get(iA003) : (byte) 0) & 255;
        int iA004 = C6Q8.A00(byteBuffer, i, 3);
        this.A00 = (iA004 != 0 ? byteBuffer.get(iA004) : (byte) -1) & 255;
    }
}
