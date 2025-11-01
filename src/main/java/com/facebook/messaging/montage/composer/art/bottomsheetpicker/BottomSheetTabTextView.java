package com.facebook.messaging.montage.composer.art.bottomsheetpicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC18590mV;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class BottomSheetTabTextView extends BetterTextView {
    public float A00;
    public float A01;
    public Paint A02;
    public Rect A03;
    public RectF A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetTabTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = new Rect();
        this.A04 = new RectF();
        this.A02 = new Paint(1);
        A00();
    }

    private final void A00() {
        this.A03 = AbstractC36435HSq.A0Y();
        this.A04 = AbstractC36435HSq.A0a();
        AbstractC36436HSr.A0w(getContext(), this.A02, C01872._name_removed__res_0x7f18006f);
        Resources resources = getResources();
        this.A00 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
        this.A01 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190004);
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        boolean zIsSelected = isSelected();
        Context context = getContext();
        if (zIsSelected) {
            AbstractC36439HSu.A0z(context, this, C01872._name_removed__res_0x7f180070);
            String string = getText().toString();
            getPaint().getTextBounds(string, 0, AbstractC22358AkJ.A06(string), this.A03);
            float fMeasureText = getPaint().measureText(string);
            float fA00 = AbstractC36436HSr.A00(AbstractC36435HSq.A04(this), fMeasureText);
            float baseline = getBaseline() - this.A03.height();
            float f = this.A00;
            this.A04.set(AbstractC18590mV.A00(fA00 - f, 0.0f, AbstractC36435HSq.A04(this)), AbstractC18590mV.A00(baseline - this.A01, 0.0f, AbstractC36435HSq.A05(this)), AbstractC18590mV.A00(fA00 + fMeasureText + f, 0.0f, AbstractC36435HSq.A04(this)), AbstractC18590mV.A00(getBaseline() + this.A01, 0.0f, AbstractC36435HSq.A05(this)));
            canvas.drawRoundRect(this.A04, 49.0f, 49.0f, this.A02);
        } else {
            AbstractC36439HSu.A0z(context, this, C01872._name_removed__res_0x7f180071);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetTabTextView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A03 = new Rect();
        this.A04 = new RectF();
        this.A02 = new Paint(1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetTabTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A03 = new Rect();
        this.A04 = new RectF();
        this.A02 = new Paint(1);
        A00();
    }
}
