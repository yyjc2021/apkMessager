package p000X;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.pytorch.Tensor;

/* renamed from: X.OQy */
/* loaded from: classes9.dex */
public final class C50401OQy extends Tensor {
    public ByteBuffer A00;

    @Override // org.pytorch.Tensor
    public MF7 dtype() {
        return MF7.A04;
    }

    @Override // org.pytorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.int8)", AbstractC44814L6t.A1b(this.shape));
    }
}
