package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.util.Arrays;

/* renamed from: X.HiY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37101HiY extends Drawable {
    public Path A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final Bitmap A04;
    public final Bitmap A05;
    public final RectF A06;
    public final Integer A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final Paint[] A0D;
    public final Paint[] A0E;
    public final Path[] A0F;
    public final float A0G;
    public final Paint A0H;
    public final Paint A0I;
    public final RectF A0J;
    public final boolean A0K;
    public static final int[] A0M = {-15173646, -14298266, -668109, -37796, -6278145, -15173646};
    public static final float[] A0L = {0.0f, 0.317f, 0.453f, 0.542f, 0.85f, 1.0f};

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C37101HiY(Context context, InterfaceC44388Kvr interfaceC44388Kvr, Integer num, int i, int i2) {
        boolean z;
        Bitmap bitmapCreateBitmap;
        int i3;
        boolean z2;
        float fA00 = AbstractC36836He5.A00(context, 12.0f);
        float fA002 = AbstractC36836He5.A00(context, 4.0f);
        if (A02(num)) {
            z = Build.VERSION.SDK_INT < 29;
        }
        Bitmap bitmap = null;
        if (z) {
            int i4 = (int) (fA00 + fA002);
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(1, i4, config);
                bitmapCreateBitmap = Bitmap.createBitmap(1, i4, config);
                bitmap = bitmapCreateBitmap2;
            } catch (Throwable unused) {
                num = C0RG.A01;
            }
        } else {
            bitmapCreateBitmap = bitmap;
        }
        this.A05 = bitmap;
        this.A04 = bitmapCreateBitmap;
        this.A07 = num;
        this.A01 = Math.max(0.0f, AbstractC36836He5.A00(context, 4.0f));
        this.A02 = Math.max(0.0f, AbstractC36836He5.A00(context, 12.0f));
        switch (num.intValue()) {
            case 0:
            case 1:
                i3 = 0;
                break;
            default:
                i3 = 5;
                break;
        }
        this.A0G = Math.max(0.0f, AbstractC36836He5.A00(context, i3));
        boolean zBWL = interfaceC44388Kvr.BWL();
        this.A0C = zBWL;
        int i5 = zBWL ? -14931149 : -13350828;
        this.A03 = i5;
        boolean zA1P = AnonymousClass001.A1P(i2 & 1, 1);
        this.A0B = zA1P;
        boolean zA1P2 = AnonymousClass001.A1P(i2 & 2, 2);
        this.A09 = zA1P2;
        boolean zA1P3 = AnonymousClass001.A1P(i2 & 4, 4);
        this.A0A = zA1P3;
        boolean zA1P4 = AnonymousClass001.A1P(i2 & 8, 8);
        this.A08 = zA1P4;
        int i6 = 0;
        if (zA1P && zA1P2 && zA1P3) {
            z2 = true;
            if (!zA1P4) {
            }
        } else {
            z2 = false;
        }
        this.A0K = z2;
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A0I = paintA0U;
        Paint.Style style = Paint.Style.FILL;
        paintA0U.setStyle(style);
        paintA0U.setColor(i);
        paintA0U.setAntiAlias(true);
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        this.A0H = paintA0U2;
        paintA0U2.setStyle(style);
        paintA0U2.setColor(i5);
        paintA0U2.setAlpha(AbstractC36435HSq.A0A(A00(num, zBWL) * 0.3f, 255.0f));
        paintA0U2.setAntiAlias(true);
        int i7 = A02(num) ? 4 : 1;
        this.A0F = new Path[i7];
        this.A06 = AbstractC36435HSq.A0a();
        this.A0J = AbstractC36435HSq.A0a();
        this.A0D = new Paint[i7];
        this.A0E = new Paint[i7];
        do {
            this.A0F[i6] = AbstractC36435HSq.A0W();
            Paint[] paintArr = this.A0D;
            Paint paintA0V = AbstractC36435HSq.A0V(4);
            paintA0V.setStyle(style);
            paintArr[i6] = paintA0V;
            this.A0D[i6].setAntiAlias(true);
            Paint[] paintArr2 = this.A0E;
            Paint paintA0V2 = AbstractC36435HSq.A0V(4);
            paintA0V2.setStyle(style);
            paintArr2[i6] = paintA0V2;
            i6++;
        } while (i6 < i7);
    }

    public static float A00(Integer num, boolean z) {
        int iIntValue = num.intValue();
        if (!z) {
            switch (iIntValue) {
                case 1:
                case 3:
                    return 0.05f;
                case 2:
                    return 0.2f;
                default:
                    return 0.1f;
            }
        }
        switch (iIntValue) {
            case 1:
                return 0.2f;
            case 2:
                return 1.0f;
            case 3:
                return 0.6f;
            default:
                return 0.1f;
        }
    }

    public static void A01(int[] iArr) {
        int iA00 = AbstractC36835He4.A00(-14931149, 0.2f);
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            int iAlpha = Color.alpha(i2);
            int iAlpha2 = Color.alpha(iA00);
            int i3 = (255 - iAlpha2) * iAlpha;
            int i4 = i3 + iAlpha2;
            iArr[i] = Color.argb(Math.min(255, i4), ((Color.red(i2) * i3) + (Color.red(iA00) * iAlpha2)) / i4, ((Color.green(i2) * i3) + (Color.green(iA00) * iAlpha2)) / i4, ((i3 * Color.blue(i2)) + (Color.blue(iA00) * iAlpha2)) / i4);
        }
    }

    public static boolean A02(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 2:
            case 3:
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0125, code lost:
    
        if (r19.A09 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0222, code lost:
    
        if (r19.A09 != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0220  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        Paint paint;
        int iSave;
        float f;
        float f2;
        float fHeight;
        float f3;
        RectF rectF;
        if (A02(this.A07)) {
            boolean z = this.A0B;
            boolean z2 = this.A08;
            boolean[] zArr = {z, z2};
            int i = 0;
            int i2 = 0;
            do {
                if (zArr[i]) {
                    i2++;
                }
                i++;
            } while (i < 2);
            if (z) {
                int iSave2 = canvas.save();
                RectF rectF2 = this.A06;
                float f4 = rectF2.left;
                float f5 = this.A01;
                canvas.translate(f4 + f5, rectF2.top + f5);
                canvas.drawPath(this.A0F[0], this.A0D[0]);
                float f6 = -f5;
                canvas.drawRect(0.0f, f6 - this.A02, rectF2.width() - (f5 * 2.0f), f6, this.A0E[0]);
                canvas.restoreToCount(iSave2);
            } else {
                if (this.A0A) {
                }
                if (!z2) {
                    int iSave3 = canvas.save();
                    RectF rectF3 = this.A06;
                    float f7 = rectF3.right;
                    float f8 = this.A01;
                    canvas.translate(f7 - f8, rectF3.bottom - f8);
                    canvas.drawPath(this.A0F[2], this.A0D[2]);
                    canvas.drawRect((-rectF3.width()) + (2.0f * f8), 0.0f, 0.0f, f8 + this.A02, this.A0E[2]);
                    canvas.restoreToCount(iSave3);
                }
                iSave = canvas.save();
                RectF rectF4 = this.A06;
                float f9 = rectF4.left;
                float f10 = this.A01;
                canvas.translate(f9 + f10, rectF4.bottom - ((AnonymousClass001.A1N(z2 ? 1 : 0) ? 1.0f : 0.0f) * f10));
                if (z2) {
                    canvas.drawPath(this.A0F[3], this.A0D[3]);
                }
                if (this.A09) {
                    f3 = (-f10) - this.A02;
                    f = (-rectF4.height()) + (i2 * f10);
                    paint = this.A0E[3];
                    f2 = 0.0f;
                    fHeight = 0.0f;
                    canvas.drawRect(f3, f2, fHeight, f, paint);
                }
                canvas.restoreToCount(iSave);
            }
            int iSave4 = canvas.save();
            RectF rectF5 = this.A06;
            float f11 = rectF5.right;
            float f12 = this.A01;
            canvas.translate(f11 - f12, rectF5.top + ((AnonymousClass001.A1N(z ? 1 : 0) ? 1.0f : 0.0f) * f12));
            if (z) {
                canvas.drawPath(this.A0F[1], this.A0D[1]);
            }
            if (this.A0A) {
                canvas.drawRect(0.0f, 0.0f, f12 + this.A02, rectF5.height() - (i2 * f12), this.A0E[1]);
            }
            canvas.restoreToCount(iSave4);
            if (!z2) {
            }
            iSave = canvas.save();
            RectF rectF42 = this.A06;
            float f92 = rectF42.left;
            float f102 = this.A01;
            canvas.translate(f92 + f102, rectF42.bottom - ((AnonymousClass001.A1N(z2 ? 1 : 0) ? 1.0f : 0.0f) * f102));
            if (z2) {
            }
            if (this.A09) {
            }
            canvas.restoreToCount(iSave);
        } else {
            Path path = this.A0F[0];
            Paint paint2 = this.A0D[0];
            paint = this.A0E[0];
            boolean z3 = this.A0B;
            boolean z4 = this.A08;
            boolean[] zArr2 = {z3, z4};
            int i3 = 0;
            int i4 = 0;
            do {
                if (zArr2[i3]) {
                    i4++;
                }
                i3++;
            } while (i3 < 2);
            if (z3) {
                int iSave5 = canvas.save();
                RectF rectF6 = this.A06;
                float f13 = rectF6.left;
                float f14 = this.A01;
                canvas.translate(f13 + f14, rectF6.top + f14);
                canvas.drawPath(path, paint2);
                float f15 = -f14;
                canvas.drawRect(0.0f, f15 - this.A02, rectF6.width() - (f14 * 2.0f), f15, paint);
                canvas.restoreToCount(iSave5);
            } else {
                if (this.A0A) {
                }
                if (!z4) {
                    int iSave6 = canvas.save();
                    RectF rectF7 = this.A06;
                    float f16 = rectF7.right;
                    float f17 = this.A01;
                    canvas.translate(f16 - f17, rectF7.bottom - f17);
                    canvas.rotate(180.0f);
                    canvas.drawPath(path, paint2);
                    float f18 = -f17;
                    canvas.drawRect(0.0f, f18 - this.A02, rectF7.width() - (2.0f * f17), f18, paint);
                    canvas.restoreToCount(iSave6);
                }
                iSave = canvas.save();
                RectF rectF8 = this.A06;
                float f19 = rectF8.left;
                float f20 = this.A01;
                canvas.translate(f19 + f20, rectF8.bottom - ((AnonymousClass001.A1N(z4 ? 1 : 0) ? 1.0f : 0.0f) * f20));
                canvas.rotate(270.0f);
                if (z4) {
                    canvas.drawPath(path, paint2);
                }
                if (this.A09) {
                    f = -f20;
                    f2 = f - this.A02;
                    fHeight = rectF8.height() - (i4 * f20);
                    f3 = 0.0f;
                    canvas.drawRect(f3, f2, fHeight, f, paint);
                }
                canvas.restoreToCount(iSave);
            }
            int iSave7 = canvas.save();
            RectF rectF9 = this.A06;
            float f21 = rectF9.right;
            float f22 = this.A01;
            canvas.translate(f21 - f22, rectF9.top + ((AnonymousClass001.A1N(z3 ? 1 : 0) ? 1.0f : 0.0f) * f22));
            canvas.rotate(90.0f);
            if (z3) {
                canvas.drawPath(path, paint2);
            }
            if (this.A0A) {
                float f23 = -f22;
                canvas.drawRect(0.0f, f23 - this.A02, rectF9.height() - (i4 * f22), f23, paint);
            }
            canvas.restoreToCount(iSave7);
            if (!z4) {
            }
            iSave = canvas.save();
            RectF rectF82 = this.A06;
            float f192 = rectF82.left;
            float f202 = this.A01;
            canvas.translate(f192 + f202, rectF82.bottom - ((AnonymousClass001.A1N(z4 ? 1 : 0) ? 1.0f : 0.0f) * f202));
            canvas.rotate(270.0f);
            if (z4) {
            }
            if (this.A09) {
            }
            canvas.restoreToCount(iSave);
        }
        Path path2 = this.A00;
        if (path2 != null) {
            canvas.drawPath(path2, this.A0I);
            return;
        }
        float f24 = this.A01;
        if (f24 <= 0.0f) {
            canvas.drawRect(this.A06, this.A0I);
            return;
        }
        if (this.A0G <= 0.0f || !this.A0K) {
            rectF = this.A06;
        } else {
            canvas.drawRoundRect(this.A06, f24, f24, this.A0H);
            rectF = this.A0J;
        }
        canvas.drawRoundRect(rectF, f24, f24, this.A0I);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        float f;
        float f2 = this.A09 ? this.A02 : 0.0f;
        float f3 = this.A0A ? this.A02 : 0.0f;
        boolean z = this.A0B;
        if (z) {
            f = this.A02 + (this.A0K ? 0.0f : this.A01);
        } else {
            f = 0.0f;
        }
        if (this.A08) {
            f = (this.A0K ? 0.0f : this.A01) + this.A02;
            if (z) {
                float f4 = this.A0G;
                f -= f4;
                f += f4;
            }
        }
        rect.set((int) f2, (int) f, (int) f3, (int) f);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ca  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBoundsChange(Rect rect) {
        int[] iArr;
        float[] fArr;
        LinearGradient linearGradient;
        boolean z;
        Shader linearGradient2;
        Bitmap bitmap;
        boolean z2;
        float f;
        Canvas canvas;
        float f2;
        float f3;
        super.onBoundsChange(rect);
        RectF rectF = this.A06;
        float f4 = rect.left;
        float f5 = this.A02;
        float f6 = f4 + f5;
        boolean z3 = this.A0B;
        float f7 = rect.top;
        if (z3) {
            f7 += f5;
        }
        float f8 = rect.right - f5;
        boolean z4 = this.A08;
        float f9 = rect.bottom;
        if (z4) {
            f9 -= f5;
        }
        rectF.set(f6, f7, f8, f9);
        RectF rectF2 = this.A0J;
        float f10 = rect.left + f5;
        float f11 = rect.top;
        if (z3) {
            f11 = (f11 + f5) - this.A0G;
        }
        float f12 = rect.right - f5;
        float f13 = rect.bottom;
        if (z4) {
            f13 = (f13 - f5) - this.A0G;
        }
        rectF2.set(f10, f11, f12, f13);
        if (this.A09 && z3 && this.A0A && z4) {
            this.A00 = null;
        } else {
            Path pathA0W = this.A00;
            if (pathA0W == null) {
                pathA0W = AbstractC36435HSq.A0W();
                this.A00 = pathA0W;
            }
            pathA0W.reset();
            float f14 = z3 ? this.A01 : 0.0f;
            float f15 = z4 ? this.A01 : 0.0f;
            float[] fArrA1a = AbstractC36436HSr.A1a(f14, 8);
            AbstractC22360AkL.A1U(fArrA1a, f14);
            AbstractC165637oT.A1U(fArrA1a, f15);
            this.A00.addRoundRect(rectF, fArrA1a, Path.Direction.CW);
            this.A00.close();
        }
        float f16 = this.A01;
        float f17 = -f16;
        RectF rectF3 = new RectF(f17, f17, f16, f16);
        RectF rectF4 = new RectF(rectF3);
        float f18 = -f5;
        rectF4.inset(f18, f18);
        Integer num = this.A07;
        boolean z5 = this.A0C;
        float fA00 = A00(num, z5);
        int[] iArrCopyOf = Arrays.copyOf(A0M, 6);
        int[] iArr2 = {-15173646, -15173646, -15173646};
        if (z5 && A02(num)) {
            A01(iArr2);
            A01(iArrCopyOf);
        }
        float f19 = fA00 * 0.3f;
        float f20 = fA00 * 0.1f;
        int[] iArr3 = {AbstractC36835He4.A00(iArr2[0], f19), AbstractC36835He4.A00(iArr2[1], f20), AbstractC36835He4.A00(iArr2[2], 0.0f)};
        boolean zA02 = A02(num);
        int i = this.A03;
        if (zA02) {
            iArr = new int[]{AbstractC36835He4.A00(i, f19), AbstractC36835He4.A00(i, f20), AbstractC36835He4.A00(i, 0.0f)};
            float[] fArr2 = new float[3];
            fArr = fArr2;
            // fill-array-data instruction
            fArr2[0] = 0.0f;
            fArr2[1] = 0.5f;
            fArr2[2] = 1.0f;
            linearGradient = new LinearGradient(0.0f, 0.0f, AbstractC22355AkG.A01(this) - ((f5 + f16) * 2.0f), 0.0f, iArrCopyOf, A0L, Shader.TileMode.REPEAT);
        } else {
            iArr = new int[]{AbstractC36835He4.A00(i, fA00 * 0.5f), AbstractC36835He4.A00(i, f19), AbstractC36835He4.A00(i, f20), AbstractC36835He4.A00(i, 0.0f)};
            float[] fArr3 = new float[4];
            fArr = fArr3;
            // fill-array-data instruction
            fArr3[0] = 0.0f;
            fArr3[1] = 0.25f;
            fArr3[2] = 0.75f;
            fArr3[3] = 1.0f;
            linearGradient = null;
        }
        float f21 = f16 + f5;
        int[] iArr4 = iArr;
        if (zA02) {
            iArr4 = iArr3;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, f21, iArr4, fArr, tileMode);
        if (A02(num)) {
            z = Build.VERSION.SDK_INT < 29;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            Path[] pathArr = this.A0F;
            if (i2 >= pathArr.length) {
                return;
            }
            Path path = pathArr[i2];
            path.reset();
            path.setFillType(Path.FillType.EVEN_ODD);
            this.A0D[i2].setShader(radialGradient);
            if (i3 == 90) {
                path.moveTo(0.0f, f17);
                path.rLineTo(0.0f, f18);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, f21, 0.0f, iArr3, fArr, tileMode);
            } else if (i3 == 180) {
                path.moveTo(f16, 0.0f);
                path.rLineTo(f5, 0.0f);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, f21, iArr, fArr, tileMode);
                if (zA02 && z && (bitmap = this.A04) != null) {
                    z2 = false;
                    bitmap.eraseColor(0);
                    Paint paintA0U = AbstractC36435HSq.A0U();
                    AbstractC36435HSq.A1R(paintA0U);
                    paintA0U.setDither(true);
                    paintA0U.setShader(linearGradient2);
                    Canvas canvasA0S = AbstractC36435HSq.A0S(bitmap);
                    if (z2) {
                    }
                    canvas.drawRect(0.0f, f2, f, f3, paintA0U);
                    Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
                    linearGradient2 = new BitmapShader(bitmap, tileMode2, tileMode2);
                }
            } else if (i3 != 270) {
                path.moveTo(f17, 0.0f);
                path.rLineTo(f18, 0.0f);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, f18 - f16, iArr, fArr, tileMode);
                if (zA02 && z && (bitmap = this.A05) != null) {
                    bitmap.eraseColor(0);
                    z2 = true;
                    Paint paintA0U2 = AbstractC36435HSq.A0U();
                    AbstractC36435HSq.A1R(paintA0U2);
                    paintA0U2.setDither(true);
                    paintA0U2.setShader(linearGradient2);
                    Canvas canvasA0S2 = AbstractC36435HSq.A0S(bitmap);
                    if (z2) {
                        f = 1.0f;
                        canvas = canvasA0S2;
                        f2 = 0.0f;
                        f3 = f21;
                    } else {
                        canvasA0S2.translate(0.0f, f21);
                        f = 1.0f;
                        canvas = canvasA0S2;
                        f2 = -f21;
                        f3 = 0.0f;
                    }
                    canvas.drawRect(0.0f, f2, f, f3, paintA0U2);
                    Shader.TileMode tileMode22 = Shader.TileMode.REPEAT;
                    linearGradient2 = new BitmapShader(bitmap, tileMode22, tileMode22);
                }
            } else {
                path.moveTo(0.0f, f16);
                path.rLineTo(0.0f, f5);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, f18 - f16, 0.0f, iArr3, fArr, tileMode);
            }
            float f22 = i3;
            path.arcTo(rectF4, f22 + 180.0f, 90.0f, false);
            path.arcTo(rectF3, f22 + 270.0f, -90.0f, false);
            path.close();
            if (zA02 && linearGradient != null && (i3 == 180 || i3 == 0)) {
                linearGradient2 = new ComposeShader(linearGradient2, linearGradient, PorterDuff.Mode.SRC_IN);
            }
            this.A0E[i2].setShader(linearGradient2);
            i3 += 90;
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        for (Paint paint : this.A0D) {
            paint.setAlpha(i);
        }
        for (Paint paint2 : this.A0E) {
            paint2.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        for (Paint paint : this.A0D) {
            paint.setColorFilter(colorFilter);
        }
        for (Paint paint2 : this.A0E) {
            paint2.setColorFilter(colorFilter);
        }
    }
}
