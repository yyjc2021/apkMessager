package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.facebook.libyuv.YUVColorConverter;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public final class QYR {
    public final YUVColorConverter A01 = (YUVColorConverter) C272118f.A01(148408);
    public final C4KU A00 = (C4KU) C272118f.A01(32821);

    public static final QYR A00() {
        return new QYR();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D2 A01(byte[] bArr, int i, int i2, int i3) {
        int i4;
        int i5 = i2;
        if (i3 != 90) {
            i4 = i;
            if (i3 == 270) {
                i4 = i5;
                i5 = i;
            }
        }
        int i6 = i4 * i5;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i6);
        byteBufferAllocateDirect.put(bArr, 0, i6);
        byteBufferAllocateDirect.rewind();
        int i7 = (i6 + 1) / 2;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i7);
        byteBufferAllocateDirect2.put(bArr, i6, i7);
        byteBufferAllocateDirect2.rewind();
        int i8 = i4 * 4;
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(i8 * i5);
        byteBufferAllocateDirect3.rewind();
        if (!byteBufferAllocateDirect.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBufferAllocateDirect2.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBufferAllocateDirect3.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        YUVColorConverter.nativeConvertNV12ToARGB(byteBufferAllocateDirect, i4, byteBufferAllocateDirect2, i4, byteBufferAllocateDirect3, i8, i4, i5);
        byteBufferAllocateDirect3.rewind();
        C4KU c4ku = this.A00;
        C2D2 c2d2A03 = c4ku.A03(i4, i5);
        AbstractC22353AkE.A0D(c2d2A03).copyPixelsFromBuffer(byteBufferAllocateDirect3);
        if (i3 == 0) {
            return c2d2A03;
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.postRotate(i3);
        return C4KU.A00((Bitmap) c2d2A03.A09(), matrixA0T, c4ku, 0, 0, i4, i5, true);
    }
}
