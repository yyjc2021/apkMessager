package p000X;

import com.google.common.collect.ImmutableList;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class RJL implements InterfaceC56073RvN {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56073RvN
    public ByteBuffer Cj6(C52415Pmw c52415Pmw, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        ImmutableList immutableListA01 = AbstractC53809Qbj.A01(byteBuffer);
        int iRemaining = 0;
        for (int i = 0; i < immutableListA01.size(); i++) {
            iRemaining += ((Buffer) immutableListA01.get(i)).remaining() + 4;
        }
        AbstractC116205dI.A05(C18O.A1S(iRemaining));
        if (c52415Pmw.A00.remaining() < iRemaining) {
            c52415Pmw.A00 = ByteBuffer.allocateDirect(Math.max(iRemaining, c52415Pmw.A00.capacity() * 2));
        }
        ByteBuffer byteBufferSlice = c52415Pmw.A00.slice();
        AbstractC50864Ofz.A1U(c52415Pmw.A00, iRemaining);
        byteBufferSlice.limit(iRemaining);
        for (int i2 = 0; i2 < immutableListA01.size(); i2++) {
            ByteBuffer byteBuffer2 = (ByteBuffer) immutableListA01.get(i2);
            byteBufferSlice.putInt(byteBuffer2.remaining());
            byteBufferSlice.put(byteBuffer2);
        }
        byteBufferSlice.rewind();
        return byteBufferSlice;
    }
}
