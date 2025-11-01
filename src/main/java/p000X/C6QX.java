package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.Arrays;

/* renamed from: X.6QX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QX extends AbstractC56265RzH {
    public float A00;
    public Matrix A01;
    public Paint A02;
    public Paint A03;
    public Paint A04;
    public Shader A05;
    public C58364TBq A06;
    public boolean A07;
    public Shader[] A08;
    public Path A09;

    public static Shader A00(C56268RzK c56268RzK, C7Se c7Se, C158687cO c158687cO, C58928TfB c58928TfB, float f, float f2, float f3, float f4) {
        C56268RzK c56268RzK2 = (C56268RzK) AbstractC133756Qa.A00(c7Se.A01, c56268RzK, c7Se.A02, f, f4);
        if (c56268RzK2 != null) {
            C58928TfB c58928TfB2 = (C58928TfB) AbstractC133756Qa.A00(c7Se.A08, c58928TfB, c7Se.A03, f, f4);
            C158687cO c158687cO2 = (C158687cO) AbstractC133756Qa.A00(c7Se.A07, c158687cO, c7Se.A05, f, f4);
            if (c158687cO2 != null) {
                float f5 = c158687cO2.A00 * f2;
                float f6 = c158687cO2.A01 * f3;
                C158687cO c158687cO3 = (C158687cO) AbstractC133756Qa.A00(c7Se.A06, c158687cO, c7Se.A04, f, f4);
                if (c158687cO3 != null) {
                    float f7 = c158687cO3.A00 * f2;
                    float f8 = c158687cO3.A01 * f3;
                    if (c7Se.A00 == 1) {
                        return new RadialGradient(f5, f6, Math.max((float) Math.hypot(f7 - f5, f8 - f6), 0.001f), c56268RzK2.A00(), c58928TfB2 != null ? c58928TfB2.A01 : null, Shader.TileMode.CLAMP);
                    }
                    return new LinearGradient(f5, f6, f7, f8, c56268RzK2.A00(), c58928TfB2 != null ? c58928TfB2.A01 : null, Shader.TileMode.CLAMP);
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC56265RzH
    public void A07() {
        super.A07();
        Shader[] shaderArr = this.A08;
        if (shaderArr != null) {
            Arrays.fill(shaderArr, (Object) null);
        }
        Path path = this.A09;
        if (path != null) {
            path.rewind();
        }
        this.A05 = null;
    }

    @Override // p000X.AbstractC56265RzH
    public void A08(float f) {
        Shader shaderA00;
        AbstractC56263RzF abstractC56263RzF = super.A04;
        C158697cP c158697cP = abstractC56263RzF.A0f;
        C7JD c7jd = abstractC56263RzF.A0a;
        C6QR c6qr = this.A0B;
        C6QS c6qs = c6qr.A03;
        C158697cP c158697cPA00 = c6qs.A00();
        Path path = this.A09;
        AbstractC57168Sha abstractC57168Sha = c6qr.A0E;
        float f2 = abstractC57168Sha.A00;
        float f3 = c6qr.A00;
        this.A09 = AbstractC133766Qb.A03(path, c7jd, c158697cP, c158697cPA00, f, f2, f3, f3);
        C58929TfC c58929TfC = abstractC56263RzF.A0S;
        C7JD c7jd2 = abstractC56263RzF.A0Z;
        if (c58929TfC != null || c7jd2 != null) {
            if (this.A03 == null) {
                Paint paint = new Paint(1);
                this.A03 = paint;
                paint.setStyle(Paint.Style.FILL);
                this.A03.setColorFilter(null);
            }
            float f4 = abstractC57168Sha.A00;
            C58929TfC c58929TfC2 = c6qs.A04;
            if (c58929TfC2 == null) {
                c58929TfC2 = new C58929TfC();
                c6qs.A04 = c58929TfC2;
            }
            C58929TfC c58929TfC3 = (C58929TfC) AbstractC133756Qa.A00(c58929TfC, c58929TfC2, c7jd2, f, f4);
            if (c58929TfC3 != null) {
                this.A03.setARGB((c58929TfC3.A00 * super.A01) / 255, c58929TfC3.A03, c58929TfC3.A02, c58929TfC3.A01);
            }
        }
        C7Se c7Se = abstractC56263RzF.A0V;
        if (c7Se != null) {
            if (this.A03 == null) {
                Paint paint2 = new Paint(1);
                this.A03 = paint2;
                paint2.setColorFilter(null);
            }
            if (c7Se.A05 == null && c7Se.A04 == null && c7Se.A02 == null && c7Se.A03 == null) {
                shaderA00 = this.A05;
                if (shaderA00 == null) {
                    float f5 = c6qr.A00;
                    float f6 = abstractC57168Sha.A00;
                    C56268RzK c56268RzK = c6qs.A05;
                    if (c56268RzK == null) {
                        int i = c6qs.A00;
                        c56268RzK = new C56268RzK();
                        C58929TfC[] c58929TfCArr = new C58929TfC[i];
                        c56268RzK.A01 = c58929TfCArr;
                        for (int i2 = 0; i2 < i; i2++) {
                            c58929TfCArr[i2] = new C58929TfC();
                        }
                        c56268RzK.A00 = i;
                        c6qs.A05 = c56268RzK;
                    }
                    C58928TfB c58928TfB = c6qs.A07;
                    if (c58928TfB == null) {
                        int i3 = c6qs.A03;
                        c58928TfB = new C58928TfB();
                        c58928TfB.A01 = new float[i3];
                        c58928TfB.A00 = i3;
                        c6qs.A07 = c58928TfB;
                    }
                    C158687cO c158687cO = c6qs.A06;
                    if (c158687cO == null) {
                        c158687cO = new C158687cO();
                        c6qs.A06 = c158687cO;
                    }
                    shaderA00 = A00(c56268RzK, c7Se, c158687cO, c58928TfB, f, f5, f5, f6);
                    this.A05 = shaderA00;
                }
            } else {
                Shader[] shaderArr = this.A08;
                if (shaderArr != null) {
                    float f7 = f - abstractC56263RzF.A04;
                    float f8 = abstractC57168Sha.A00;
                    int iMin = Math.min((int) (f7 * f8 * abstractC57168Sha.A01), shaderArr.length - 1);
                    if (shaderArr[iMin] == null) {
                        float f9 = c6qr.A00;
                        C56268RzK c56268RzK2 = c6qs.A05;
                        if (c56268RzK2 == null) {
                            int i4 = c6qs.A00;
                            c56268RzK2 = new C56268RzK();
                            C58929TfC[] c58929TfCArr2 = new C58929TfC[i4];
                            c56268RzK2.A01 = c58929TfCArr2;
                            for (int i5 = 0; i5 < i4; i5++) {
                                c58929TfCArr2[i5] = new C58929TfC();
                            }
                            c56268RzK2.A00 = i4;
                            c6qs.A05 = c56268RzK2;
                        }
                        C58928TfB c58928TfB2 = c6qs.A07;
                        if (c58928TfB2 == null) {
                            int i6 = c6qs.A03;
                            c58928TfB2 = new C58928TfB();
                            c58928TfB2.A01 = new float[i6];
                            c58928TfB2.A00 = i6;
                            c6qs.A07 = c58928TfB2;
                        }
                        C158687cO c158687cO2 = c6qs.A06;
                        if (c158687cO2 == null) {
                            c158687cO2 = new C158687cO();
                            c6qs.A06 = c158687cO2;
                        }
                        shaderArr[iMin] = A00(c56268RzK2, c7Se, c158687cO2, c58928TfB2, f, f9, f9, f8);
                    }
                    shaderA00 = shaderArr[iMin];
                }
            }
            if (shaderA00 != null) {
                this.A03.setAlpha(super.A01);
                this.A03.setShader(shaderA00);
            }
        }
        if (abstractC56263RzF.A0T == null && abstractC56263RzF.A0d == null && abstractC56263RzF.A09 == 0.0f && abstractC56263RzF.A0l == null) {
            return;
        }
        this.A07 = false;
        float fA00 = C6QZ.A00(abstractC56263RzF.A0l, abstractC56263RzF.A09, f, abstractC57168Sha.A00) * c6qr.A00;
        this.A00 = fA00;
        if (fA00 == 0.0f) {
            this.A07 = true;
            return;
        }
        if (this.A04 == null) {
            Paint paint3 = new Paint(1);
            this.A04 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            this.A04.setStrokeCap(Paint.Cap.values()[abstractC56263RzF.A00]);
            this.A04.setStrokeJoin(Paint.Join.values()[abstractC56263RzF.A01]);
            this.A04.setColorFilter(null);
        }
        this.A04.setStrokeWidth(this.A00);
        C58929TfC c58929TfC4 = abstractC56263RzF.A0T;
        C7JD c7jd3 = abstractC56263RzF.A0d;
        float f10 = abstractC57168Sha.A00;
        C58929TfC c58929TfC5 = c6qs.A04;
        if (c58929TfC5 == null) {
            c58929TfC5 = new C58929TfC();
            c6qs.A04 = c58929TfC5;
        }
        C58929TfC c58929TfC6 = (C58929TfC) AbstractC133756Qa.A00(c58929TfC4, c58929TfC5, c7jd3, f, f10);
        if (c58929TfC6 != null) {
            this.A04.setARGB((c58929TfC6.A00 * super.A01) / 255, c58929TfC6.A03, c58929TfC6.A02, c58929TfC6.A01);
        }
        float fA002 = C6QZ.A00(abstractC56263RzF.A0i, abstractC56263RzF.A05, f, abstractC57168Sha.A00) * c6qr.A00;
        if (fA002 >= 0.0f) {
            this.A04.setStrokeMiter(fA002);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019 A[PHI: r1
      0x0019: PHI (r1v3 android.graphics.Paint) = (r1v1 android.graphics.Paint), (r1v4 android.graphics.Paint) binds: [B:28:0x003d, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC56265RzH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Canvas canvas) {
        Paint paint;
        Matrix matrix;
        Paint paint2;
        Path path = this.A09;
        if (path != null) {
            if (super.A04.A03 == 0) {
                Paint paint3 = this.A03;
                if (paint3 != null) {
                    canvas.drawPath(path, paint3);
                }
                paint = this.A04;
                if (paint != null && !this.A07) {
                    canvas.drawPath(this.A09, paint);
                }
            } else {
                Paint paint4 = this.A04;
                if (paint4 != null && !this.A07) {
                    canvas.drawPath(path, paint4);
                }
                paint = this.A03;
                if (paint != null) {
                }
            }
            C58364TBq c58364TBq = this.A06;
            if (c58364TBq == null || (matrix = this.A01) == null || (paint2 = this.A02) == null) {
                return;
            }
            canvas.drawBitmap(c58364TBq.A00, matrix, paint2);
        }
    }

    @Override // p000X.AbstractC56265RzH
    public void A0C(RectF rectF) {
        Path path = this.A09;
        if (path != null) {
            path.computeBounds(rectF, false);
            float f = rectF.left;
            float f2 = this.A00 / 2.0f;
            rectF.set((f - f2) - 1.0f, (rectF.top - f2) - 1.0f, rectF.right + f2 + 1.0f, rectF.bottom + f2 + 1.0f);
        }
    }
}
