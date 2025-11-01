package p000X;

import java.nio.Buffer;
import java.nio.IntBuffer;
import org.pytorch.Tensor;

/* renamed from: X.OQw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50399OQw extends Tensor {
    public IntBuffer A00;

    @Override // org.pytorch.Tensor
    public MF7 dtype() {
        return MF7.A02;
    }

    @Override // org.pytorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.int32)", AbstractC44814L6t.A1b(this.shape));
    }
}
