package com.facebook.fxcrop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.common.dextricks.StringTreeSet;
import p000X.AbstractC36435HSq;
import p000X.C0RG;
import p000X.C18O;
import p000X.JD1;

/* loaded from: classes8.dex */
public class SimpleCropView extends ImageView implements View.OnTouchListener {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public Bitmap A05;
    public Paint A06;
    public Paint A07;
    public Paint A08;
    public Uri A09;
    public Integer A0A;
    public final RectF A0B;
    public static final float A0E = JD1.A00(1);
    public static final float A0D = JD1.A00(3);
    public static final float A0C = JD1.A00(24);

    public SimpleCropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A05 = null;
        this.A04 = 0;
        this.A03 = 0;
        this.A0B = AbstractC36435HSq.A0a();
        this.A0A = C0RG.A00;
        this.A00 = 0.0f;
        this.A01 = 0.0f;
        this.A09 = null;
        this.A02 = 0;
        A00();
    }

    private void A00() {
        setOnTouchListener(this);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A08 = paintA0V;
        AbstractC36435HSq.A1R(paintA0V);
        this.A08.setColor(-16777216);
        this.A08.setAlpha(StringTreeSet.OFFSET_BASE_ENCODING);
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        this.A07 = paintA0V2;
        Paint.Style style = Paint.Style.STROKE;
        paintA0V2.setStyle(style);
        this.A07.setStrokeCap(Paint.Cap.SQUARE);
        this.A07.setColor(-1);
        this.A07.setAlpha(StringTreeSet.OFFSET_BASE_ENCODING);
        this.A07.setStrokeWidth(A0E);
        Paint paintA0V3 = AbstractC36435HSq.A0V(1);
        this.A06 = paintA0V3;
        paintA0V3.setStyle(style);
        this.A06.setStrokeCap(Paint.Cap.ROUND);
        this.A06.setColor(-1);
        this.A06.setStrokeWidth(A0D);
    }

    public static void A01(Bitmap bitmap, SimpleCropView simpleCropView) {
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0 || simpleCropView.A04 == 0 || simpleCropView.A03 == 0) {
            return;
        }
        simpleCropView.A05 = bitmap;
        simpleCropView.setImageBitmap(bitmap);
        simpleCropView.getLayoutParams().height = (simpleCropView.A04 * bitmap.getHeight()) / bitmap.getWidth();
        simpleCropView.requestLayout();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.setFillType(Path.FillType.WINDING);
        pathA0W.addRect(0.0f, 0.0f, this.A04, this.A03, Path.Direction.CW);
        RectF rectF = this.A0B;
        pathA0W.addRect(rectF, Path.Direction.CCW);
        canvas.drawPath(pathA0W, this.A08);
        float fWidth = rectF.width() * 0.333f;
        float fHeight = rectF.height() * 0.333f;
        float f = rectF.left;
        float f2 = rectF.top;
        int i = 0;
        do {
            f += fWidth;
            f2 += fHeight;
            canvas.drawLine(f, rectF.top, f, rectF.bottom, this.A07);
            canvas.drawLine(rectF.left, f2, rectF.right, f2, this.A07);
            i++;
        } while (i < 2);
        canvas.drawRect(rectF, this.A07);
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = A0C;
        canvas.drawLine(f3, f4, f3, f4 + f5, this.A06);
        float f6 = rectF.left;
        float f7 = rectF.top;
        canvas.drawLine(f6, f7, f6 + f5, f7, this.A06);
        float f8 = rectF.right;
        float f9 = rectF.top;
        canvas.drawLine(f8, f9, f8, f9 + f5, this.A06);
        float f10 = rectF.right;
        float f11 = rectF.top;
        canvas.drawLine(f10, f11, f10 - f5, f11, this.A06);
        float f12 = rectF.left;
        float f13 = rectF.bottom;
        canvas.drawLine(f12, f13, f12, f13 - f5, this.A06);
        float f14 = rectF.left;
        float f15 = rectF.bottom;
        canvas.drawLine(f14, f15, f14 + f5, f15, this.A06);
        float f16 = rectF.right;
        float f17 = rectF.bottom;
        canvas.drawLine(f16, f17, f16, f17 - f5, this.A06);
        float f18 = rectF.right;
        float f19 = rectF.bottom;
        canvas.drawLine(f18, f19, f18 - f5, f19, this.A06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        this.A04 = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.A03 = size;
        setMeasuredDimension(this.A04, size);
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x00af A[PHI: r7
      0x00af: PHI (r7v7 float) = (r7v6 float), (r7v6 float), (r7v8 float) binds: [B:193:0x009e, B:195:0x00a5, B:197:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0220  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Integer num;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            RectF rectF2 = this.A0B;
            float f5 = rectF2.left;
            float f6 = f5 + 50.0f;
            if (x <= f6 || x >= rectF2.right - 50.0f || y <= rectF2.top + 50.0f || y >= rectF2.bottom - 50.0f) {
                float f7 = f5 - 50.0f;
                if (x < f7 || x > f6) {
                    if (x >= f7 && x <= A0C + f5 + 50.0f) {
                        float f8 = rectF2.top;
                        if (y >= f8 - 50.0f && y <= f8 + 50.0f) {
                            num = C0RG.A0N;
                        }
                    }
                    float f9 = rectF2.right;
                    float f10 = f9 - 50.0f;
                    if (x < f10 || x > f9 + 50.0f) {
                        float f11 = A0C;
                        float f12 = (f9 - f11) - 50.0f;
                        if (x >= f12 && x <= f9 + 50.0f) {
                            float f13 = rectF2.top;
                            if (y >= f13 - 50.0f && y <= f13 + 50.0f) {
                                num = C0RG.A0Y;
                            }
                        }
                        if (x < f7 || x > f6) {
                            if (x >= f7 && x <= f5 + f11 + 50.0f) {
                                float f14 = rectF2.bottom;
                                if (y >= f14 - 50.0f && y <= f14 + 50.0f) {
                                    num = C0RG.A0j;
                                }
                            }
                            if (x < f10 || x > f9 + 50.0f || y < (rectF2.bottom - f11) - 50.0f || y > rectF2.top + 50.0f) {
                                if (x >= f12 && x <= f9 + 50.0f) {
                                    float f15 = rectF2.bottom;
                                    if (y >= f15 - 50.0f && y <= f15 + 50.0f) {
                                        num = C0RG.A0u;
                                    }
                                }
                                num = C0RG.A0C;
                            }
                        } else {
                            float f16 = rectF2.bottom;
                            if (y < (f16 - f11) - 50.0f || y > f16 + 50.0f) {
                            }
                        }
                    } else {
                        float f17 = rectF2.top;
                        if (y < f17 - 50.0f || y > f17 + A0C + 50.0f) {
                        }
                    }
                } else {
                    float f18 = rectF2.top;
                    if (y < f18 - 50.0f || y > f18 + A0C + 50.0f) {
                    }
                }
            } else {
                num = C0RG.A01;
            }
            this.A0A = num;
            return true;
        }
        if (action != 2) {
            this.A0A = C0RG.A00;
            return false;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        float f19 = x2 - this.A00;
        float f20 = y2 - this.A01;
        float fMax = Math.max(Math.abs(f19), Math.abs(f20));
        float f21 = 0.0f;
        float f22 = f19 > 0.0f ? 1.0f : -1.0f;
        Integer num2 = this.A0A;
        int iIntValue = num2.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 3) {
                if (f19 * f20 > 0.0f) {
                    rectF = this.A0B;
                    float f23 = fMax * f22;
                    f = rectF.left + f23;
                    f2 = rectF.top + f23;
                    f3 = rectF.right;
                    f4 = rectF.bottom;
                }
                return true;
            }
            if (iIntValue != 4) {
                if (iIntValue != 5) {
                    if (iIntValue == 6 && f19 * f20 > 0.0f) {
                        rectF = this.A0B;
                        f = rectF.left;
                        f2 = rectF.top;
                        float f24 = fMax * f22;
                        f3 = rectF.right + f24;
                        f4 = rectF.bottom + f24;
                    }
                } else if (f19 * f20 < 0.0f) {
                    rectF = this.A0B;
                    float f25 = fMax * f22;
                    f = rectF.left + f25;
                    f2 = rectF.top;
                    f3 = rectF.right;
                    f4 = rectF.bottom - f25;
                }
            } else if (f19 * f20 < 0.0f) {
                rectF = this.A0B;
                f = rectF.left;
                float f26 = fMax * f22;
                f2 = rectF.top - f26;
                f3 = rectF.right + f26;
                f4 = rectF.bottom;
            }
            return true;
        }
        rectF = this.A0B;
        f = rectF.left + f19;
        f2 = rectF.top + f20;
        f3 = rectF.right + f19;
        f4 = rectF.bottom + f20;
        float f27 = (f3 - f) + 1.0f;
        float f28 = (f4 - f2) + 1.0f;
        if (f27 >= 180.0f && f28 >= 180.0f) {
            boolean zA1W = C18O.A1W(num2, C0RG.A01);
            if (f19 < 0.0f && f < 0.0f) {
                if (zA1W) {
                    f3 = (f27 + 0.0f) - 1.0f;
                }
                f = 0.0f;
            } else if (f19 > 0.0f) {
                int i = this.A04;
                if (f3 >= i) {
                    f3 = i - 1;
                    if (zA1W) {
                        f = (f3 - f27) + 1.0f;
                    }
                }
            }
            if (f20 >= 0.0f || f2 >= 0.0f) {
                if (f20 > 0.0f) {
                    int i2 = this.A03;
                    if (f4 >= i2) {
                        f4 = i2 - 1;
                        f21 = zA1W ? (f4 - f28) + 1.0f : f2;
                    }
                }
            } else if (zA1W) {
                f4 = (f28 + 0.0f) - 1.0f;
            }
            rectF.set(f, f21, f3, f4);
            this.A00 = x2;
            this.A01 = y2;
            invalidate();
        }
        return true;
    }

    public SimpleCropView(Context context) {
        super(context);
        this.A05 = null;
        this.A04 = 0;
        this.A03 = 0;
        this.A0B = AbstractC36435HSq.A0a();
        this.A0A = C0RG.A00;
        this.A00 = 0.0f;
        this.A01 = 0.0f;
        this.A09 = null;
        this.A02 = 0;
        A00();
    }

    public SimpleCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A05 = null;
        this.A04 = 0;
        this.A03 = 0;
        this.A0B = AbstractC36435HSq.A0a();
        this.A0A = C0RG.A00;
        this.A00 = 0.0f;
        this.A01 = 0.0f;
        this.A09 = null;
        this.A02 = 0;
        A00();
    }
}
