package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QG extends C7QW implements InterfaceC162237iP {
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A00 = iA00 != 0 ? byteBuffer.get(iA00) : (byte) 0;
        this.A01 = (C158687cO) C6Q8.A01(C6QB.class, byteBuffer, i, 1);
        this.A02 = (C158687cO) C6Q8.A01(C6QB.class, byteBuffer, i, 2);
    }
}
