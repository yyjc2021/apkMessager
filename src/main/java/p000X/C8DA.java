package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.8DA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DA {
    public final int A00;
    public final FloatBuffer A01;

    public C8DA(float[] fArr) {
        int length = fArr.length;
        if (length % 2 != 0) {
            throw new IllegalArgumentException();
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        this.A01 = (FloatBuffer) floatBufferAsFloatBuffer.position(0);
        this.A00 = 2;
    }
}
