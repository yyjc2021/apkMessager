package p000X;

import android.graphics.Matrix;
import android.opengl.GLES20;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrameDrawer;
import java.nio.ByteBuffer;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
import org.webrtc.YuvHelper;

/* renamed from: X.QkR */
/* loaded from: classes10.dex */
public final class C53986QkR {
    public static final float[] A06 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    public int A00;
    public int A01;
    public VideoFrame A02;
    public final float[] A03 = new float[6];
    public final QIG A05 = new QIG();
    public final Matrix A04 = AbstractC36435HSq.A0T();

    public static void A00(Matrix matrix, InterfaceC55926RsZ interfaceC55926RsZ, VideoFrame.TextureBuffer textureBuffer, int i, int i2, int i3, int i4, int i5, int i6) {
        Matrix matrix2 = new Matrix(textureBuffer.getTransformMatrix());
        matrix2.preConcat(matrix);
        float[] fArrA01 = A01(matrix2);
        int iOrdinal = textureBuffer.getType().ordinal();
        if (iOrdinal == 0) {
            interfaceC55926RsZ.drawOes(textureBuffer.getTextureId(), fArrA01, i, i2, i3, i4, i5, i6);
        } else {
            if (iOrdinal != 1) {
                throw AnonymousClass001.A0T("Unknown texture type.");
            }
            interfaceC55926RsZ.drawRgb(textureBuffer.getTextureId(), fArrA01, i, i2, i3, i4, i5, i6);
        }
    }

    public static float[] A01(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        fArrA1Y[0] = fArr[0];
        fArrA1Y[1] = fArr[3];
        fArrA1Y[2] = 0.0f;
        fArrA1Y[3] = fArr[6];
        fArrA1Y[4] = fArr[1];
        fArrA1Y[5] = fArr[4];
        fArrA1Y[6] = 0.0f;
        fArrA1Y[7] = fArr[7];
        fArrA1Y[8] = 0.0f;
        fArrA1Y[9] = 0.0f;
        fArrA1Y[10] = 1.0f;
        fArrA1Y[11] = 0.0f;
        fArrA1Y[12] = fArr[2];
        fArrA1Y[13] = fArr[5];
        fArrA1Y[14] = 0.0f;
        fArrA1Y[15] = fArr[8];
        return fArrA1Y;
    }

    public void A02() {
        QIG qig = this.A05;
        qig.A00 = null;
        int[] iArr = qig.A01;
        if (iArr != null) {
            GLES20.glDeleteTextures(3, iArr, 0);
            qig.A01 = null;
        }
        this.A02 = null;
    }

    public void A03(Matrix matrix, InterfaceC55926RsZ interfaceC55926RsZ, VideoFrame videoFrame, int i, int i2) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        float[] fArr = this.A03;
        matrix.mapPoints(fArr, A06);
        int i3 = 0;
        do {
            int i4 = i3 * 2;
            fArr[i4] = fArr[i4] * rotatedWidth;
            int i5 = i4 + 1;
            fArr[i5] = fArr[i5] * rotatedHeight;
            i3++;
        } while (i3 < 3);
        float f = fArr[0];
        float f2 = fArr[1];
        int iRound = (int) Math.round(Math.hypot(fArr[2] - f, fArr[3] - f2));
        this.A01 = iRound;
        int iRound2 = (int) Math.round(Math.hypot(fArr[4] - f, fArr[5] - f2));
        this.A00 = iRound2;
        if (iRound <= 0 || iRound2 <= 0) {
            Logging.m497w(VideoFrameDrawer.TAG, AbstractC10760Rg.A0C(iRound, iRound2, "Illegal frame size: ", "x"));
            return;
        }
        boolean z = videoFrame.buffer instanceof VideoFrame.TextureBuffer;
        Matrix matrix2 = this.A04;
        AbstractC50864Ofz.A1K(matrix2);
        if (!z) {
            matrix2.preScale(1.0f, -1.0f);
        }
        matrix2.preRotate(videoFrame.rotation);
        matrix2.preTranslate(-0.5f, -0.5f);
        matrix2.preConcat(matrix);
        if (z) {
            this.A02 = null;
            A00(matrix2, interfaceC55926RsZ, (VideoFrame.TextureBuffer) videoFrame.buffer, this.A01, this.A00, 0, 0, i, i2);
            return;
        }
        if (videoFrame != this.A02) {
            this.A02 = videoFrame;
            VideoFrame.I420Buffer i420 = videoFrame.buffer.toI420();
            QIG qig = this.A05;
            int[] iArr = {i420.getStrideY(), i420.getStrideU(), i420.getStrideV()};
            ByteBuffer[] byteBufferArr = {i420.getDataY(), i420.getDataU(), i420.getDataV()};
            int width = i420.getWidth();
            int height = i420.getHeight();
            int i6 = 0;
            int i7 = width / 2;
            int[] iArr2 = {width, i7, i7};
            int i8 = height / 2;
            int[] iArr3 = {height, i8, i8};
            int i9 = 0;
            int iMax = 0;
            do {
                int i10 = iArr[i9];
                int i11 = iArr2[i9];
                if (i10 > i11) {
                    iMax = Math.max(iMax, i11 * iArr3[i9]);
                }
                i9++;
            } while (i9 < 3);
            if (iMax > 0 && ((byteBuffer2 = qig.A00) == null || byteBuffer2.capacity() < iMax)) {
                qig.A00 = ByteBuffer.allocateDirect(iMax);
            }
            if (qig.A01 == null) {
                qig.A01 = new int[3];
                int i12 = 0;
                do {
                    int[] iArr4 = qig.A01;
                    int iA02 = AbstractC50865Og0.A02(3553);
                    QB6.A00("generateTexture");
                    iArr4[i12] = iA02;
                    i12++;
                } while (i12 < 3);
            }
            do {
                GLES20.glActiveTexture(33984 + i6);
                GLES20.glBindTexture(3553, qig.A01[i6]);
                int i13 = iArr[i6];
                int i14 = iArr2[i6];
                if (i13 == i14) {
                    byteBuffer = byteBufferArr[i6];
                } else {
                    ByteBuffer byteBuffer3 = byteBufferArr[i6];
                    ByteBuffer byteBuffer4 = qig.A00;
                    int i15 = iArr3[i6];
                    YuvHelper.A00(byteBuffer3, "src");
                    YuvHelper.A00(byteBuffer4, "dst");
                    YuvHelper.nativeCopyPlane(byteBuffer3, i13, byteBuffer4, i14, i14, i15);
                    byteBuffer = qig.A00;
                }
                GLES20.glTexImage2D(3553, 0, 6409, iArr2[i6], iArr3[i6], 0, 6409, 5121, byteBuffer);
                i6++;
            } while (i6 < 3);
            i420.release();
        }
        interfaceC55926RsZ.APr(this.A05.A01, A01(matrix2), this.A01, this.A00, i, i2);
    }
}
