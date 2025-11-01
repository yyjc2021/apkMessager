package p000X;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class OR5 extends Tensor {
    public ByteBuffer A00;

    @Override // org.pytorch.executorch.Tensor
    public EnumC46608MHq dtype() {
        return EnumC46608MHq.UINT8;
    }

    @Override // org.pytorch.executorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.uint8)", AbstractC44814L6t.A1b(this.shape));
    }
}
