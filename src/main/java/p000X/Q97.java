package p000X;

import com.facebook.wearable.datax.TypedBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public abstract class Q97 {
    public static final TypedBuffer A00(AbstractC51180Om6 abstractC51180Om6, int i) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(abstractC51180Om6.getSerializedSize());
        C24750yX.A0F(byteBufferAllocateDirect);
        abstractC51180Om6.writeTo(new PdI(byteBufferAllocateDirect));
        byteBufferAllocateDirect.flip();
        return new TypedBuffer(i, byteBufferAllocateDirect);
    }
}
