package p000X;

import java.nio.Buffer;
import java.nio.DoubleBuffer;
import org.pytorch.Tensor;

/* renamed from: X.OQv */
/* loaded from: classes9.dex */
public final class C50398OQv extends Tensor {
    public DoubleBuffer A00;

    @Override // org.pytorch.Tensor
    public MF7 dtype() {
        return MF7.A01;
    }

    @Override // org.pytorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.float64)", AbstractC44814L6t.A1b(this.shape));
    }
}
