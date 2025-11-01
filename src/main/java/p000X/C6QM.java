package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QM extends SgE implements InterfaceC162237iP {
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        String strA03 = C6Q8.A03(byteBuffer, i, 0);
        if (strA03 == null) {
            throw AnonymousClass001.A0L("name cannot be null");
        }
        this.A02 = strA03;
        int iA00 = C6Q8.A00(byteBuffer, i, 1);
        this.A01 = iA00 != 0 ? byteBuffer.getFloat(iA00) : 0.0f;
        int iA002 = C6Q8.A00(byteBuffer, i, 2);
        this.A00 = iA002 != 0 ? byteBuffer.getFloat(iA002) : 0.0f;
    }
}
