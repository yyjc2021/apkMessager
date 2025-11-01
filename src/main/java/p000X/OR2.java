package p000X;

import java.nio.Buffer;
import java.nio.DoubleBuffer;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class OR2 extends Tensor {
    public DoubleBuffer A00;

    @Override // org.pytorch.executorch.Tensor
    public EnumC46608MHq dtype() {
        return EnumC46608MHq.DOUBLE;
    }

    @Override // org.pytorch.executorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.float64)", AbstractC44814L6t.A1b(this.shape));
    }
}
