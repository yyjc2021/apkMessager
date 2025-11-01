package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.7bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC158377bj implements InterfaceC161847hm {
    public abstract C6OY A07(C6L2 c6l2, ByteBuffer byteBuffer);

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // p000X.InterfaceC161847hm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6OY AMb(C6L2 c6l2) {
        boolean z;
        ByteBuffer byteBuffer = c6l2.A01;
        AbstractC116205dI.A01(byteBuffer);
        if (byteBuffer.position() == 0 && byteBuffer.hasArray()) {
            z = true;
            if (byteBuffer.arrayOffset() != 0) {
            }
        } else {
            z = false;
        }
        AbstractC116205dI.A05(z);
        if (c6l2.A00(Integer.MIN_VALUE)) {
            return null;
        }
        return A07(c6l2, byteBuffer);
    }
}
