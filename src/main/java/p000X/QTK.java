package p000X;

import java.nio.ByteBuffer;
import java.util.UUID;

/* loaded from: classes10.dex */
public abstract class QTK {
    public static final UUID A00(byte[] bArr) {
        return AbstractC50867Og2.A0n(bArr);
    }

    public static final byte[] A01(UUID uuid) {
        C24750yX.A0G(uuid, 0);
        byte[] bArr = new byte[16];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        AbstractC50866Og1.A1U(byteBufferWrap, uuid);
        byteBufferWrap.flip();
        return bArr;
    }
}
