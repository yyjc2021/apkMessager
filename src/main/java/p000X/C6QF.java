package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QF implements InterfaceC162237iP {
    public byte A00;
    public C6QB A01;
    public C6QB A02;
    public C6QB A03;

    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A00 = iA00 != 0 ? byteBuffer.get(iA00) : (byte) 0;
        C6QB c6qb = (C6QB) C6Q8.A01(C6QB.class, byteBuffer, i, 1);
        if (c6qb == null) {
            throw AnonymousClass001.A0L("point cannot be null");
        }
        this.A03 = c6qb;
        C6QB c6qb2 = (C6QB) C6Q8.A01(C6QB.class, byteBuffer, i, 2);
        if (c6qb2 != null) {
            this.A01 = c6qb2;
            C6QB c6qb3 = (C6QB) C6Q8.A01(C6QB.class, byteBuffer, i, 3);
            if (c6qb3 != null) {
                this.A02 = c6qb3;
            }
        }
    }
}
