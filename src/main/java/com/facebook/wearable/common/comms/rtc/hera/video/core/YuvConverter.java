package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLException;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import java.nio.ByteBuffer;
import p000X.AbstractC36435HSq;
import p000X.AbstractC50863Ofy;

/* loaded from: classes10.dex */
public final class YuvConverter {
    public static final String FRAGMENT_SHADER = "uniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 1.5 * xUnit).rgb);\n}\n";
    public static final String TAG = "YuvConverter";
    public final GlGenericDrawer drawer;
    public final GlTextureFrameBuffer i420TextureFrameBuffer;
    public final ShaderCallbacks shaderCallbacks;
    public final ThreadUtils.ThreadChecker threadChecker;
    public final VideoFrameDrawer videoFrameDrawer;

    public YuvConverter(VideoFrameDrawer videoFrameDrawer) {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.threadChecker = threadChecker;
        this.i420TextureFrameBuffer = new GlTextureFrameBuffer(6408);
        ShaderCallbacks shaderCallbacks = new ShaderCallbacks();
        this.shaderCallbacks = shaderCallbacks;
        this.drawer = new GlGenericDrawer(FRAGMENT_SHADER, shaderCallbacks);
        this.videoFrameDrawer = videoFrameDrawer;
        threadChecker.thread = null;
    }

    private VideoFrame.I420Buffer convertInternal(VideoFrame.TextureBuffer textureBuffer) {
        textureBuffer.getWidth();
        textureBuffer.getHeight();
        textureBuffer.retain();
        int width = textureBuffer.getWidth();
        int height = textureBuffer.getHeight();
        int i = ((width + 7) / 8) * 8;
        int i2 = (height + 1) / 2;
        int i3 = height + i2;
        final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i * i3);
        int i4 = i / 4;
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.preTranslate(0.5f, 0.5f);
        matrixA0T.preScale(1.0f, -1.0f);
        matrixA0T.preTranslate(-0.5f, -0.5f);
        this.i420TextureFrameBuffer.setSize(i4, i3);
        GLES20.glBindFramebuffer(36160, this.i420TextureFrameBuffer.frameBufferId);
        GlUtil.checkNoGLES2Error("glBindFramebuffer");
        this.shaderCallbacks.setPlaneY();
        VideoFrameDrawer.drawTexture(this.drawer, textureBuffer, matrixA0T, width, height, 0, 0, i4, height);
        this.shaderCallbacks.setPlaneU();
        int i5 = i4 / 2;
        VideoFrameDrawer.drawTexture(this.drawer, textureBuffer, matrixA0T, width, height, 0, height, i5, i2);
        this.shaderCallbacks.setPlaneV();
        VideoFrameDrawer.drawTexture(this.drawer, textureBuffer, matrixA0T, width, height, i5, height, i5, i2);
        GlTextureFrameBuffer glTextureFrameBuffer = this.i420TextureFrameBuffer;
        GLES20.glReadPixels(0, 0, glTextureFrameBuffer.width, glTextureFrameBuffer.height, 6408, 5121, byteBufferNativeAllocateByteBuffer);
        GlUtil.checkNoGLES2Error("YuvConverter.convert");
        GLES20.glBindFramebuffer(36160, 0);
        int i6 = i * height;
        int i7 = i / 2;
        int i8 = i7 + i6;
        byteBufferNativeAllocateByteBuffer.position(0);
        ByteBuffer byteBufferA0y = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i6);
        byteBufferNativeAllocateByteBuffer.position(i6);
        int i9 = ((i2 - 1) * i) + i7;
        ByteBuffer byteBufferA0y2 = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i6 + i9);
        byteBufferNativeAllocateByteBuffer.position(i8);
        ByteBuffer byteBufferA0y3 = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i8 + i9);
        textureBuffer.release();
        return JavaI420Buffer.wrap(width, height, byteBufferA0y, i, byteBufferA0y2, i, byteBufferA0y3, i, new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
            }
        });
    }

    public VideoFrame.I420Buffer convert(VideoFrame.TextureBuffer textureBuffer) {
        try {
            return convertInternal(textureBuffer);
        } catch (GLException unused) {
            return null;
        }
    }

    public void release() {
        this.threadChecker.checkIsOnValidThread();
        this.drawer.release();
        this.i420TextureFrameBuffer.release();
        this.videoFrameDrawer.release();
        this.threadChecker.thread = null;
    }

    public class ShaderCallbacks implements GlGenericDrawer.ShaderCallbacks {
        public float[] coeffs;
        public int coeffsLoc;
        public float stepSize;
        public int xUnitLoc;
        public static final float[] yCoeffs = {0.256788f, 0.504129f, 0.0979059f, 0.0627451f};
        public static final float[] uCoeffs = {-0.148223f, -0.290993f, 0.439216f, 0.501961f};
        public static final float[] vCoeffs = {0.439216f, -0.367788f, -0.0714274f, 0.501961f};

        public /* synthetic */ ShaderCallbacks(AbstractC03701 abstractC03701) {
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer.ShaderCallbacks
        public void onNewShader(GlShader glShader) {
            this.xUnitLoc = glShader.getUniformLocation("xUnit");
            this.coeffsLoc = glShader.getUniformLocation("coeffs");
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer.ShaderCallbacks
        public void onPrepareShader(GlShader glShader, float[] fArr, int i, int i2, int i3, int i4) {
            GLES20.glUniform4fv(this.coeffsLoc, 1, this.coeffs, 0);
            int i5 = this.xUnitLoc;
            float f = this.stepSize;
            float f2 = i;
            GLES20.glUniform2f(i5, (fArr[0] * f) / f2, (f * fArr[1]) / f2);
        }

        public void setPlaneU() {
            this.coeffs = uCoeffs;
            this.stepSize = 2.0f;
        }

        public void setPlaneV() {
            this.coeffs = vCoeffs;
            this.stepSize = 2.0f;
        }

        public void setPlaneY() {
            this.coeffs = yCoeffs;
            this.stepSize = 1.0f;
        }

        public ShaderCallbacks() {
        }
    }

    public YuvConverter() {
        this(new VideoFrameDrawer());
    }
}
