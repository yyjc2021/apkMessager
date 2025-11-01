package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Shader;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jrd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41914Jrd {
    public static final Matrix A0G = AbstractC36435HSq.A0T();
    public int A04;
    public Paint A07;
    public Paint A08;
    public PathMeasure A0B;
    public Matrix A06 = AbstractC36435HSq.A0T();
    public float A01 = 0.0f;
    public float A00 = 0.0f;
    public float A03 = 0.0f;
    public float A02 = 0.0f;
    public int A05 = 255;
    public String A0F = null;
    public Boolean A0E = null;
    public C06A A0C = new C06A(0);
    public C37615Hto A0D = new C37615Hto();
    public Path A09 = AbstractC36435HSq.A0W();
    public Path A0A = AbstractC36435HSq.A0W();

    public C41914Jrd() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0408  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Canvas canvas, Matrix matrix, C37615Hto c37615Hto, C41914Jrd c41914Jrd, int i, int i2) {
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Matrix matrix2 = c37615Hto.A0B;
        matrix2.set(matrix);
        matrix2.preConcat(c37615Hto.A0A);
        canvas.save();
        int i4 = 0;
        while (true) {
            ArrayList arrayList = c37615Hto.A0C;
            int i5 = i4;
            if (i5 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            AbstractC40270J7p abstractC40270J7p = (AbstractC40270J7p) arrayList.get(i5);
            if (abstractC40270J7p instanceof C37615Hto) {
                A00(canvas, matrix2, (C37615Hto) abstractC40270J7p, c41914Jrd, i, i2);
            } else if (abstractC40270J7p instanceof AbstractC37618Htr) {
                AbstractC37618Htr abstractC37618Htr = (AbstractC37618Htr) abstractC40270J7p;
                float f7 = i / c41914Jrd.A03;
                float f8 = i2 / c41914Jrd.A02;
                float fMin = Math.min(f7, f8);
                Matrix matrix3 = c41914Jrd.A06;
                matrix3.set(matrix2);
                matrix3.postScale(f7, f8);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float f9 = fArr[0];
                float f10 = fArr[1];
                float fHypot = (float) Math.hypot(f9, f10);
                float f11 = fArr[2];
                float f12 = fArr[3];
                float f13 = (f9 * f12) - (f10 * f11);
                float fMax = Math.max(fHypot, (float) Math.hypot(f11, f12));
                if (fMax > 0.0f) {
                    float fAbs = Math.abs(f13) / fMax;
                    if (fAbs != 0.0f) {
                        Path path = c41914Jrd.A09;
                        path.reset();
                        JPO[] jpoArr = abstractC37618Htr.A03;
                        if (jpoArr != null) {
                            float[] fArr2 = new float[6];
                            char c = 'm';
                            for (JPO jpo : jpoArr) {
                                char c2 = jpo.A00;
                                float[] fArr3 = jpo.A01;
                                float f14 = fArr2[0];
                                float f15 = fArr2[1];
                                float f16 = fArr2[2];
                                float f17 = fArr2[3];
                                float f18 = fArr2[4];
                                float f19 = fArr2[5];
                                switch (c2) {
                                    case 'A':
                                    case 'a':
                                        i3 = 7;
                                        break;
                                    case 'C':
                                    case 'c':
                                        i3 = 6;
                                        break;
                                    case 'H':
                                    case 'V':
                                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                    case 'v':
                                        i3 = 1;
                                        break;
                                    case 'Q':
                                    case 'S':
                                    case 'q':
                                    case 's':
                                        i3 = 4;
                                        break;
                                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                                    case 'z':
                                        path.close();
                                        f14 = f18;
                                        path.moveTo(f14, f19);
                                        f16 = f14;
                                        f15 = f19;
                                        f17 = f19;
                                    default:
                                        i3 = 2;
                                        break;
                                }
                                int i6 = 0;
                                while (i6 < fArr3.length) {
                                    if (c2 != 'A') {
                                        if (c2 == 'C') {
                                            int i7 = i6 + 2;
                                            int i8 = i6 + 3;
                                            int i9 = i6 + 4;
                                            int i10 = i6 + 5;
                                            path.cubicTo(fArr3[i6], fArr3[i6 + 1], fArr3[i7], fArr3[i8], fArr3[i9], fArr3[i10]);
                                            f14 = fArr3[i9];
                                            f15 = fArr3[i10];
                                            f16 = fArr3[i7];
                                            f17 = fArr3[i8];
                                        } else if (c2 == 'H') {
                                            path.lineTo(fArr3[i6], f15);
                                            f14 = fArr3[i6];
                                        } else if (c2 == 'Q') {
                                            int i11 = i6 + 1;
                                            int i12 = i6 + 2;
                                            int i13 = i6 + 3;
                                            path.quadTo(fArr3[i6], fArr3[i11], fArr3[i12], fArr3[i13]);
                                            f16 = fArr3[i6];
                                            f17 = fArr3[i11];
                                            f14 = fArr3[i12];
                                            f15 = fArr3[i13];
                                        } else if (c2 == 'V') {
                                            path.lineTo(f14, fArr3[i6]);
                                            f15 = fArr3[i6];
                                        } else if (c2 != 'a') {
                                            if (c2 == 'c') {
                                                int i14 = i6 + 2;
                                                int i15 = i6 + 3;
                                                int i16 = i6 + 4;
                                                int i17 = i6 + 5;
                                                path.rCubicTo(fArr3[i6], fArr3[i6 + 1], fArr3[i14], fArr3[i15], fArr3[i16], fArr3[i17]);
                                                f16 = fArr3[i14] + f14;
                                                f17 = fArr3[i15] + f15;
                                                f14 += fArr3[i16];
                                                f = fArr3[i17];
                                            } else if (c2 == 'h') {
                                                path.rLineTo(fArr3[i6], 0.0f);
                                                f14 += fArr3[i6];
                                            } else if (c2 != 'q') {
                                                if (c2 == 'v') {
                                                    path.rLineTo(0.0f, fArr3[i6]);
                                                    f2 = fArr3[i6];
                                                } else if (c2 == 'L') {
                                                    int i18 = i6 + 1;
                                                    path.lineTo(fArr3[i6], fArr3[i18]);
                                                    f14 = fArr3[i6];
                                                    f15 = fArr3[i18];
                                                } else if (c2 == 'M') {
                                                    f14 = fArr3[i6];
                                                    f15 = fArr3[i6 + 1];
                                                    if (i6 > 0) {
                                                        path.lineTo(f14, f15);
                                                    } else {
                                                        path.moveTo(f14, f15);
                                                        f19 = f15;
                                                        f18 = f14;
                                                    }
                                                } else if (c2 == 'S') {
                                                    if (c == 'c' || c == 's' || c == 'C' || c == 'S') {
                                                        f14 = (f14 * 2.0f) - f16;
                                                        f15 = (f15 * 2.0f) - f17;
                                                    }
                                                    int i19 = i6 + 1;
                                                    int i20 = i6 + 2;
                                                    int i21 = i6 + 3;
                                                    path.cubicTo(f14, f15, fArr3[i6], fArr3[i19], fArr3[i20], fArr3[i21]);
                                                    f16 = fArr3[i6];
                                                    f17 = fArr3[i19];
                                                    f14 = fArr3[i20];
                                                    f15 = fArr3[i21];
                                                } else if (c2 == 'T') {
                                                    if (c == 'q' || c == 't' || c == 'Q' || c == 'T') {
                                                        f14 = (f14 * 2.0f) - f16;
                                                        f15 = (f15 * 2.0f) - f17;
                                                    }
                                                    int i22 = i6 + 1;
                                                    path.quadTo(f14, f15, fArr3[i6], fArr3[i22]);
                                                    float f20 = fArr3[i6];
                                                    float f21 = fArr3[i22];
                                                    f17 = f15;
                                                    f16 = f14;
                                                    f14 = f20;
                                                    f15 = f21;
                                                } else if (c2 == 'l') {
                                                    int i23 = i6 + 1;
                                                    path.rLineTo(fArr3[i6], fArr3[i23]);
                                                    f14 += fArr3[i6];
                                                    f2 = fArr3[i23];
                                                } else if (c2 == 'm') {
                                                    float f22 = fArr3[i6];
                                                    f14 += f22;
                                                    float f23 = fArr3[i6 + 1];
                                                    f15 += f23;
                                                    if (i6 > 0) {
                                                        path.rLineTo(f22, f23);
                                                    } else {
                                                        path.rMoveTo(f22, f23);
                                                        f19 = f15;
                                                        f18 = f14;
                                                    }
                                                } else if (c2 == 's') {
                                                    if (c == 'c' || c == 's' || c == 'C' || c == 'S') {
                                                        f3 = f14 - f16;
                                                        f4 = f15 - f17;
                                                    } else {
                                                        f3 = 0.0f;
                                                        f4 = 0.0f;
                                                    }
                                                    int i24 = i6 + 1;
                                                    int i25 = i6 + 2;
                                                    int i26 = i6 + 3;
                                                    path.rCubicTo(f3, f4, fArr3[i6], fArr3[i24], fArr3[i25], fArr3[i26]);
                                                    f16 = fArr3[i6] + f14;
                                                    f17 = fArr3[i24] + f15;
                                                    f14 += fArr3[i25];
                                                    f = fArr3[i26];
                                                } else if (c2 == 't') {
                                                    if (c == 'q' || c == 't' || c == 'Q' || c == 'T') {
                                                        f5 = f14 - f16;
                                                        f6 = f15 - f17;
                                                    } else {
                                                        f6 = 0.0f;
                                                        f5 = 0.0f;
                                                    }
                                                    int i27 = i6 + 1;
                                                    path.rQuadTo(f5, f6, fArr3[i6], fArr3[i27]);
                                                    f16 = f5 + f14;
                                                    f17 = f6 + f15;
                                                    f14 += fArr3[i6];
                                                    f15 += fArr3[i27];
                                                }
                                                f15 += f2;
                                            } else {
                                                int i28 = i6 + 1;
                                                int i29 = i6 + 2;
                                                int i30 = i6 + 3;
                                                path.rQuadTo(fArr3[i6], fArr3[i28], fArr3[i29], fArr3[i30]);
                                                f16 = fArr3[i6] + f14;
                                                f17 = fArr3[i28] + f15;
                                                f14 += fArr3[i29];
                                                f = fArr3[i30];
                                            }
                                            f15 += f;
                                        } else {
                                            int i31 = i6 + 5;
                                            int i32 = i6 + 6;
                                            JPO.A00(path, f14, f15, fArr3[i31] + f14, fArr3[i32] + f15, fArr3[i6], fArr3[i6 + 1], fArr3[i6 + 2], AnonymousClass001.A1N((fArr3[i6 + 3] > 0.0f ? 1 : (fArr3[i6 + 3] == 0.0f ? 0 : -1))), AnonymousClass001.A1N((fArr3[i6 + 4] > 0.0f ? 1 : (fArr3[i6 + 4] == 0.0f ? 0 : -1))));
                                            f14 += fArr3[i31];
                                            f15 += fArr3[i32];
                                        }
                                        i6 += i3;
                                        c = c2;
                                    } else {
                                        int i33 = i6 + 5;
                                        int i34 = i6 + 6;
                                        JPO.A00(path, f14, f15, fArr3[i33], fArr3[i34], fArr3[i6], fArr3[i6 + 1], fArr3[i6 + 2], AnonymousClass001.A1N((fArr3[i6 + 3] > 0.0f ? 1 : (fArr3[i6 + 3] == 0.0f ? 0 : -1))), AnonymousClass001.A1N((fArr3[i6 + 4] > 0.0f ? 1 : (fArr3[i6 + 4] == 0.0f ? 0 : -1))));
                                        f14 = fArr3[i33];
                                        f15 = fArr3[i34];
                                    }
                                    f17 = f15;
                                    f16 = f14;
                                    i6 += i3;
                                    c = c2;
                                }
                                AbstractC36436HSr.A1X(fArr2, f14, f15);
                                fArr2[2] = f16;
                                fArr2[3] = f17;
                                fArr2[4] = f18;
                                fArr2[5] = f19;
                                c = jpo.A00;
                            }
                        }
                        Path path2 = c41914Jrd.A0A;
                        path2.reset();
                        if (abstractC37618Htr instanceof C37616Htp) {
                            path2.setFillType(abstractC37618Htr.A01 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix3);
                            canvas.clipPath(path2);
                        } else {
                            C37617Htq c37617Htq = (C37617Htq) abstractC37618Htr;
                            float f24 = c37617Htq.A06;
                            if (f24 != 0.0f || c37617Htq.A04 != 1.0f) {
                                float f25 = c37617Htq.A05;
                                float f26 = (f24 + f25) % 1.0f;
                                float f27 = (c37617Htq.A04 + f25) % 1.0f;
                                PathMeasure pathMeasure = c41914Jrd.A0B;
                                if (pathMeasure == null) {
                                    pathMeasure = new PathMeasure();
                                    c41914Jrd.A0B = pathMeasure;
                                }
                                pathMeasure.setPath(path, false);
                                float length = c41914Jrd.A0B.getLength();
                                float f28 = f26 * length;
                                float f29 = f27 * length;
                                path.reset();
                                PathMeasure pathMeasure2 = c41914Jrd.A0B;
                                if (f28 > f29) {
                                    pathMeasure2.getSegment(f28, length, path, true);
                                    c41914Jrd.A0B.getSegment(0.0f, f29, path, true);
                                } else {
                                    pathMeasure2.getSegment(f28, f29, path, true);
                                }
                                path.rLineTo(0.0f, 0.0f);
                            }
                            path2.addPath(path, matrix3);
                            C40184J3y c40184J3y = c37617Htq.A09;
                            if (c40184J3y.A02 == null) {
                                boolean z = c40184J3y.A00 != 0;
                                if (z) {
                                    if (c41914Jrd.A07 == null) {
                                        Paint paintA0V = AbstractC36435HSq.A0V(1);
                                        c41914Jrd.A07 = paintA0V;
                                        AbstractC36435HSq.A1R(paintA0V);
                                    }
                                    Paint paint = c41914Jrd.A07;
                                    Shader shader = c40184J3y.A02;
                                    if (shader != null) {
                                        shader.setLocalMatrix(matrix3);
                                        paint.setShader(shader);
                                        paint.setAlpha(AbstractC36435HSq.A0A(c37617Htq.A00, 255.0f));
                                    } else {
                                        paint.setShader(null);
                                        paint.setAlpha(255);
                                        paint.setColor((c40184J3y.A00 & 16777215) | (((int) (Color.alpha(r10) * c37617Htq.A00)) << 24));
                                    }
                                    paint.setColorFilter(null);
                                    path2.setFillType(((AbstractC37618Htr) c37617Htq).A01 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(path2, paint);
                                }
                                C40184J3y c40184J3y2 = c37617Htq.A0A;
                                if (c40184J3y2.A02 != null || c40184J3y2.A00 != 0) {
                                    if (c41914Jrd.A08 == null) {
                                        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
                                        c41914Jrd.A08 = paintA0V2;
                                        AbstractC36435HSq.A1Q(paintA0V2);
                                    }
                                    Paint paint2 = c41914Jrd.A08;
                                    Paint.Join join = c37617Htq.A08;
                                    if (join != null) {
                                        paint2.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = c37617Htq.A07;
                                    if (cap != null) {
                                        paint2.setStrokeCap(cap);
                                    }
                                    paint2.setStrokeMiter(c37617Htq.A02);
                                    Shader shader2 = c40184J3y2.A02;
                                    if (shader2 != null) {
                                        shader2.setLocalMatrix(matrix3);
                                        paint2.setShader(shader2);
                                        paint2.setAlpha(AbstractC36435HSq.A0A(c37617Htq.A01, 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        paint2.setColor((c40184J3y2.A00 & 16777215) | (((int) (Color.alpha(r5) * c37617Htq.A01)) << 24));
                                    }
                                    paint2.setColorFilter(null);
                                    paint2.setStrokeWidth(c37617Htq.A03 * fMin * fAbs);
                                    canvas.drawPath(path2, paint2);
                                }
                            }
                        }
                    }
                }
            }
            i4++;
        }
    }

    public float getAlpha() {
        return this.A05 / 255.0f;
    }

    public int getRootAlpha() {
        return this.A05;
    }

    public void setAlpha(float f) {
        this.A05 = (int) (f * 255.0f);
    }

    public void setRootAlpha(int i) {
        this.A05 = i;
    }
}
