package p000X;

import android.opengl.GLES20;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlRectDrawer;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rb6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55147Rb6 implements InterfaceC55926RsZ {
    public static final FloatBuffer A0A;
    public static final FloatBuffer A0B;
    public Integer A00;
    public boolean A03;
    public boolean A04;
    public int A05;
    public int A06;
    public int A07;
    public Integer A08;
    public C53761QaV A09;
    public String A02 = GlGenericDrawer.DEFAULT_VERTEX_SHADER_STRING;
    public String A01 = GlRectDrawer.FRAGMENT_SHADER;

    static {
        FloatBuffer floatBufferA11 = AbstractC50865Og0.A11(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}, 32);
        floatBufferA11.position(0);
        A0A = floatBufferA11;
        FloatBuffer floatBufferA112 = AbstractC50865Og0.A11(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}, 32);
        floatBufferA112.position(0);
        A0B = floatBufferA112;
    }

    public C55147Rb6() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final void A00(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        if (this.A00 != C0RG.A01) {
            GLES20.glViewport(i3, i4, i5, i6);
            return;
        }
        if (this.A03) {
            i /= 2;
        }
        float f = i / i2;
        if (i5 > i6) {
            i7 = (int) (i5 / f);
            if (i7 < i6) {
                int i8 = (int) (i6 * f);
                i3 = (i5 - i8) / 2;
                i5 = i8;
                i7 = i6;
            }
            i4 = (i6 - i7) / 2;
        } else {
            int i9 = (int) (i6 * f);
            if (i9 < i5) {
                int i10 = (int) (i5 / f);
                i4 = (i6 - i10) / 2;
                i6 = i10;
                i9 = i5;
            }
            i3 = (i5 - i9) / 2;
            i5 = i9;
            i7 = i6;
        }
        GLES20.glViewport(i3, i4, i5, i7);
    }

    private final void A01(Integer num, float[] fArr) {
        C53761QaV c53761QaV;
        if (num == this.A08) {
            c53761QaV = this.A09;
            if (c53761QaV == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            this.A08 = null;
            C53761QaV c53761QaV2 = this.A09;
            if (c53761QaV2 != null) {
                c53761QaV2.A03();
            }
            this.A09 = null;
            C24750yX.A0G(num, 0);
            Integer num2 = C0RG.A0N;
            String strA0Y = (num == num2 || num == C0RG.A0Y) ? "\n      void main() {\n        // Sample the color and alpha from the split texture\n        vec4 baseColor = sample(tc, alpha_tc);\n        float a = baseColor.a;\n        float aa = max(a, 1e-3);// avoid divide-by-zero\n\n        // Dematte from white\n        vec3 fg = clamp((baseColor.rgb - (1.0 - a)) / aa, 0.0, 1.0);\n\n        // Premultiply and output\n        gl_FragColor = vec4(fg * a, a);\n      }\n    " : this.A01;
            String str = (num == num2 || num == C0RG.A0Y) ? "\n      varying vec2 tc;\n      varying vec2 alpha_tc;\n      attribute vec4 in_pos;\n      attribute vec4 in_tc;\n      uniform mat4 tex_mat;\n      \n      void main() {\n        gl_Position = in_pos;\n        \n        float rgbXOrigin = 0.0;\n        float alphaXOrigin = 0.5;\n        float channelScale = 2.0;\n        \n        float rgbX = in_tc.x / channelScale + rgbXOrigin;\n        float alphaX = in_tc.x / channelScale + alphaXOrigin;\n        \n        vec4 posInRgbTexture = vec4(rgbX, in_tc.y, in_tc.zw);\n        vec4 posInAlphaTexture = vec4(alphaX, in_tc.y, in_tc.zw);\n        \n        tc = (tex_mat * posInRgbTexture).xy;\n        alpha_tc = (tex_mat * posInAlphaTexture).xy;\n      }\n    " : this.A02;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Integer num3 = C0RG.A00;
            if (num == num3) {
                sbA0k.append("#extension GL_OES_EGL_image_external : require\n");
            }
            sbA0k.append("precision mediump float;\n");
            sbA0k.append("varying vec2 tc;\n");
            if (num == num2 || num == C0RG.A0Y) {
                sbA0k.append("varying vec2 alpha_tc;\n");
            }
            Integer num4 = C0RG.A0C;
            if (num == num4 || num == num2 || num == C0RG.A0Y) {
                sbA0k.append("uniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;");
                sbA0k.append((num == num2 || num == C0RG.A0Y) ? "vec4 sample(vec2 p, vec2 a) {\n" : "vec4 sample(vec2 p) {\n");
                sbA0k.append("float y = texture2D(y_tex, p).r * 1.16438;\nfloat u = texture2D(u_tex, p).r;\nfloat v = texture2D(v_tex, p).r;");
                if (num == num2) {
                    sbA0k.append("float alphaY = texture2D(y_tex, a).r;");
                }
                sbA0k.append(num == num2 ? "vec4 texColor = vec4(y + 1.59603 * v - 0.874202, y - 0.391762 * u - 0.812968 * v + 0.531668, y + 2.01723 * u - 1.08563, alphaY);" : "vec4 texColor = vec4(y + 1.59603 * v - 0.874202, y - 0.391762 * u - 0.812968 * v + 0.531668, y + 2.01723 * u - 1.08563, 1);");
                sbA0k.append("  return texColor;\n");
                sbA0k.append("}\n");
            } else {
                String str2 = num == num3 ? "samplerExternalOES" : "sampler2D";
                sbA0k.append("uniform ");
                sbA0k.append(str2);
                sbA0k.append(" tex;\n");
                strA0Y = AbstractC18140lj.A0Y(strA0Y, "sample(", "texture2D(tex, ");
            }
            String strA0e = AnonymousClass001.A0e(strA0Y, sbA0k);
            C24750yX.A0C(strA0e);
            c53761QaV = new C53761QaV(str, strA0e);
            this.A08 = num;
            this.A09 = c53761QaV;
            if (num == num2 || num == C0RG.A0Y) {
                AbstractC50866Og1.A0u();
            }
            c53761QaV.A04();
            if (num == num4 || num == num2 || num == C0RG.A0Y) {
                GLES20.glUniform1i(c53761QaV.A02("y_tex"), 0);
                GLES20.glUniform1i(c53761QaV.A02("u_tex"), 1);
                GLES20.glUniform1i(c53761QaV.A02("v_tex"), 2);
            } else {
                GLES20.glUniform1i(c53761QaV.A02("tex"), 0);
            }
            QB6.A00("Create shader");
            this.A07 = c53761QaV.A02(GlGenericDrawer.TEXTURE_MATRIX_NAME);
            this.A05 = c53761QaV.A01(GlGenericDrawer.INPUT_VERTEX_COORDINATE_NAME);
            this.A06 = c53761QaV.A01(GlGenericDrawer.INPUT_TEXTURE_COORDINATE_NAME);
        }
        c53761QaV.A04();
        GLES20.glEnableVertexAttribArray(this.A05);
        GLES20.glVertexAttribPointer(this.A05, 2, 5126, false, 0, (Buffer) A0A);
        GLES20.glEnableVertexAttribArray(this.A06);
        GLES20.glVertexAttribPointer(this.A06, 2, 5126, false, 0, (Buffer) A0B);
        GLES20.glUniformMatrix4fv(this.A07, 1, false, fArr, 0);
        QB6.A00("Prepare shader");
    }

    @Override // p000X.InterfaceC55926RsZ
    public void APr(int[] iArr, float[] fArr, int i, int i2, int i3, int i4) {
        C24750yX.A0G(iArr, 0);
        Integer num = this.A03 ? this.A04 ? C0RG.A0N : C0RG.A0Y : C0RG.A0C;
        A01(num, fArr);
        for (int i5 = 0; i5 < 3; i5++) {
            GLES20.glActiveTexture(33984 + i5);
            GLES20.glBindTexture(3553, iArr[i5]);
        }
        A00(i, i2, 0, 0, i3, i4);
        GLES20.glDrawArrays(5, 0, 4);
        int i6 = 0;
        do {
            GLES20.glActiveTexture(i6 + 33984);
            GLES20.glBindTexture(3553, 0);
            i6++;
        } while (i6 < 3);
        if (num == C0RG.A0N || num == C0RG.A0Y) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
        }
    }

    @Override // p000X.InterfaceC55926RsZ
    public void drawOes(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        A01(C0RG.A00, fArr);
        char cA00 = AbstractC50864Ofz.A00(i);
        A00(i2, i3, i4, i5, i6, i7);
        AbstractC50865Og0.A1F(cA00);
    }

    @Override // p000X.InterfaceC55926RsZ
    public void drawRgb(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        A01(C0RG.A01, fArr);
        int iA05 = AbstractC50866Og1.A05(i);
        A00(i2, i3, i4, i5, i6, i7);
        AbstractC50865Og0.A1F(iA05);
    }

    @Override // p000X.InterfaceC55926RsZ
    public void release() {
        C53761QaV c53761QaV = this.A09;
        if (c53761QaV != null) {
            c53761QaV.A03();
        }
        this.A09 = null;
        this.A08 = null;
    }
}
