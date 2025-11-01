package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import java.util.BitSet;

/* renamed from: X.5wF */
/* loaded from: classes4.dex */
public class C125895wF extends Drawable implements InterfaceC44364KvS {
    public static final Paint A0M = new Paint(1);
    public C125905wG A00;
    public C5Z5 A01;
    public boolean A02;
    public boolean A03;
    public PorterDuffColorFilter A04;
    public PorterDuffColorFilter A05;
    public final Paint A06;
    public final Paint A07;
    public final Path A08;
    public final Path A09;
    public final RectF A0A;
    public final RectF A0B;
    public final RectF A0C;
    public final InterfaceC161637hR A0D;
    public final C125955wL A0E;
    public final BitSet A0F;
    public final AbstractC125925wI[] A0G;
    public final AbstractC125925wI[] A0H;
    public final Matrix A0I;
    public final Region A0J;
    public final Region A0K;
    public final C125935wJ A0L;

    public C125895wF(C125905wG c125905wG) {
        this.A0G = new AbstractC125925wI[4];
        this.A0H = new AbstractC125925wI[4];
        this.A0F = new BitSet(8);
        this.A0I = new Matrix();
        this.A08 = new Path();
        this.A09 = new Path();
        this.A0C = new RectF();
        this.A0A = new RectF();
        this.A0K = new Region();
        this.A0J = new Region();
        Paint paint = new Paint(1);
        this.A06 = paint;
        Paint paint2 = new Paint(1);
        this.A07 = paint2;
        this.A0L = new C125935wJ();
        this.A0E = Looper.getMainLooper().getThread() == Thread.currentThread() ? AbstractC125945wK.A00 : new C125955wL();
        this.A0B = new RectF();
        this.A03 = true;
        this.A00 = c125905wG;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = A0M;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        A05();
        A06(getState());
        this.A0D = new C125975wN(this);
    }

