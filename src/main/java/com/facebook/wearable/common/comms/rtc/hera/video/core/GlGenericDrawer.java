package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.opengl.GLES20;
import com.facebook.wearable.common.comms.rtc.hera.video.core.RendererCommon;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;

/* loaded from: classes10.dex */
public class GlGenericDrawer implements RendererCommon.GlDrawer {
    public static final String DEFAULT_VERTEX_SHADER_STRING = "varying vec2 tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\nuniform mat4 tex_mat;\nvoid main() {\n  gl_Position = in_pos;\n  tc = (tex_mat * in_tc).xy;\n}\n";
    public static final FloatBuffer FULL_RECTANGLE_BUFFER = GlUtil.createFloatBuffer(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    public static final FloatBuffer FULL_RECTANGLE_TEXTURE_BUFFER = GlUtil.createFloatBuffer(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    public static final String INPUT_TEXTURE_COORDINATE_NAME = "in_tc";
    public static final String INPUT_VERTEX_COORDINATE_NAME = "in_pos";
    public static final String TEXTURE_MATRIX_NAME = "tex_mat";
    public GlShader currentShader;
    public ShaderType currentShaderType;
    public final String genericFragmentSource;
    public int inPosLocation;
    public int inTcLocation;
    public final ShaderCallbacks shaderCallbacks;
    public int texMatrixLocation;
    public final String vertexShader;

    public interface ShaderCallbacks {
        void onNewShader(GlShader glShader);

        void onPrepareShader(GlShader glShader, float[] fArr, int i, int i2, int i3, int i4);
    }

    public enum ShaderType {
        OES,
        RGB,
        YUV
    }

    public GlGenericDrawer(String str, ShaderCallbacks shaderCallbacks) {
        this(DEFAULT_VERTEX_SHADER_STRING, str, shaderCallbacks);
    }

    public static String createFragmentShaderString(String str, ShaderType shaderType) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        ShaderType shaderType2 = ShaderType.OES;
        if (shaderType == shaderType2) {
            sbA0k.append("#extension GL_OES_EGL_image_external : require\n");
        }
        sbA0k.append("precision mediump float;\n");
        sbA0k.append("varying vec2 tc;\n");
        if (shaderType == ShaderType.YUV) {
            AbstractC50865Og0.A1W(sbA0k);
        } else {
            String str2 = shaderType == shaderType2 ? "samplerExternalOES" : "sampler2D";
            sbA0k.append("uniform ");
            sbA0k.append(str2);
            sbA0k.append(" tex;\n");
            str = str.replace("sample(", "texture2D(tex, ");
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }

    private void prepareShader(ShaderType shaderType, float[] fArr, int i, int i2, int i3, int i4) {
        GlShader glShaderCreateShader;
        if (shaderType.equals(this.currentShaderType)) {
            glShaderCreateShader = this.currentShader;
        } else {
            this.currentShaderType = null;
            GlShader glShader = this.currentShader;
            if (glShader != null) {
                glShader.release();
                this.currentShader = null;
            }
            glShaderCreateShader = createShader(shaderType);
            this.currentShaderType = shaderType;
            this.currentShader = glShaderCreateShader;
            glShaderCreateShader.useProgram();
            if (shaderType == ShaderType.YUV) {
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("y_tex"), 0);
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("u_tex"), 1);
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("v_tex"), 2);
            } else {
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("tex"), 0);
            }
            GlUtil.checkNoGLES2Error("Create shader");
            this.shaderCallbacks.onNewShader(glShaderCreateShader);
            this.texMatrixLocation = glShaderCreateShader.getUniformLocation(TEXTURE_MATRIX_NAME);
            this.inPosLocation = glShaderCreateShader.getAttribLocation(INPUT_VERTEX_COORDINATE_NAME);
            this.inTcLocation = glShaderCreateShader.getAttribLocation(INPUT_TEXTURE_COORDINATE_NAME);
        }
        AnonymousClass066.A00(glShaderCreateShader);
        glShaderCreateShader.useProgram();
        GLES20.glEnableVertexAttribArray(this.inPosLocation);
        GLES20.glVertexAttribPointer(this.inPosLocation, 2, 5126, false, 0, (Buffer) FULL_RECTANGLE_BUFFER);
        GLES20.glEnableVertexAttribArray(this.inTcLocation);
        GLES20.glVertexAttribPointer(this.inTcLocation, 2, 5126, false, 0, (Buffer) FULL_RECTANGLE_TEXTURE_BUFFER);
        GLES20.glUniformMatrix4fv(this.texMatrixLocation, 1, false, fArr, 0);
        this.shaderCallbacks.onPrepareShader(glShaderCreateShader, fArr, i, i2, i3, i4);
        GlUtil.checkNoGLES2Error("Prepare shader");
    }

    public GlShader createShader(ShaderType shaderType) {
        return new GlShader(this.vertexShader, createFragmentShaderString(this.genericFragmentSource, shaderType));
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RendererCommon.GlDrawer
    public void drawOes(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        prepareShader(ShaderType.OES, fArr, i2, i3, i6, i7);
        char cA00 = AbstractC50864Ofz.A00(i);
        GLES20.glViewport(i4, i5, i6, i7);
        AbstractC50865Og0.A1F(cA00);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RendererCommon.GlDrawer
    public void drawRgb(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        prepareShader(ShaderType.RGB, fArr, i2, i3, i6, i7);
        int iA05 = AbstractC50866Og1.A05(i);
        GLES20.glViewport(i4, i5, i6, i7);
        AbstractC50865Og0.A1F(iA05);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RendererCommon.GlDrawer
    public void drawYuv(int[] iArr, float[] fArr, int i, int i2, int i3, int i4, int i5, int i6) {
        prepareShader(ShaderType.YUV, fArr, i, i2, i5, i6);
        for (int i7 = 0; i7 < 3; i7++) {
            GLES20.glActiveTexture(33984 + i7);
            GLES20.glBindTexture(3553, iArr[i7]);
        }
        GLES20.glViewport(i3, i4, i5, i6);
        GLES20.glDrawArrays(5, 0, 4);
        int i8 = 0;
        do {
            GLES20.glActiveTexture(i8 + 33984);
            GLES20.glBindTexture(3553, 0);
            i8++;
        } while (i8 < 3);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.RendererCommon.GlDrawer
    public void release() {
        GlShader glShader = this.currentShader;
        if (glShader != null) {
            glShader.release();
            this.currentShader = null;
            this.currentShaderType = null;
        }
    }

    public GlGenericDrawer(String str, String str2, ShaderCallbacks shaderCallbacks) {
        this.vertexShader = str;
        this.genericFragmentSource = str2;
        this.shaderCallbacks = shaderCallbacks;
    }
}
