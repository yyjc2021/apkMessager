package p000X;

import java.nio.Buffer;
import java.nio.LongBuffer;
import org.pytorch.Tensor;

/* renamed from: X.OQx */
/* loaded from: classes9.dex */
public final class C50400OQx extends Tensor {
    public LongBuffer A00;

    @Override // org.pytorch.Tensor
    public MF7 dtype() {
        return MF7.A03;
    }

    @Override // org.pytorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.int64)", AbstractC44814L6t.A1b(this.shape));
    }
}
