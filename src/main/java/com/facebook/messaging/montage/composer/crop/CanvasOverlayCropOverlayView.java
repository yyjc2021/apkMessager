package com.facebook.messaging.montage.composer.crop;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C40758JRd;
import p000X.ECK;
import p000X.JVQ;

/* loaded from: classes8.dex */
public final class CanvasOverlayCropOverlayView extends View {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public JVQ A08;
    public Integer A09;
    public int A0A;
    public int A0B;
    public Integer A0C;
    public final float A0D;
    public final float A0E;
    public final Paint A0F;
    public final Paint A0G;
    public final Paint A0H;
    public final Rect A0I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasOverlayCropOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Paint paintA0V = AbstractC36435HSq.A0V(5);
        this.A0F = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(5);
        this.A0G = paintA0V2;
        Paint paintA0V3 = AbstractC36435HSq.A0V(5);
        this.A0H = paintA0V3;
        Integer num = C0RG.A00;
        this.A09 = num;
        this.A0C = num;
        this.A0I = new Rect(0, 0, 0, 0);
        setFocusable(true);
        Resources resources = getResources();
        this.A0E = AbstractC36436HSr.A08(resources);
        this.A0D = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
        paintA0V.setColor(-16777216);
        paintA0V.setAlpha(200);
        paintA0V2.setColor(-1);
        paintA0V2.setStrokeWidth(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008));
        paintA0V2.setAlpha(100);
        AbstractC36435HSq.A1Q(paintA0V2);
        paintA0V3.setColor(-1);
        paintA0V3.setStrokeWidth(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008));
    }

    private final void A00(float f) {
        if (this.A00 == 0.0f || !A02(f - this.A0I.top)) {
            Rect rect = this.A0I;
            float f2 = rect.top;
            float f3 = f - f2;
            float f4 = this.A0E;
            if (f3 < f4) {
                f = f2 + f4;
            }
            rect.bottom = (int) f;
        }
    }

    private final void A01(float f) {
        if (this.A00 == 0.0f || !A02(this.A0I.bottom - f)) {
            Rect rect = this.A0I;
            float f2 = rect.bottom;
            float f3 = f2 - f;
            float f4 = this.A0E;
            if (f3 < f4) {
                f = f2 - f4;
            }
            rect.top = (int) f;
        }
    }

    private final boolean A02(float f) {
        Integer num = this.A0C;
        Integer num2 = C0RG.A01;
        float f2 = this.A00;
        float f3 = num == num2 ? f / f2 : f * f2;
        Rect rect = this.A0I;
        float f4 = (rect.left + rect.right) / 2.0f;
        float f5 = f3 / 2.0f;
        int i = (int) (f4 - f5);
        int i2 = (int) (f4 + f5);
        if (f3 < this.A0E || f3 > this.A0B || i < this.A05 || i2 > this.A06) {
            return true;
        }
        rect.left = i;
        rect.right = i2;
        return false;
    }

    private final boolean A03(float f) {
        Integer num = this.A0C;
        Integer num2 = C0RG.A01;
        float f2 = this.A00;
        float f3 = num == num2 ? f * f2 : f / f2;
        Rect rect = this.A0I;
        float f4 = (rect.top + rect.bottom) / 2.0f;
        float f5 = f3 / 2.0f;
        int i = (int) (f4 - f5);
        int i2 = (int) (f4 + f5);
        if (f3 < this.A0E || f3 > this.A0A || i < this.A07 || i2 > this.A03) {
            return true;
        }
        rect.top = i;
        rect.bottom = i2;
        return false;
    }

    private final boolean A04(float f, float f2, float f3, float f4) {
        float fA01 = AbstractC165607oQ.A01(f, f3);
        float f5 = this.A0E;
        return fA01 <= f5 && AbstractC165607oQ.A01(f2, f4) <= f5;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(Rect rect, int i) {
        Rect rect2;
        if (i == this.A04) {
            rect2 = this.A0I;
            if (rect2.isEmpty()) {
                rect2.set(rect);
            } else {
                rect2 = this.A0I;
                Rect rectA0Z = AbstractC36435HSq.A0Z(this.A05, this.A07, this.A06, this.A03);
                int i2 = rect.right;
                int i3 = rect.left;
                int i4 = rect.bottom;
                int i5 = rect.top;
                int i6 = rectA0Z.right;
                int i7 = rectA0Z.left;
                int i8 = rectA0Z.bottom;
                int i9 = rectA0Z.top;
                float f = (i4 - i5) / (i6 - i7);
                float f2 = (i2 - i3) / (i8 - i9);
                rect2.set(AbstractC36435HSq.A0Z((int) (i3 + (AbstractC36435HSq.A0D(rect2.top, i9) * f2)), (int) (i5 + (AbstractC36435HSq.A0D(rect2.right, i6) * f)), (int) (i2 - (AbstractC36435HSq.A0D(rect2.bottom, i8) * f2)), (int) (i4 - (AbstractC36435HSq.A0D(rect2.left, i7) * f))));
            }
        }
        JVQ jvq = this.A08;
        if (jvq != null) {
            jvq.A00(rect2);
        }
        this.A04 = i;
        int i10 = rect.left;
        this.A05 = i10;
        int i11 = rect.top;
        this.A07 = i11;
        int i12 = rect.right;
        this.A06 = i12;
        int i13 = rect.bottom;
        this.A03 = i13;
        int i14 = i12 - i10;
        this.A0B = i14;
        int i15 = i13 - i11;
        this.A0A = i15;
        this.A0C = i14 > i15 ? C0RG.A01 : C0RG.A00;
        invalidate();
    }

    public final void A06(Rect rect, int i) {
        C24750yX.A0G(rect, 0);
        this.A0I.set(rect);
        this.A04 = i;
        JVQ jvq = this.A08;
        if (jvq != null) {
            jvq.A00(rect);
        }
        invalidate();
    }

    public final void A07(C40758JRd c40758JRd) {
        float f;
        Rect rect;
        Integer num = c40758JRd.A02;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            this.A00 = 0.0f;
            rect = this.A0I;
            rect.set(this.A05, this.A07, this.A06, this.A03);
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                f = -1.0f;
            } else if (iIntValue == 1) {
                f = 1.0f;
            } else if (iIntValue == 2) {
                f = 0.6666667f;
            } else if (iIntValue == 3) {
                f = 0.75f;
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                f = 0.5625f;
            }
            this.A00 = f;
            Integer num3 = this.A0C;
            float f2 = this.A0B;
            float f3 = f2 / (num3 == num2 ? c40758JRd.A01 : c40758JRd.A00);
            float f4 = this.A0A;
            float f5 = f4 / (num3 == num2 ? c40758JRd.A00 : c40758JRd.A01);
            if (f3 > f5) {
                f3 = f5;
            }
            float f6 = (num3 == num2 ? c40758JRd.A01 : c40758JRd.A00) * f3;
            float f7 = (num3 == num2 ? c40758JRd.A00 : c40758JRd.A01) * f3;
            rect = this.A0I;
            int i = (int) (this.A05 + ((f2 - f6) * 0.5f));
            rect.left = i;
            int i2 = (int) (this.A07 + ((f4 - f7) * 0.5f));
            rect.top = i2;
            rect.right = (int) (i + f6);
            rect.bottom = (int) (i2 + f7);
        }
        JVQ jvq = this.A08;
        if (jvq != null) {
            jvq.A00(rect);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Rect rect = this.A0I;
        if (rect.isEmpty()) {
            return;
        }
        float f = this.A05;
        float f2 = this.A07;
        float f3 = this.A06;
        float f4 = rect.top;
        Paint paint = this.A0F;
        canvas.drawRect(f, f2, f3, f4, paint);
        canvas.drawRect(this.A05, rect.bottom, this.A06, this.A03, paint);
        canvas.drawRect(this.A05, rect.top, rect.left, rect.bottom, paint);
        canvas.drawRect(rect.right, rect.top, this.A06, rect.bottom, paint);
        canvas.drawRect(rect, this.A0G);
        float f5 = rect.left;
        float f6 = rect.top;
        float f7 = this.A0D;
        Paint paint2 = this.A0H;
        canvas.drawLine(f5, f6, f5, f6 + f7, paint2);
        float f8 = rect.left;
        float f9 = rect.top;
        canvas.drawLine(f8, f9, f8 + f7, f9, paint2);
        float f10 = rect.right;
        float f11 = rect.top;
        canvas.drawLine(f10, f11, f10, f11 + f7, paint2);
        float f12 = rect.right;
        float f13 = rect.top;
        canvas.drawLine(f12, f13, f12 - f7, f13, paint2);
        float f14 = rect.left;
        float f15 = rect.bottom;
        canvas.drawLine(f14, f15, f14, f15 - f7, paint2);
        float f16 = rect.left;
        float f17 = rect.bottom;
        canvas.drawLine(f16, f17, f16 + f7, f17, paint2);
        float f18 = rect.right;
        float f19 = rect.bottom;
        canvas.drawLine(f18, f19, f18, f19 - f7, paint2);
        float f20 = rect.right;
        float f21 = rect.bottom;
        canvas.drawLine(f20, f21, f20 - f7, f21, paint2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:208:0x0157. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Integer num;
        int iCenterY;
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        int iA09 = AbstractC165627oS.A09(motionEvent, 1292537852);
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = this.A0I;
            float f5 = rect.left;
            float f6 = rect.top;
            if (A04(x, y, f5, f6)) {
                num = C0RG.A01;
            } else {
                float f7 = rect.right;
                if (A04(x, y, f7, f6)) {
                    num = C0RG.A0C;
                } else {
                    float f8 = rect.bottom;
                    num = A04(x, y, f5, f8) ? C0RG.A0N : A04(x, y, f7, f8) ? C0RG.A0Y : (x <= f5 || x >= f7 || y <= f6 || y >= f8) ? (x <= f5 || x >= f7 || AbstractC165607oQ.A01(y, f6) > this.A0E) ? (x <= f5 || x >= f7 || AbstractC165607oQ.A01(y, f8) > this.A0E) ? (y <= f6 || y >= f8 || AbstractC165607oQ.A01(x, f5) > this.A0E) ? (y <= f6 || y >= f8 || AbstractC165607oQ.A01(x, f7) > this.A0E) ? C0RG.A00 : C0RG.A1G : C0RG.A0u : C0RG.A1O : C0RG.A15 : C0RG.A0j;
                }
            }
            this.A09 = num;
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f9 = 0.0f;
            switch (this.A09.intValue()) {
                case 1:
                    i3 = rect.left;
                    f9 = i3 - x2;
                    this.A01 = f9;
                    iCenterY = rect.top;
                    this.A02 = iCenterY - y2;
                    break;
                case 2:
                    i3 = rect.right;
                    f9 = i3 - x2;
                    this.A01 = f9;
                    iCenterY = rect.top;
                    this.A02 = iCenterY - y2;
                    break;
                case 3:
                    i2 = rect.left;
                    f9 = i2 - x2;
                    this.A01 = f9;
                    iCenterY = rect.bottom;
                    this.A02 = iCenterY - y2;
                    break;
                case 4:
                    i2 = rect.right;
                    f9 = i2 - x2;
                    this.A01 = f9;
                    iCenterY = rect.bottom;
                    this.A02 = iCenterY - y2;
                    break;
                case 5:
                    this.A01 = rect.centerX() - x2;
                    iCenterY = rect.centerY();
                    this.A02 = iCenterY - y2;
                    break;
                case 6:
                    i = rect.left;
                    this.A01 = i - x2;
                    this.A02 = 0.0f;
                    break;
                case 7:
                    this.A01 = f9;
                    iCenterY = rect.top;
                    this.A02 = iCenterY - y2;
                    break;
                case 8:
                    i = rect.right;
                    this.A01 = i - x2;
                    this.A02 = 0.0f;
                    break;
                case 9:
                    this.A01 = f9;
                    iCenterY = rect.bottom;
                    this.A02 = iCenterY - y2;
                    break;
            }
        } else if (action == 1) {
            this.A09 = C0RG.A00;
            JVQ jvq = this.A08;
            if (jvq != null) {
                jvq.A00(this.A0I);
            }
        } else if (action == 2) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            float f10 = x3 + this.A01;
            float f11 = y3 + this.A02;
            Integer num2 = this.A09;
            if (num2 != C0RG.A0j) {
                if (num2 != C0RG.A00) {
                    switch (num2.intValue()) {
                        case 1:
                            A01(f11);
                            if (this.A00 == 0.0f || !A03(this.A0I.right - f10)) {
                                Rect rect2 = this.A0I;
                                float f12 = rect2.right;
                                f = f12 - f10;
                                f2 = this.A0E;
                                if (f < f2) {
                                    f10 = f12 - f2;
                                }
                                rect2.left = (int) f10;
                                break;
                            }
                            break;
                        case 2:
                            A01(f11);
                            if (this.A00 == 0.0f || !A03(f10 - this.A0I.left)) {
                                Rect rect3 = this.A0I;
                                float f13 = rect3.left;
                                f3 = f10 - f13;
                                f4 = this.A0E;
                                if (f3 < f4) {
                                    f10 = f13 + f4;
                                }
                                rect3.right = (int) f10;
                                break;
                            }
                            break;
                        case 3:
                            A00(f11);
                            if (this.A00 == 0.0f) {
                                Rect rect22 = this.A0I;
                                float f122 = rect22.right;
                                f = f122 - f10;
                                f2 = this.A0E;
                                if (f < f2) {
                                }
                                rect22.left = (int) f10;
                                break;
                            }
                            break;
                        case 4:
                            A00(f11);
                            if (this.A00 == 0.0f) {
                                Rect rect32 = this.A0I;
                                float f132 = rect32.left;
                                f3 = f10 - f132;
                                f4 = this.A0E;
                                if (f3 < f4) {
                                }
                                rect32.right = (int) f10;
                                break;
                            }
                            break;
                        case 6:
                            if (this.A00 == 0.0f) {
                            }
                            break;
                        case 7:
                            A01(f11);
                            break;
                        case 8:
                            if (this.A00 == 0.0f) {
                            }
                            break;
                        case 9:
                            A00(f11);
                            break;
                    }
                }
            } else {
                Rect rect4 = this.A0I;
                int i4 = rect4.right;
                int i5 = rect4.left;
                int i6 = i4 - i5;
                int i7 = rect4.bottom;
                int i8 = rect4.top;
                int i9 = i7 - i8;
                int iCenterX = (int) (f10 - rect4.centerX());
                int i10 = i5 + iCenterX;
                rect4.left = i10;
                int i11 = i4 + iCenterX;
                rect4.right = i11;
                int iCenterY2 = (int) (f11 - rect4.centerY());
                int i12 = i8 + iCenterY2;
                rect4.top = i12;
                int i13 = i7 + iCenterY2;
                rect4.bottom = i13;
                int i14 = i11 - i10;
                int i15 = i13 - i12;
                int i16 = this.A05;
                if (i10 < i16) {
                    rect4.left = i16;
                    i11 = i16 + i6;
                    rect4.right = i11;
                }
                int i17 = this.A06;
                if (i11 > i17) {
                    rect4.right = i17;
                    rect4.left = i17 - i14;
                }
                int i18 = this.A07;
                if (i12 < i18) {
                    rect4.top = i18;
                    int i19 = i18 + i9;
                    rect4.bottom = i19;
                    i13 = i19;
                }
                int i20 = this.A03;
                if (i13 > i20) {
                    rect4.bottom = i20;
                    rect4.top = i20 - i15;
                }
            }
            Rect rect5 = this.A0I;
            int i21 = rect5.left;
            int i22 = this.A05;
            if (i21 < i22) {
                i21 = i22;
            }
            rect5.left = i21;
            int i23 = rect5.top;
            int i24 = this.A07;
            if (i23 < i24) {
                i23 = i24;
            }
            rect5.top = i23;
            int i25 = rect5.right;
            int i26 = this.A06;
            if (i25 > i26) {
                i25 = i26;
            }
            rect5.right = i25;
            int i27 = rect5.bottom;
            int i28 = this.A03;
            if (i27 > i28) {
                i27 = i28;
            }
            rect5.bottom = i27;
            invalidate();
        } else if (action != 3) {
            z = false;
        }
        C0DX.A0B(1645433075, iA09);
        return z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CanvasOverlayCropOverlayView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CanvasOverlayCropOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CanvasOverlayCropOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
