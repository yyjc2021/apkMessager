package com.facebook.widget.text;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spanned;
import android.text.method.SingleLineTransformationMethod;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.resources.p103ui.FbTextView;
import java.util.AbstractList;
import java.util.ArrayList;
import p000X.AbstractC07530Bg;
import p000X.AbstractC43441vY;
import p000X.AbstractC84683wh;
import p000X.AbstractC84693wi;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C125665vm;
import p000X.C24750yX;
import p000X.C2KC;
import p000X.C42157Jyc;
import p000X.C43911wQ;

/* loaded from: classes2.dex */
public class BetterTextView extends FbTextView {
    public Object A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public BetterTextView(Context context) {
        this(context, null, 0);
    }

    private void A00(Context context, TypedArray typedArray) {
        this.A02 = typedArray.getBoolean(5, false);
        this.A03 = typedArray.getBoolean(6, false);
        this.A01 = typedArray.getDimensionPixelOffset(4, -1);
        this.A04 = typedArray.getBoolean(7, false);
        if (typedArray.getBoolean(8, false)) {
            C2KC.A01(this, C0RG.A01);
        }
        int i = typedArray.getInt(2, -1);
        int i2 = typedArray.getInt(3, -1);
        C43911wQ.A02(getTypeface(), this, i == -1 ? C0RG.A01 : AbstractC84683wh.A00[i], i2 == -1 ? C0RG.A0Y : AbstractC84693wi.A00[i2]);
        if (typedArray.getBoolean(1, false)) {
            setTransformationMethod(new C42157Jyc(context.getResources()));
        }
    }

    @Override // com.facebook.resources.p103ui.FbTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(161653103);
        super.onAttachedToWindow();
        C0DX.A0C(-1943345237, iA06);
    }

    @Override // com.facebook.resources.p103ui.FbTextView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-343229399);
        super.onDetachedFromWindow();
        C0DX.A0C(-1480510811, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Object obj = this.A00;
        if (!(obj instanceof C125665vm) && (obj instanceof ArrayList)) {
            AbstractList abstractList = (AbstractList) obj;
            int size = abstractList.size();
            for (int i = 0; i < size; i++) {
                abstractList.get(i);
            }
        }
        if ((getTransformationMethod() instanceof SingleLineTransformationMethod) && getMovementMethod() != null) {
            bringPointIntoView(0);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00af  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int lineCount;
        int i3;
        int compoundPaddingLeft;
        int iA06 = C0DX.A06(1828579077);
        int mode = View.MeasureSpec.getMode(i2);
        if (this.A04 && (mode == Integer.MIN_VALUE || mode == 1073741824)) {
            setMaxLines(((View.MeasureSpec.getSize(i2) - getPaddingBottom()) - getPaddingTop()) / getLineHeight());
        }
        super.onMeasure(i, i2);
        boolean z = true;
        if (getLineCount() > 1) {
            int mode2 = View.MeasureSpec.getMode(i);
            if (this.A01 <= 0 || mode2 != Integer.MIN_VALUE) {
                z = false;
                if (this.A02 && ((mode2 == 1073741824 || mode2 == Integer.MIN_VALUE) && !z)) {
                    boolean z2 = this.A03;
                    Layout layout = getLayout();
                    lineCount = layout.getLineCount();
                    float fMax = 0.0f;
                    for (i3 = 0; i3 < lineCount; i3++) {
                        fMax = Math.max(fMax, !z2 ? layout.getLineMax(i3) : layout.getLineWidth(i3));
                    }
                    compoundPaddingLeft = ((int) fMax) + getCompoundPaddingLeft() + getCompoundPaddingRight();
                    if (compoundPaddingLeft < getMeasuredWidth()) {
                        super.onMeasure(View.MeasureSpec.makeMeasureSpec(compoundPaddingLeft, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2);
                    }
                }
            } else {
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i);
                Layout layout2 = getLayout();
                int lineCount2 = layout2.getLineCount();
                float fMax2 = 0.0f;
                for (int i4 = 0; i4 < lineCount2; i4++) {
                    fMax2 = Math.max(fMax2, layout2.getLineMax(i4));
                }
                int i5 = (int) fMax2;
                if (i5 < size && size - i5 < this.A01) {
                    if (size2 < size) {
                        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2);
                    }
                }
                if (this.A02) {
                    boolean z22 = this.A03;
                    Layout layout3 = getLayout();
                    lineCount = layout3.getLineCount();
                    float fMax3 = 0.0f;
                    while (i3 < lineCount) {
                    }
                    compoundPaddingLeft = ((int) fMax3) + getCompoundPaddingLeft() + getCompoundPaddingRight();
                    if (compoundPaddingLeft < getMeasuredWidth()) {
                    }
                }
            }
        }
        C0DX.A0C(213272482, iA06);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (charSequence instanceof Spanned) {
            for (ImageSpan imageSpan : (ImageSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length() - 1, ImageSpan.class)) {
                imageSpan.getDrawable().setCallback(this);
            }
        }
        C24750yX.A0G(charSequence, 1);
        AbstractC07530Bg.A00(this).Bae(charSequence, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0015  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zA05;
        int iA05 = C0DX.A05(2134529245);
        Object obj = this.A00;
        if (obj instanceof C125665vm) {
            zA05 = ((C125665vm) obj).A05(motionEvent);
            if (!zA05) {
                zA05 = super.onTouchEvent(motionEvent);
            }
        } else if (obj instanceof ArrayList) {
            AbstractList abstractList = (AbstractList) obj;
            int size = abstractList.size();
            for (int i = 0; i < size; i++) {
                zA05 = ((C125665vm) abstractList.get(i)).A05(motionEvent);
                if (zA05) {
                    break;
                }
            }
            zA05 = super.onTouchEvent(motionEvent);
        }
        C0DX.A0B(358378038, iA05);
        return zA05;
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC43441vY.A0B);
        A00(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public BetterTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BetterTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0B, i, 0);
        A00(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}
