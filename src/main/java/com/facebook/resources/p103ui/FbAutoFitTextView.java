package com.facebook.resources.p103ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC89184Dw;
import p000X.C0CS;
import p000X.C0DX;
import p000X.InterfaceC44336Kuw;
import p000X.JFC;
import p000X.KGT;

/* loaded from: classes8.dex */
public class FbAutoFitTextView extends AbstractC89184Dw {
    public int A00;
    public InterfaceC44336Kuw A01;
    public int A02;
    public Rect A03;
    public TextPaint A04;
    public final InterfaceC44336Kuw A05;

    public FbAutoFitTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC89184Dw.A01(context, attributeSet, this);
        this.A05 = new KGT(this, 2);
        this.A01 = new KGT(this, 3);
        A02();
    }

    private void A00() {
        Rect rect = this.A03;
        if (rect != null) {
            JFC.A00(rect, this.A04, this, this.A05, this.A02, this.A00, false);
        }
    }

    private void A02() {
        this.A03 = AbstractC36435HSq.A0Y();
        this.A04 = new TextPaint();
        this.A00 = C0CS.A02(getContext(), 8.0f);
        this.A02 = (int) getTextSize();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-388708414);
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            A00();
        }
        C0DX.A0C(364400852, iA06);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        A00();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        A00();
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        this.A02 = AbstractC36438HSt.A0A(getContext(), f, i);
        A00();
    }

    public FbAutoFitTextView(Context context) {
        super(context);
        this.A05 = new KGT(this, 2);
        this.A01 = new KGT(this, 3);
        A02();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        this.A02 = (int) f;
        A00();
    }

    public FbAutoFitTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AbstractC89184Dw.A01(context, attributeSet, this);
        this.A05 = new KGT(this, 2);
        this.A01 = new KGT(this, 3);
        A02();
    }

    public FbAutoFitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC89184Dw.A01(context, attributeSet, this);
        this.A05 = new KGT(this, 2);
        this.A01 = new KGT(this, 3);
        A02();
    }
}
