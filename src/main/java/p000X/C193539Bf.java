package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.9Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193539Bf extends AbstractC52732PsQ {
    public static final C193539Bf A00 = new C193539Bf();

    @Override // p000X.AbstractC52732PsQ
    public ByteBuffer A00(int i) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.LITTLE_ENDIAN);
        C24750yX.A0C(byteBufferOrder);
        return byteBufferOrder;
    }
}
