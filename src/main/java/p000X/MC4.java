package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MC4 extends MN5 {
    public int A00;
    public MessageDigest A01;
    public boolean A02;
    public final ByteBuffer A03 = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    public MC4() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
