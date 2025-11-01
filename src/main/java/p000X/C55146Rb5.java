package p000X;

import android.opengl.GLES20;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlGenericDrawer;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* renamed from: X.Rb5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C55146Rb5 implements InterfaceC55926RsZ {
    public static final FloatBuffer A08;
    public static final FloatBuffer A09;
    public String A00;
    public String A01;
    public InterfaceC55847Rqu A02;
    public int A03;
    public int A04;
    public int A05;
    public Integer A06;
    public C53761QaV A07;

    static {
        FloatBuffer floatBufferA11 = AbstractC50865Og0.A11(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}, 32);
        floatBufferA11.position(0);
        A08 = floatBufferA11;
        FloatBuffer floatBufferA112 = AbstractC50865Og0.A11(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}, 32);
        floatBufferA112.position(0);
        A09 = floatBufferA112;
    }

    private void A00(Integer num, float[] fArr, int i) {
        C53761QaV c53761QaV;
        if (num.equals(this.A06)) {
            c53761QaV = this.A07;
        } else {
            this.A06 = null;
            C53761QaV c53761QaV2 = this.A07;
            if (c53761QaV2 != null) {
                c53761QaV2.A03();
                this.A07 = null;
            }
            String str = this.A01;
            String strReplace = this.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Integer num2 = C0RG.A00;
            if (num == num2) {
                sbA0k.append("#extension GL_OES_EGL_image_external : require\n");
            }
            sbA0k.append("precision mediump float;\n");
            sbA0k.append("varying vec2 tc;\n");
            Integer num3 = C0RG.A0C;
            if (num == num3) {
                AbstractC50865Og0.A1W(sbA0k);
            } else {
                String str2 = num == num2 ? "samplerExternalOES" : "sampler2D";
                sbA0k.append("uniform ");
                sbA0k.append(str2);
                sbA0k.append(" tex;\n");
                strReplace = strReplace.replace("sample(", "texture2D(tex, ");
            }
            c53761QaV = new C53761QaV(str, AnonymousClass001.A0e(strReplace, sbA0k));
            this.A06 = num;
            this.A07 = c53761QaV;
            c53761QaV.A04();
            if (num == num3) {
                GLES20.glUniform1i(c53761QaV.A02("y_tex"), 0);
                GLES20.glUniform1i(c53761QaV.A02("u_tex"), 1);
                GLES20.glUniform1i(c53761QaV.A02("v_tex"), 2);
            } else {
                GLES20.glUniform1i(c53761QaV.A02("tex"), 0);
            }
            QB6.A00("Create shader");
            this.A02.CHU(c53761QaV);
            this.A05 = c53761QaV.A02(GlGenericDrawer.TEXTURE_MATRIX_NAME);
            this.A03 = c53761QaV.A01(GlGenericDrawer.INPUT_VERTEX_COORDINATE_NAME);
            this.A04 = c53761QaV.A01(GlGenericDrawer.INPUT_TEXTURE_COORDINATE_NAME);
        }
        c53761QaV.A04();
        GLES20.glEnableVertexAttribArray(this.A03);
        GLES20.glVertexAttribPointer(this.A03, 2, 5126, false, 0, (Buffer) A08);
        GLES20.glEnableVertexAttribArray(this.A04);
        GLES20.glVertexAttribPointer(this.A04, 2, 5126, false, 0, (Buffer) A09);
        GLES20.glUniformMatrix4fv(this.A05, 1, false, fArr, 0);
        this.A02.CLw(fArr, i);
        QB6.A00("Prepare shader");
    }

    @Override // p000X.InterfaceC55926RsZ
    public void APr(int[] iArr, float[] fArr, int i, int i2, int i3, int i4) {
        A00(C0RG.A0C, fArr, i);
        for (int i5 = 0; i5 < 3; i5++) {
            GLES20.glActiveTexture(33984 + i5);
            GLES20.glBindTexture(3553, iArr[i5]);
        }
        GLES20.glViewport(0, 0, i3, i4);
        GLES20.glDrawArrays(5, 0, 4);
        int i6 = 0;
        do {
            GLES20.glActiveTexture(i6 + 33984);
            GLES20.glBindTexture(3553, 0);
            i6++;
        } while (i6 < 3);
    }

    @Override // p000X.InterfaceC55926RsZ
    public void drawOes(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        A00(C0RG.A00, fArr, i2);
        char cA00 = AbstractC50864Ofz.A00(i);
        GLES20.glViewport(i4, i5, i6, i7);
        AbstractC50865Og0.A1F(cA00);
    }

    @Override // p000X.InterfaceC55926RsZ
    public void drawRgb(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        A00(C0RG.A01, fArr, i2);
        int iA05 = AbstractC50866Og1.A05(i);
        GLES20.glViewport(i4, i5, i6, i7);
        AbstractC50865Og0.A1F(iA05);
    }

    @Override // p000X.InterfaceC55926RsZ
    public void release() {
        C53761QaV c53761QaV = this.A07;
        if (c53761QaV != null) {
            c53761QaV.A03();
            this.A07 = null;
            this.A06 = null;
        }
    }
}
