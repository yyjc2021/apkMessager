package com.facebook.payments.p093ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C1D3;
import p000X.HTK;
import p000X.TKS;

/* loaded from: classes8.dex */
public class DollarIconEditText extends FbEditText {
    public float A00;
    public Boolean A01;
    public String A02;
    public String A03;
    public int A04;
    public C1D3 A05;
    public final Paint A06;

    public DollarIconEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A06 = HTK.A04(this);
        A00();
    }

    private void A00() {
        this.A05 = AbstractC36440HSv.A0J();
        setIncludeFontPadding(false);
        setGravity(getGravity() | 48);
        setWillNotDraw(false);
        setCompoundDrawablePadding(AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f19000d));
        Paint paint = this.A06;
        AbstractC36435HSq.A1R(paint);
        paint.setTypeface(getTypeface());
        Context context = getContext();
        AbstractC93744aC.A17(context);
        A01(this);
        setColor(context.getColor(C01872._name_removed__res_0x7f1800da));
    }

    public static void A01(DollarIconEditText dollarIconEditText) {
        dollarIconEditText.A01 = null;
        dollarIconEditText.A06.setTextAlign(dollarIconEditText.A02() ? Paint.Align.LEFT : Paint.Align.RIGHT);
    }

    private boolean A02() {
        Boolean boolValueOf = this.A01;
        if (boolValueOf == null) {
            C1D3 c1d3 = this.A05;
            Preconditions.checkNotNull(c1d3);
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(c1d3.A04());
            currencyInstance.setCurrency(Currency.getInstance(this.A02));
            boolean z = false;
            if (currencyInstance instanceof DecimalFormat) {
                DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
                if (decimalFormat.format(1.23d).indexOf(decimalFormat.getDecimalFormatSymbols().getCurrencySymbol()) != 0) {
                    z = true;
                }
            }
            boolValueOf = Boolean.valueOf(z);
            this.A01 = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public void A03(String str) {
        setText(str.replaceFirst("^\\s*(.*?)\\s*$", "$1"));
        invalidate();
    }

    public void A04(String str) {
        this.A02 = str;
        this.A03 = TKS.A00(str);
        AbstractC36439HSu.A1A(this);
        A01(this);
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        return getCompoundDrawablePadding() + ((int) this.A06.measureText(this.A03));
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        return getCompoundPaddingLeft();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float textSize = getTextSize();
        float f = 0.07f * textSize;
        float f2 = textSize * this.A00;
        Paint paint = this.A06;
        paint.setTextSize(f2);
        AbstractC36439HSu.A1A(this);
        canvas.drawText(this.A03, A02() ? (getWidth() - getCompoundPaddingLeft()) + f : getCompoundPaddingLeft() - f, this.A04 + f2, paint);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isEnabled()) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        accessibilityNodeInfo.setText(AnonymousClass001.A0b(getText(), sbA0k));
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iA06 = C0DX.A06(-583697950);
        this.A06.setTextSize(getTextSize() * this.A00);
        super.onMeasure(i, i2);
        C0DX.A0C(-1858838094, iA06);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        setSelection(AbstractC22356AkH.A0p(this).equals(ConstantsKt.CAMERA_ID_FRONT) ? 0 : AbstractC36437HSs.A0J(this));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(894761649);
        this.A04 = i2 - ((int) getTextSize());
        C0DX.A0C(-339760705, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1808876007);
        boolean zOnTouchEvent = isFocusable() ? super.onTouchEvent(motionEvent) : false;
        C0DX.A0B(-859025028, iA05);
        return zOnTouchEvent;
    }

    public void setColor(int i) {
        this.A06.setColor(i);
        setTextColor(i);
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.A06.setColor(i);
    }

    public DollarIconEditText(Context context) {
        super(context);
        this.A06 = HTK.A04(this);
        A00();
    }

    public DollarIconEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A06 = HTK.A04(this);
        A00();
    }
}
