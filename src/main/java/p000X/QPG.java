package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.facebook.libyuv.YUVColorConverter;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QPG {
    public C0M4 A00;
    public InterfaceC76673fl A01;

    public static final QPG A00(C45U c45u) {
        QPG qpg = new QPG();
        new C271918d((InterfaceC76673fl) null, 49153);
        AbstractC272018e.A0E(164246);
        qpg.A00 = C271818c.A00(148408);
        qpg.A01 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qpg;
    }

    public void A01(Bitmap bitmap, Bitmap bitmap2) {
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmap2);
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setFilterBitmap(true);
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int width2 = (bitmap.getWidth() - width) / 2;
        int height2 = (bitmap.getHeight() - height) / 2;
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.setRectToRect(new RectF(width2, height2, width2 + width, height2 + height), new RectF(0.0f, 0.0f, width, height), Matrix.ScaleToFit.FILL);
        canvasA0S.drawBitmap(bitmap, matrixA0T, paintA0U);
    }

    public void A02(Bitmap bitmap, byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.rewind();
        ByteBuffer byteBufferSlice = byteBufferAllocateDirect.slice();
        int i3 = i * i2;
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC44813L6s.A0l(i3 * 4).rewind();
        byteBufferAllocateDirect.position(0);
        byteBufferSlice.position(i3);
        this.A00.get();
        int i4 = i * 4;
        C24750yX.A0G(byteBuffer, 4);
        if (!byteBufferAllocateDirect.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBufferSlice.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        YUVColorConverter.nativeConvertNV12ToARGB(byteBufferAllocateDirect, i, byteBufferSlice, i, byteBuffer, i4, i, i2);
        byteBuffer.rewind();
        bitmap.copyPixelsFromBuffer(byteBuffer);
    }
}
