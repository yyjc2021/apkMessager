package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.videocodec.effects.model.TextData;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.nio.FloatBuffer;
import java.util.Collection;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public class RA3 implements InterfaceC22245AiP, CallerContextable {
    public static final String __redex_internal_original_name = "TextRenderer";
    public int A00;
    public int A01;
    public TextData A02;
    public C51047Oj9 A03;
    public final RectF A04;
    public final float[] A05;
    public final QXP A06;

    public RA3(TextData textData, QXP qxp) {
        C24750yX.A0G(qxp, 2);
        this.A04 = AbstractC50864Ofz.A0R();
        this.A05 = AbstractC50863Ofy.A1Y();
        this.A02 = textData;
        this.A06 = qxp;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return __redex_internal_original_name;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        TextData textData = this.A02;
        if (textData == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) textData._texts);
        C24750yX.A0C(immutableListCopyOf);
        if (immutableListCopyOf.isEmpty()) {
            return false;
        }
        C51047Oj9 c51047Oj9 = this.A03;
        if (c51047Oj9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj9.A01();
        c51046Oj8A01.A04("uSceneMatrix", this.A05);
        QXP qxp = this.A06;
        qxp.A07 = c51046Oj8A01;
        GLES20.glUniform4f(C51046Oj8.A00(c51046Oj8A01, "vTextColor"), 1.0f, 1.0f, 1.0f, 1.0f);
        C52791PtR c52791PtR = qxp.A09;
        GLES20.glBindTexture(3553, qxp.A05);
        c52791PtR.A01 = 0;
        c52791PtR.A04.A01.rewind();
        c52791PtR.A05.A01.rewind();
        TextData textData2 = this.A02;
        if (textData2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) textData2._texts);
        C24750yX.A0C(immutableListCopyOf2);
        C4GG c4ggA0e = C18N.A0e(immutableListCopyOf2);
        while (c4ggA0e.hasNext()) {
            TextData.Text text = (TextData.Text) c4ggA0e.next();
            String str = text.string;
            float f = text.f3832X;
            float f2 = text.f3833Y;
            C24750yX.A0G(str, 0);
            float f3 = qxp.A03 * 1.0f;
            float f4 = qxp.A04 * 1.0f;
            int length = str.length();
            float f5 = 0.0f * 1.0f;
            float f6 = f + ((f4 / 2.0f) - f5);
            float f7 = f2 + ((f3 / 2.0f) - f5);
            for (int i = 0; i < length; i++) {
                int iCharAt = str.charAt(i) - ' ';
                if (iCharAt < 0 || iCharAt >= 96) {
                    iCharAt = 95;
                }
                C52602Pq9 c52602Pq9 = qxp.A0B[iCharAt];
                if (c52602Pq9 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C51046Oj8 c51046Oj8 = qxp.A07;
                if (c51046Oj8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c52791PtR.A01 == c52791PtR.A00) {
                    c52791PtR.A00(c51046Oj8);
                    c52791PtR.A01 = 0;
                    c52791PtR.A04.A01.rewind();
                    c52791PtR.A05.A01.rewind();
                }
                float f8 = f4 / 2.0f;
                float f9 = f3 / 2.0f;
                float f10 = f6 - f8;
                float f11 = f7 - f9;
                float f12 = f6 + f8;
                float f13 = f7 + f9;
                FloatBuffer floatBuffer = c52791PtR.A04.A01;
                floatBuffer.put(f10);
                floatBuffer.put(f11);
                FloatBuffer floatBuffer2 = c52791PtR.A05.A01;
                float f14 = c52602Pq9.A00;
                floatBuffer2.put(f14);
                float f15 = c52602Pq9.A03;
                floatBuffer2.put(f15);
                floatBuffer.put(f12);
                floatBuffer.put(f11);
                float f16 = c52602Pq9.A01;
                floatBuffer2.put(f16);
                floatBuffer2.put(f15);
                floatBuffer.put(f12);
                floatBuffer.put(f13);
                floatBuffer2.put(f16);
                float f17 = c52602Pq9.A02;
                floatBuffer2.put(f17);
                floatBuffer.put(f10);
                floatBuffer.put(f13);
                floatBuffer2.put(f14);
                floatBuffer2.put(f17);
                c52791PtR.A01++;
                f6 += (qxp.A0A[iCharAt] + 0.0f) * 1.0f;
            }
        }
        C51046Oj8 c51046Oj82 = qxp.A07;
        if (c51046Oj82 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52791PtR.A00(c51046Oj82);
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        float[] fArr = this.A05;
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, -1.0f, -1.0f, 0.0f);
        RectF rectF = this.A04;
        Matrix.scaleM(fArr, 0, (2.0f / this.A01) * rectF.width(), (2.0f / this.A00) * rectF.height(), 0.0f);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        QXP qxp;
        int i;
        Typeface typefaceCreateFromFile;
        float[] fArr;
        int i2;
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A03 = interfaceC55907Rs9.AIw(R.raw.text_vs, R.raw.text_fs);
        TextData textData = this.A02;
        if (textData == null) {
            throw AnonymousClass001.A0O();
        }
        String str = textData.fontPath;
        if (str == null || str.length() == 0) {
            qxp = this.A06;
            i = textData.fontSize;
            typefaceCreateFromFile = Typeface.DEFAULT;
            C24750yX.A0D(typefaceCreateFromFile);
        } else {
            qxp = this.A06;
            File fileA0G = AnonymousClass001.A0G(str);
            i = textData.fontSize;
            typefaceCreateFromFile = Typeface.createFromFile(fileA0G);
            C24750yX.A0F(typefaceCreateFromFile);
        }
        C24750yX.A0G(typefaceCreateFromFile, 0);
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setAntiAlias(true);
        paintA0U.setTextSize(i);
        paintA0U.setColor(-1);
        paintA0U.setTypeface(typefaceCreateFromFile);
        Paint.FontMetrics fontMetrics = paintA0U.getFontMetrics();
        qxp.A02 = (float) Math.ceil(Math.abs(fontMetrics.bottom) + Math.abs(fontMetrics.top));
        qxp.A01 = (float) Math.ceil(Math.abs(fontMetrics.descent));
        char[] cArr = new char[2];
        qxp.A00 = 0.0f;
        float[] fArr2 = new float[2];
        int i3 = 0;
        int i4 = 32;
        int i5 = 0;
        do {
            cArr[0] = (char) i4;
            paintA0U.getTextWidths(cArr, 0, 1, fArr2);
            fArr = qxp.A0A;
            float f = fArr2[0];
            fArr[i5] = f;
            if (f > qxp.A00) {
                qxp.A00 = f;
            }
            i5++;
            i4++;
        } while (i4 < 127);
        cArr[0] = ' ';
        paintA0U.getTextWidths(cArr, 0, 1, fArr2);
        float f2 = fArr2[0];
        fArr[i5] = f2;
        float f3 = qxp.A00;
        if (f2 > f3) {
            qxp.A00 = f2;
            f3 = f2;
        }
        float f4 = qxp.A02;
        int i6 = (int) f3;
        qxp.A04 = i6;
        int i7 = (int) f4;
        qxp.A03 = i7;
        if (i6 <= i7) {
            i6 = i7;
        }
        if (i6 < 6 || i6 > 180) {
            return;
        }
        if (i6 <= 24) {
            i2 = 256;
        } else if (i6 <= 40) {
            i2 = 512;
        } else {
            i2 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            if (i6 <= 80) {
                i2 = 1024;
            }
        }
        qxp.A06 = i2;
        C2D2 c2d2A03 = qxp.A08.A03(i2, i2);
        Bitmap bitmap = (Bitmap) c2d2A03.A09();
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmap);
        bitmap.eraseColor(0);
        float f5 = 0.0f;
        float f6 = ((qxp.A03 - 1) - qxp.A01) - 0.0f;
        float f7 = 0.0f;
        int i8 = 32;
        do {
            cArr[0] = (char) i8;
            canvasA0S.drawText(cArr, 0, 1, f7, f6, paintA0U);
            float f8 = qxp.A04;
            f7 += f8;
            if ((f7 + f8) - 0.0f > qxp.A06) {
                f6 += qxp.A03;
                f7 = 0.0f;
            }
            i8++;
        } while (i8 < 127);
        cArr[0] = ' ';
        canvasA0S.drawText(cArr, 0, 1, f7, f6, paintA0U);
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i9 = iArr[0];
        qxp.A05 = i9;
        GLES20.glBindTexture(3553, i9);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        c2d2A03.close();
        float f9 = 0.0f;
        do {
            C52602Pq9[] c52602Pq9Arr = qxp.A0B;
            float f10 = qxp.A06;
            int i10 = qxp.A04;
            int i11 = qxp.A03;
            C52602Pq9 c52602Pq9 = new C52602Pq9();
            float f11 = f5 / f10;
            c52602Pq9.A00 = f11;
            float f12 = f9 / f10;
            c52602Pq9.A02 = f12;
            c52602Pq9.A01 = f11 + ((i10 - 1) / f10);
            c52602Pq9.A03 = f12 + ((i11 - 1) / f10);
            c52602Pq9Arr[i3] = c52602Pq9;
            float f13 = i10;
            f5 += f13;
            if (f13 + f5 > f10) {
                f9 += i11;
                f5 = 0.0f;
            }
            i3++;
        } while (i3 < 96);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        this.A04.set(rectF);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        TextData textData = this.A02;
        if (textData == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) textData._texts);
        C24750yX.A0C(immutableListCopyOf);
        return AbstractC50863Ofy.A1T(immutableListCopyOf);
    }
}
