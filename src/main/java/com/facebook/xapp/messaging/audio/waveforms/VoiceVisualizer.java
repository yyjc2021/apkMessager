package com.facebook.xapp.messaging.audio.waveforms;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C09670Ly;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C36458HTw;
import p000X.ECK;
import p000X.HUE;

/* loaded from: classes8.dex */
public class VoiceVisualizer extends View {
    public static final List A0J;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public int A07;
    public final float A08;
    public final Paint A09;
    public final AttributeSet A0A;
    public final List A0B;
    public final List A0C;
    public final List A0D;
    public final float A0E;
    public final Paint A0F;
    public final Paint A0G;
    public final Paint A0H;
    public final RectF A0I;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        Float fValueOf2 = Float.valueOf(0.1875f);
        Float fValueOf3 = Float.valueOf(0.375f);
        Float fValueOf4 = Float.valueOf(0.75f);
        Float fValueOf5 = Float.valueOf(1.0f);
        Float fValueOf6 = Float.valueOf(0.25f);
        ImmutableList immutableListM422of = ImmutableList.m422of(fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf, fValueOf5, fValueOf5, fValueOf4, fValueOf6, fValueOf3, fValueOf4, fValueOf5, fValueOf5, fValueOf, fValueOf4, fValueOf5, fValueOf4, fValueOf4, fValueOf, fValueOf6, fValueOf6, fValueOf3, fValueOf, fValueOf5, fValueOf4, fValueOf, fValueOf, fValueOf4, fValueOf6, fValueOf, fValueOf4, fValueOf5, fValueOf, fValueOf6, fValueOf4);
        C24750yX.A0C(immutableListM422of);
        A0J = immutableListM422of;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceVisualizer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0A = attributeSet;
        this.A07 = 100;
        this.A0C = AnonymousClass001.A0t();
        this.A0D = AnonymousClass001.A0t();
        this.A0B = AnonymousClass001.A0t();
        Paint paintA0V = AbstractC36435HSq.A0V(5);
        this.A0G = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(5);
        this.A0H = paintA0V2;
        Paint paintA0V3 = AbstractC36435HSq.A0V(5);
        this.A09 = paintA0V3;
        Paint paintA0V4 = AbstractC36435HSq.A0V(5);
        this.A0F = paintA0V4;
        this.A0I = AbstractC36435HSq.A0a();
        Paint.Cap cap = Paint.Cap.ROUND;
        paintA0V.setStrokeCap(cap);
        paintA0V2.setStrokeCap(cap);
        paintA0V3.setStrokeCap(cap);
        int[] iArr = AbstractC43441vY.A2f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            A03(typedArrayObtainStyledAttributes.getInt(2, -1));
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(this.A0A, iArr, 0, 0);
            C24750yX.A0C(typedArrayObtainStyledAttributes2);
            try {
                this.A01 = typedArrayObtainStyledAttributes2.getDimensionPixelOffset(4, AbstractC36438HSt.A0A(context2, 6.0f, 1));
                typedArrayObtainStyledAttributes2.recycle();
                TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(this.A0A, iArr, 0, 0);
                C24750yX.A0C(typedArrayObtainStyledAttributes3);
                try {
                    this.A02 = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(5, AbstractC36438HSt.A0A(context2, 3.0f, 1));
                    typedArrayObtainStyledAttributes3.recycle();
                    this.A0E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, (int) TypedValue.applyDimension(1, 2.0f, C18O.A08(context)));
                    this.A08 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, (int) TypedValue.applyDimension(1, 4.0f, C18O.A08(context)));
                    paintA0V4.setColor(typedArrayObtainStyledAttributes.getInt(0, -1));
                    typedArrayObtainStyledAttributes.recycle();
                    C0AH.A0B(this, new HUE(this));
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes3.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes2.recycle();
                throw th2;
            }
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes.recycle();
            throw th3;
        }
    }

    private final void A00(Canvas canvas, Paint paint, float f, int i) {
        float f2 = this.A0E;
        float f3 = this.A02 / 2.0f;
        float f4 = f2 + f3;
        float fA05 = (AbstractC36435HSq.A05(this) - f2) - f3;
        float paddingLeft = getPaddingLeft();
        int i2 = i - 1;
        float f5 = this.A01;
        float f6 = paddingLeft + (i2 * f5) + f3;
        int iA0G = AbstractC36438HSt.A0G(this);
        List list = this.A0C;
        float f7 = iA0G;
        float fMin = Math.min(f6, !list.isEmpty() ? (f7 + f3) - (f5 * f) : f7 - f3);
        int i3 = 0;
        if (!this.A0D.isEmpty()) {
            while (-1 < i2) {
                A01(canvas, paint, 1.0f, ((Number) this.A0B.get(i2)).floatValue(), f4, fA05, fMin, i3);
                i3++;
                i2--;
            }
            return;
        }
        while (-1 < i2) {
            Object animatedValue = ((ValueAnimator) ((C03R) list.get(i2)).second).getAnimatedValue();
            if (animatedValue == null) {
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                throw C0RU.createAndThrow();
            }
            if (!A01(canvas, paint, ((Number) animatedValue).floatValue(), ((Number) ((C03R) list.get(i2)).first).floatValue(), f4, fA05, fMin, i3)) {
                return;
            }
            i3++;
            i2--;
        }
    }

    private final boolean A01(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5, int i) {
        float f6 = f4 - f3;
        float fMax = Math.max(0.01f, f2) * f6 * f;
        float f7 = f5 - (this.A01 * i);
        float f8 = f3 + ((f6 - fMax) / 2.0f);
        float paddingLeft = getPaddingLeft();
        float f9 = this.A02;
        if (f7 < paddingLeft - f9) {
            return false;
        }
        paint.setStrokeWidth(f9 * f);
        canvas.drawLine(f7, f8, f7, f8 + fMax, paint);
        return true;
    }

    public final void A02(float f) {
        if (!this.A0D.isEmpty()) {
            throw C18N.A0k();
        }
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        AbstractC36437HSs.A1B(valueAnimatorOfFloat);
        valueAnimatorOfFloat.setDuration(this.A07);
        C36458HTw.A03(valueAnimatorOfFloat, this, 49);
        this.A0C.add(C18N.A17(Float.valueOf(f), valueAnimatorOfFloat));
        C0ID.A00(valueAnimatorOfFloat);
    }

    public final void A03(int i) {
        Paint paint = this.A0H;
        paint.setColor(i);
        paint.setAlpha(114);
        this.A0G.setColor(i);
        this.A09.setColor(-1);
        invalidate();
    }

    public final void A04(List list, float f) {
        C24750yX.A0G(list, 0);
        if (!this.A0C.isEmpty()) {
            throw C18N.A0k();
        }
        List list2 = this.A0D;
        list2.clear();
        this.A0B.clear();
        this.A04 = true;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            list2.add(Float.valueOf(((Number) it.next()).floatValue()));
        }
        this.A00 = f;
        postInvalidate();
        requestLayout();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1740579540);
        super.onDetachedFromWindow();
        Iterator it = this.A0C.iterator();
        while (it.hasNext()) {
            ((Animator) AbstractC22353AkE.A12(it).second).end();
        }
        C0DX.A0C(-1418895160, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        Object objValueOf;
        int size;
        float fA00;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        List list = this.A0C;
        if (list.isEmpty() && this.A0D.isEmpty()) {
            return;
        }
        if (!list.isEmpty()) {
            size = list.size();
            Object animatedValue = ((ValueAnimator) ((C03R) AbstractC12100Xa.A0W(list)).second).getAnimatedValue();
            if (animatedValue == null) {
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                throw C0RU.createAndThrow();
            }
            fA00 = C18N.A00(animatedValue);
        } else if (!this.A04) {
            List list2 = this.A0B;
            if (list2.size() != this.A03) {
                list2 = this.A0B;
                list2.clear();
                int i = this.A03;
                List list3 = this.A0D;
                if (i == list3.size()) {
                    list2.addAll(list3);
                } else {
                    int i2 = this.A03;
                    if (i2 > 0) {
                        float size2 = list3.size() / i2;
                        list2.clear();
                        list2.add(list3.get(0));
                        int i3 = i2 - 1;
                        for (int i4 = 1; i4 < i3; i4++) {
                            double d = i4 * size2;
                            double dFloor = Math.floor(d);
                            int iCeil = (int) Math.ceil(d);
                            int i5 = (int) dFloor;
                            float f = (float) (d - dFloor);
                            if (i5 >= list3.size() || iCeil >= list3.size()) {
                                objValueOf = list2.get(i4 - 1);
                            } else {
                                float fFloatValue = ((Number) list3.get(i5)).floatValue();
                                objValueOf = Float.valueOf(fFloatValue + ((((Number) list3.get(iCeil)).floatValue() - fFloatValue) * f));
                            }
                            list2.add(objValueOf);
                        }
                        if (i2 >= 2) {
                            list2.add(list3.get(AbstractC22353AkE.A05(list3, 1)));
                        }
                    }
                }
                this.A04 = false;
            }
            size = list2.size();
            fA00 = 1.0f;
        }
        A00(canvas, !this.A0B.isEmpty() ? this.A0H : this.A0G, fA00, size);
        if (this.A06) {
            float f2 = this.A08;
            float fA01 = AbstractC36437HSs.A01(f2, AbstractC36435HSq.A04(this) * this.A00, AbstractC36435HSq.A04(this) - f2);
            float f3 = f2 / 2.0f;
            float paddingTop = getPaddingTop() + f3;
            float fA0F = AbstractC36438HSt.A0F(this) - f3;
            Paint paint = this.A09;
            paint.setStrokeWidth(f2);
            paint.setColor(-16777216);
            paint.setAlpha(64);
            BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
            paint.setMaskFilter(new BlurMaskFilter(10.0f, blur));
            canvas.drawLine(fA01, paddingTop, fA01, fA0F, paint);
            paint.setAlpha(38);
            paint.setMaskFilter(new BlurMaskFilter(8.0f, blur));
            float f4 = fA01 + 3.0f;
            canvas.drawLine(f4, paddingTop, f4, fA0F, paint);
            paint.setAlpha(255);
            paint.setColor(-1);
            paint.setMaskFilter(null);
            canvas.drawLine(fA01, paddingTop, fA01, fA0F, paint);
            setTag("scrubbing_handle");
            if (this.A00 == 1.0f) {
                setTag("");
            }
        }
        if (this.A00 > 0.0f) {
            canvas.clipRect(0.0f, 0.0f, (AbstractC36435HSq.A04(this) * this.A00) - (this.A06 ? this.A08 : 0.0f), AbstractC36435HSq.A05(this));
            A00(canvas, this.A0G, fA00, size);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.A0I;
        if (rectF.isEmpty()) {
            rectF.set(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMin;
        List list = this.A0D;
        if (list.isEmpty()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            float fA0J = AbstractC36438HSt.A0J(this, size);
            float f = this.A01;
            iMin = Math.min(list.size(), (int) Math.floor((fA0J + (f - this.A02)) / f));
        } else {
            if (mode != 0 && mode == 1073741824) {
                float fA0J2 = AbstractC36438HSt.A0J(this, size);
                float f2 = this.A01;
                int iFloor = (int) Math.floor((fA0J2 + (f2 - this.A02)) / f2);
                if (!this.A05) {
                    iFloor = Math.min(list.size(), iFloor);
                }
                this.A03 = iFloor;
                setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
            }
            iMin = list.size();
        }
        this.A03 = iMin;
        float f3 = this.A01;
        size = C09670Ly.A01((iMin * f3) - (f3 - this.A02)) + getPaddingLeft() + getPaddingRight();
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceVisualizer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ VoiceVisualizer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceVisualizer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
