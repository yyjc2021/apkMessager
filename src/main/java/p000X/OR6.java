package p000X;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class OR6 extends Tensor {
    public FloatBuffer A00;

    @Override // org.pytorch.executorch.Tensor
    public EnumC46608MHq dtype() {
        return EnumC46608MHq.FLOAT;
    }

    @Override // org.pytorch.executorch.Tensor
    public float[] getDataAsFloatArray() {
        FloatBuffer floatBuffer = this.A00;
        floatBuffer.rewind();
        float[] fArr = new float[floatBuffer.remaining()];
        floatBuffer.get(fArr);
        return fArr;
    }

    @Override // org.pytorch.executorch.Tensor
    public Buffer getRawDataBuffer() {
        return this.A00;
    }

    public String toString() {
        return String.format("Tensor(%s, dtype=torch.float32)", AbstractC44814L6t.A1b(this.shape));
    }
}
