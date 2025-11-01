package p000X;

import java.nio.Buffer;
import java.nio.LongBuffer;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class OR7 extends Tensor {
    public LongBuffer A00;

    @Override // org.pytorch.executorch.Tensor
    public EnumC46608MHq dtype() {
        return EnumC46608MHq.INT64;
    }

    @Override // org.pytorch.executorch.Tensor
    public long[] getDataAsLongArray() {
        LongBuffer longBuffer = this.A00;
        longBuffer.rewind();
        long[] jArr = new long[longBuffer.remaining()];
        longBuffer.get(jArr);
        return jArr;
    }

    @Override // org.pytorch.executorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.int64)", AbstractC44814L6t.A1b(this.shape));
    }
}
