package com.facebook.resources.p103ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.C0CS;
import p000X.C0DX;
import p000X.InterfaceC44336Kuw;
import p000X.JFC;
import p000X.KGT;

/* loaded from: classes8.dex */
public class FbAutoFitEditTextView extends FbEditText {
    public int A00;
    public int A01;
    public Rect A02;
    public TextPaint A03;
    public final InterfaceC44336Kuw A04;

    public FbAutoFitEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A04 = new KGT(this, 1);
        A01();
    }

    private void A00() {
        Rect rect = this.A02;
        if (rect != null) {
            JFC.A00(rect, this.A03, this, this.A04, this.A00, this.A01, true);
        }
    }

    private void A01() {
        this.A02 = AbstractC36435HSq.A0Y();
        this.A03 = new TextPaint();
        this.A01 = C0CS.A02(getContext(), 8.0f);
        this.A00 = (int) getTextSize();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(2080347698);
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            A00();
        }
        C0DX.A0C(-1441602134, iA06);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        A00();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        A00();
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        this.A00 = AbstractC36438HSt.A0A(getContext(), f, i);
        A00();
    }

    public FbAutoFitEditTextView(Context context) {
        super(context);
        this.A04 = new KGT(this, 1);
        A01();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        this.A00 = (int) f;
        A00();
    }

    public FbAutoFitEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A04 = new KGT(this, 1);
        A01();
    }
}