    private float A00() {
        Paint.Style style = this.A00.A0G;
        if (style != Paint.Style.FILL_AND_STROKE && style != Paint.Style.STROKE) {
            return 0.0f;
        }
        Paint paint = this.A07;
        if (paint.getStrokeWidth() > 0.0f) {
            return paint.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private void A01(Canvas canvas) {
        if (this.A0F.cardinality() > 0) {
            Log.w("MaterialShapeDrawable", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.A00.A08 != 0) {
            canvas.drawPath(this.A08, this.A0L.A06);
        }
        int i = 0;
        do {
            AbstractC125925wI abstractC125925wI = this.A0G[i];
            C125935wJ c125935wJ = this.A0L;
            int i2 = this.A00.A09;
            Matrix matrix = AbstractC125925wI.A00;
            abstractC125925wI.A00(canvas, matrix, c125935wJ, i2);
            this.A0H[i].A00(canvas, matrix, c125935wJ, this.A00.A09);
            i++;
        } while (i < 4);
        if (this.A03) {
            double d = this.A00.A08;
            double radians = Math.toRadians(r1.A0A);
            int iSin = (int) (d * Math.sin(radians));
            int iCos = (int) (d * Math.cos(radians));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(this.A08, A0M);
            canvas.translate(iSin, iCos);
        }
    }

    public static void A02(Canvas canvas, Paint paint, Path path, RectF rectF, C125895wF c125895wF, C5Z5 c5z5) {
        if (!c5z5.A04(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fAgi = c5z5.A03.Agi(rectF) * c125895wF.A00.A01;
            canvas.drawRoundRect(rectF, fAgi, fAgi, paint);
        }
    }

    private void A03(Path path, RectF rectF) {
        C125955wL c125955wL = this.A0E;
        C125905wG c125905wG = this.A00;
        c125955wL.A01(path, rectF, c125905wG.A0K, this.A0D, c125905wG.A01);
        if (this.A00.A03 != 1.0f) {
            Matrix matrix = this.A0I;
            matrix.reset();
            float f = this.A00.A03;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.A0B, true);
    }

    public static void A04(C125895wF c125895wF) {
        C125905wG c125905wG = c125895wF.A00;
        float f = c125905wG.A00 + c125905wG.A05;
        c125905wG.A09 = (int) Math.ceil(0.75f * f);
        c125905wG.A08 = (int) Math.ceil(f * 0.25f);
        c125895wF.A05();
        super.invalidateSelf();
    }

    private boolean A05() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.A05;
        PorterDuffColorFilter porterDuffColorFilter3 = this.A04;
        C125905wG c125905wG = this.A00;
        ColorStateList colorStateList = c125905wG.A0E;
        PorterDuff.Mode mode = c125905wG.A0H;
        Paint paint = this.A06;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iA07 = A07(color);
            porterDuffColorFilter = iA07 != color ? new PorterDuffColorFilter(iA07, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(A07(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.A05 = porterDuffColorFilter;
        C125905wG c125905wG2 = this.A00;
        ColorStateList colorStateList2 = c125905wG2.A0D;
        PorterDuff.Mode mode2 = c125905wG2.A0H;
        this.A04 = (colorStateList2 == null || mode2 == null) ? null : new PorterDuffColorFilter(colorStateList2.getColorForState(getState(), 0), mode2);
        C125905wG c125905wG3 = this.A00;
        if (c125905wG3.A0L) {
            C125935wJ c125935wJ = this.A0L;
            int colorForState = c125905wG3.A0E.getColorForState(getState(), 0);
            int iA06 = AbstractC43351vP.A06(colorForState, 68);
            c125935wJ.A02 = iA06;
            c125935wJ.A01 = AbstractC43351vP.A06(colorForState, 20);
            c125935wJ.A00 = colorForState & 16777215;
            c125935wJ.A06.setColor(iA06);
        }
        return (C0FU.A00(porterDuffColorFilter2, this.A05) && C0FU.A00(porterDuffColorFilter3, this.A04)) ? false : true;
    }

    private boolean A06(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.A00.A0B == null || color2 == (colorForState2 = this.A00.A0B.getColorForState(iArr, (color2 = (paint2 = this.A06).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.A00.A0C == null || color == (colorForState = this.A00.A0C.getColorForState(iArr, (color = (paint = this.A07).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    private int A07(int i) {
        C125905wG c125905wG = this.A00;
        float f = c125905wG.A00 + c125905wG.A05 + c125905wG.A02;
        C125915wH c125915wH = c125905wG.A0J;
        if (c125915wH == null || !c125915wH.A03 || AbstractC43351vP.A06(i, 255) != c125915wH.A01) {
            return i;
        }
        float fMin = 0.0f;
        if (c125915wH.A00 > 0.0f && f > 0.0f) {
            fMin = Math.min(((((float) Math.log1p(f / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return AbstractC43351vP.A06(AbstractC135836Yl.A00(fMin, AbstractC43351vP.A06(i, 255), c125915wH.A02), Color.alpha(i));
    }

    public void A08(float f) {
        C125905wG c125905wG = this.A00;
        if (c125905wG.A00 != f) {
            c125905wG.A00 = f;
            A04(this);
        }
    }

    public void A09(Context context) {
        this.A00.A0J = new C125915wH(context);
        A04(this);
    }

    public void A0A(ColorStateList colorStateList) {
        C125905wG c125905wG = this.A00;
        if (c125905wG.A0B != colorStateList) {
            c125905wG.A0B = colorStateList;
            onStateChange(getState());
        }
    }

    public void A0B(ColorStateList colorStateList) {
        C125905wG c125905wG = this.A00;
        if (c125905wG.A0C != colorStateList) {
            c125905wG.A0C = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p000X.InterfaceC44364KvS
    public void D4a(C5Z5 c5z5) {
        this.A00.A0K = c5z5;
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        Paint paint = this.A06;
        paint.setColorFilter(this.A05);
        int alpha = paint.getAlpha();
        int i = this.A00.A06;
        paint.setAlpha((alpha * (i + (i >>> 7))) >>> 8);
        Paint paint2 = this.A07;
        paint2.setColorFilter(this.A04);
        paint2.setStrokeWidth(this.A00.A04);
        int alpha2 = paint2.getAlpha();
        int i2 = this.A00.A06;
        paint2.setAlpha((alpha2 * (i2 + (i2 >>> 7))) >>> 8);
        if (this.A02) {
            float f = -A00();
            C125905wG c125905wG = this.A00;
            C5Z5 c5z5 = c125905wG.A0K;
            C5Z7 c5z7 = new C5Z7(c5z5);
            InterfaceC163307kE c126005wQ = c5z5.A02;
            if (!(c126005wQ instanceof C125995wP)) {
                c126005wQ = new InterfaceC163307kE(c126005wQ, f) { // from class: X.5wQ
                    public final float A00;
                    public final InterfaceC163307kE A01;

                    public C126005wQ(InterfaceC163307kE c126005wQ2, float f2) {
                        if (c126005wQ2 instanceof C126005wQ) {
                            throw AnonymousClass001.A0R("adjustment");
                        }
                        this.A01 = c126005wQ2;
                        this.A00 = f2;
                    }

                    @Override // p000X.InterfaceC163307kE
                    public float Agi(RectF rectF) {
                        return Math.max(0.0f, this.A01.Agi(rectF) + this.A00);
                    }

                    public boolean equals(Object obj) {
                        if (this != obj) {
                            if (obj instanceof C126005wQ) {
                                C126005wQ c126005wQ2 = (C126005wQ) obj;
                                if (!this.A01.equals(c126005wQ2.A01) || this.A00 != c126005wQ2.A00) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }

                    public int hashCode() {
                        return AbstractC93744aC.A03(this.A01, Float.valueOf(this.A00));
                    }
                };
            }
            c5z7.A02 = c126005wQ2;
            InterfaceC163307kE c126005wQ2 = c5z5.A03;
            if (!(c126005wQ2 instanceof C125995wP)) {
                c126005wQ2 = new InterfaceC163307kE(c126005wQ2, f2) { // from class: X.5wQ
                    public final float A00;
                    public final InterfaceC163307kE A01;

                    public C126005wQ(InterfaceC163307kE c126005wQ22, float f2) {
                        if (c126005wQ22 instanceof C126005wQ) {
                            throw AnonymousClass001.A0R("adjustment");
                        }
                        this.A01 = c126005wQ22;
                        this.A00 = f2;
                    }

                    @Override // p000X.InterfaceC163307kE
                    public float Agi(RectF rectF) {
                        return Math.max(0.0f, this.A01.Agi(rectF) + this.A00);
                    }

                    public boolean equals(Object obj) {
                        if (this != obj) {
                            if (obj instanceof C126005wQ) {
                                C126005wQ c126005wQ22 = (C126005wQ) obj;
                                if (!this.A01.equals(c126005wQ22.A01) || this.A00 != c126005wQ22.A00) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }

                    public int hashCode() {
                        return AbstractC93744aC.A03(this.A01, Float.valueOf(this.A00));
                    }
                };
            }
            c5z7.A03 = c126005wQ22;
            InterfaceC163307kE c126005wQ3 = c5z5.A00;
            if (!(c126005wQ3 instanceof C125995wP)) {
                c126005wQ3 = new InterfaceC163307kE(c126005wQ3, f2) { // from class: X.5wQ
                    public final float A00;
                    public final InterfaceC163307kE A01;

                    public C126005wQ(InterfaceC163307kE c126005wQ32, float f2) {
                        if (c126005wQ32 instanceof C126005wQ) {
                            throw AnonymousClass001.A0R("adjustment");
                        }
                        this.A01 = c126005wQ32;
                        this.A00 = f2;
                    }

                    @Override // p000X.InterfaceC163307kE
                    public float Agi(RectF rectF) {
                        return Math.max(0.0f, this.A01.Agi(rectF) + this.A00);
                    }

                    public boolean equals(Object obj) {
                        if (this != obj) {
                            if (obj instanceof C126005wQ) {
                                C126005wQ c126005wQ22 = (C126005wQ) obj;
                                if (!this.A01.equals(c126005wQ22.A01) || this.A00 != c126005wQ22.A00) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }

                    public int hashCode() {
                        return AbstractC93744aC.A03(this.A01, Float.valueOf(this.A00));
                    }
                };
            }
            c5z7.A00 = c126005wQ32;
            InterfaceC163307kE c126005wQ4 = c5z5.A01;
            if (!(c126005wQ4 instanceof C125995wP)) {
                c126005wQ4 = new InterfaceC163307kE(c126005wQ4, f2) { // from class: X.5wQ
                    public final float A00;
                    public final InterfaceC163307kE A01;

                    public C126005wQ(InterfaceC163307kE c126005wQ42, float f2) {
                        if (c126005wQ42 instanceof C126005wQ) {
                            throw AnonymousClass001.A0R("adjustment");
                        }
                        this.A01 = c126005wQ42;
                        this.A00 = f2;
                    }

                    @Override // p000X.InterfaceC163307kE
                    public float Agi(RectF rectF) {
                        return Math.max(0.0f, this.A01.Agi(rectF) + this.A00);
                    }

                    public boolean equals(Object obj) {
                        if (this != obj) {
                            if (obj instanceof C126005wQ) {
                                C126005wQ c126005wQ22 = (C126005wQ) obj;
                                if (!this.A01.equals(c126005wQ22.A01) || this.A00 != c126005wQ22.A00) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }

                    public int hashCode() {
                        return AbstractC93744aC.A03(this.A01, Float.valueOf(this.A00));
                    }
                };
            }
            c5z7.A01 = c126005wQ42;
            C5Z5 c5z52 = new C5Z5(c5z7);
            this.A01 = c5z52;
            C125955wL c125955wL = this.A0E;
            float f2 = c125905wG.A01;
            RectF rectF = this.A0A;
            RectF rectF2 = this.A0C;
            rectF2.set(getBounds());
            rectF.set(rectF2);
            float fA00 = A00();
            rectF.inset(fA00, fA00);
            c125955wL.A01(this.A09, rectF, c5z52, null, f2);
            rectF2.set(getBounds());
            A03(this.A08, rectF2);
            this.A02 = false;
        }
        C125905wG c125905wG2 = this.A00;
        int i3 = c125905wG2.A07;
        if (i3 != 1 && c125905wG2.A09 > 0) {
            if (i3 != 2) {
                C5Z5 c5z53 = c125905wG2.A0K;
                RectF rectF3 = this.A0C;
                rectF3.set(getBounds());
                if (!c5z53.A04(rectF3) && !this.A08.isConvex() && Build.VERSION.SDK_INT < 29) {
                    canvas.save();
                    double d = this.A00.A08;
                    double radians = Math.toRadians(r1.A0A);
                    canvas.translate((int) (d * Math.sin(radians)), (int) (d * Math.cos(radians)));
                    if (this.A03) {
                        RectF rectF4 = this.A0B;
                        int iWidth = (int) (rectF4.width() - getBounds().width());
                        int iHeight = (int) (rectF4.height() - getBounds().height());
                        if (iWidth < 0 || iHeight < 0) {
                            throw AnonymousClass001.A0P("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) rectF4.width()) + (this.A00.A09 * 2) + iWidth, ((int) rectF4.height()) + (this.A00.A09 * 2) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f3 = (getBounds().left - this.A00.A09) - iWidth;
                        float f4 = (getBounds().top - this.A00.A09) - iHeight;
                        canvas2.translate(-f3, -f4);
                        A01(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                        bitmapCreateBitmap.recycle();
                    } else {
                        A01(canvas);
                    }
                    canvas.restore();
                }
            }
        }
        C125905wG c125905wG3 = this.A00;
        Paint.Style style = c125905wG3.A0G;
        Paint.Style style2 = Paint.Style.FILL_AND_STROKE;
        if (style == style2 || style == Paint.Style.FILL) {
            Path path = this.A08;
            C5Z5 c5z54 = c125905wG3.A0K;
            RectF rectF5 = this.A0C;
            rectF5.set(getBounds());
            A02(canvas, paint, path, rectF5, this, c5z54);
        }
        Paint.Style style3 = this.A00.A0G;
        if ((style3 == style2 || style3 == Paint.Style.STROKE) && paint2.getStrokeWidth() > 0.0f) {
            Path path2 = this.A09;
            C5Z5 c5z55 = this.A01;
            RectF rectF6 = this.A0A;
            RectF rectF7 = this.A0C;
            rectF7.set(getBounds());
            rectF6.set(rectF7);
            float fA002 = A00();
            rectF6.inset(fA002, fA002);
            A02(canvas, paint2, path2, rectF6, this, c5z55);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        C125905wG c125905wG = this.A00;
        if (c125905wG.A07 != 2) {
            C5Z5 c5z5 = c125905wG.A0K;
            RectF rectF = this.A0C;
            rectF.set(getBounds());
            if (c5z5.A04(rectF)) {
                InterfaceC163307kE interfaceC163307kE = this.A00.A0K.A02;
                rectF.set(getBounds());
                outline.setRoundRect(getBounds(), interfaceC163307kE.Agi(rectF) * this.A00.A01);
                return;
            }
            rectF.set(getBounds());
            Path path = this.A08;
            A03(path, rectF);
            if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
                try {
                    outline.setConvexPath(path);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.A00.A0I;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.A0K;
        region.set(bounds);
        RectF rectF = this.A0C;
        rectF.set(getBounds());
        Path path = this.A08;
        A03(path, rectF);
        Region region2 = this.A0J;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.A02 = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.A00.A0E;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.A00.A0D;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.A00.A0C;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.A00.A0B;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        C125905wG c125905wG = this.A00;
        C125905wG c125905wG2 = new C125905wG();
        c125905wG2.A0B = null;
        c125905wG2.A0C = null;
        c125905wG2.A0D = null;
        c125905wG2.A0E = null;
        c125905wG2.A0H = PorterDuff.Mode.SRC_IN;
        c125905wG2.A0I = null;
        c125905wG2.A03 = 1.0f;
        c125905wG2.A01 = 1.0f;
        c125905wG2.A06 = 255;
        c125905wG2.A02 = 0.0f;
        c125905wG2.A00 = 0.0f;
        c125905wG2.A05 = 0.0f;
        c125905wG2.A07 = 0;
        c125905wG2.A09 = 0;
        c125905wG2.A08 = 0;
        c125905wG2.A0A = 0;
        c125905wG2.A0L = false;
        c125905wG2.A0G = Paint.Style.FILL_AND_STROKE;
        c125905wG2.A0K = c125905wG.A0K;
        c125905wG2.A0J = c125905wG.A0J;
        c125905wG2.A04 = c125905wG.A04;
        c125905wG2.A0F = c125905wG.A0F;
        c125905wG2.A0B = c125905wG.A0B;
        c125905wG2.A0C = c125905wG.A0C;
        c125905wG2.A0H = c125905wG.A0H;
        c125905wG2.A0E = c125905wG.A0E;
        c125905wG2.A06 = c125905wG.A06;
        c125905wG2.A03 = c125905wG.A03;
        c125905wG2.A08 = c125905wG.A08;
        c125905wG2.A07 = c125905wG.A07;
        c125905wG2.A0L = c125905wG.A0L;
        c125905wG2.A01 = c125905wG.A01;
        c125905wG2.A02 = c125905wG.A02;
        c125905wG2.A00 = c125905wG.A00;
        c125905wG2.A05 = c125905wG.A05;
        c125905wG2.A09 = c125905wG.A09;
        c125905wG2.A0A = c125905wG.A0A;
        c125905wG2.A0D = c125905wG.A0D;
        c125905wG2.A0G = c125905wG.A0G;
        Rect rect = c125905wG.A0I;
        if (rect != null) {
            c125905wG2.A0I = new Rect(rect);
        }
        this.A00 = c125905wG2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A02 = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zA06 = A06(iArr);
        boolean zA05 = A05();
        if (!zA06 && !zA05) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C125905wG c125905wG = this.A00;
        if (c125905wG.A06 != i) {
            c125905wG.A06 = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.A0F = colorFilter;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.A00.A0E = colorStateList;
        A05();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        C125905wG c125905wG = this.A00;
        if (c125905wG.A0H != mode) {
            c125905wG.A0H = mode;
            A05();
            super.invalidateSelf();
        }
    }

    public C125895wF(C5Z5 c5z5) {
        C125905wG c125905wG = new C125905wG();
        c125905wG.A0B = null;
        c125905wG.A0C = null;
        c125905wG.A0D = null;
        c125905wG.A0E = null;
        c125905wG.A0H = PorterDuff.Mode.SRC_IN;
        c125905wG.A0I = null;
        c125905wG.A03 = 1.0f;
        c125905wG.A01 = 1.0f;
        c125905wG.A06 = 255;
        c125905wG.A02 = 0.0f;
        c125905wG.A00 = 0.0f;
        c125905wG.A05 = 0.0f;
        c125905wG.A07 = 0;
        c125905wG.A09 = 0;
        c125905wG.A08 = 0;
        c125905wG.A0A = 0;
        c125905wG.A0L = false;
        c125905wG.A0G = Paint.Style.FILL_AND_STROKE;
        c125905wG.A0K = c5z5;
        c125905wG.A0J = null;
        this(c125905wG);
    }

    public C125895wF() {
        this(new C5Z5());
    }
}
