package p000X;

import java.nio.ByteBuffer;
import java.util.Arrays;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class OR1 extends Tensor {
    public ByteBuffer A00;
    public EnumC46608MHq A01;

    @Override // org.pytorch.executorch.Tensor
    public EnumC46608MHq dtype() {
        return this.A01;
    }

    public String toString() {
        return String.format("Unsupported tensor(%s, dtype=%d)", Arrays.toString(this.shape), this.A01);
    }
}
