package p000X;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes10.dex */
public abstract class Q8T {
    public static final Bitmap A00(int i, int i2) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, byteBufferAllocateDirect);
        byteBufferAllocateDirect.rewind();
        AbstractC56314S0i.A02("glReadPixels", new Object[0]);
        int i3 = i * 4;
        int iArrayOffset = byteBufferAllocateDirect.arrayOffset();
        int iArrayOffset2 = byteBufferAllocateDirect.arrayOffset() + ((i2 - 1) * i3);
        byte[] bArr = new byte[i3];
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            if (i4 >= i2 / 2) {
                byteBufferAllocateDirect.rewind();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                return bitmapCreateBitmap;
            }
            System.arraycopy(byteBufferAllocateDirect.array(), iArrayOffset, bArr, 0, i3);
            System.arraycopy(byteBufferAllocateDirect.array(), iArrayOffset2, byteBufferAllocateDirect.array(), iArrayOffset, i3);
            System.arraycopy(bArr, 0, byteBufferAllocateDirect.array(), iArrayOffset2, i3);
            iArrayOffset += i3;
            iArrayOffset2 -= i3;
            i4 = i5;
        }
    }
}
