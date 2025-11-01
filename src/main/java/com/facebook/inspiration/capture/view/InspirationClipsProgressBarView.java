package com.facebook.inspiration.capture.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;
import p000X.AbstractC81593qX;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C41601rw;
import p000X.C41738Jmj;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class InspirationClipsProgressBarView extends View {
    public float A00;
    public int A01;
    public int A02;
    public boolean A03;
    public final int A04;
    public final Paint A05;
    public final RectF A06;
    public final C41738Jmj A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationClipsProgressBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A01 = -1;
        this.A05 = AbstractC36435HSq.A0V(1);
        this.A07 = new C41738Jmj();
        this.A06 = AbstractC36435HSq.A0a();
        this.A04 = AbstractC81593qX.A04(AbstractC165607oQ.A08(this), 3.0f);
    }

    public final void A00() {
        C41738Jmj c41738Jmj = this.A07;
        List list = c41738Jmj.A01;
        synchronized (list) {
            list.clear();
            c41738Jmj.A00 = 0;
        }
        if (this.A01 >= c41738Jmj.A01()) {
            this.A01 = -1;
            this.A02 = 0;
            invalidate();
        }
        invalidate();
    }

    public final void A01() {
        C41738Jmj c41738Jmj = this.A07;
        List list = c41738Jmj.A01;
        synchronized (list) {
            if (!list.isEmpty()) {
                list.remove(AnonymousClass001.A05(list));
                C41738Jmj.A00(c41738Jmj);
            }
        }
        if (this.A01 >= c41738Jmj.A01()) {
            this.A01 = -1;
            this.A02 = 0;
            invalidate();
        }
        postInvalidate();
    }

    public final void A02(int i) {
        int i2 = (int) this.A00;
        C41738Jmj c41738Jmj = this.A07;
        int iMin = Math.min(i2 - c41738Jmj.A00, i);
        List list = c41738Jmj.A01;
        synchronized (list) {
            C18N.A1S(list, iMin);
            C41738Jmj.A00(c41738Jmj);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float fA04;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Paint paint = this.A05;
        paint.setColor(2130706432);
        RectF rectF = this.A06;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRect(rectF, paint);
        C41738Jmj c41738Jmj = this.A07;
        int i = c41738Jmj.A00;
        if (i > 0 && i <= this.A00) {
            paint.setColor(-4646872);
            rectF.set(0.0f, 0.0f, AbstractC36440HSv.A04(this, c41738Jmj.A00), getMeasuredHeight());
            canvas.drawRect(rectF, paint);
            int i2 = this.A01;
            if (i2 != -1 && i2 < c41738Jmj.A01() && this.A02 < c41738Jmj.A02(this.A01)) {
                paint.setColor(-5196872);
                int i3 = this.A01;
                if (i3 == 0) {
                    fA04 = 0.0f;
                } else {
                    int iA02 = 0;
                    for (int i4 = 0; i4 < i3; i4++) {
                        iA02 += c41738Jmj.A02(i4);
                    }
                    fA04 = AbstractC36440HSv.A04(this, iA02);
                }
                rectF.set(AbstractC36440HSv.A04(this, this.A02) + fA04, 0.0f, fA04 + AbstractC36440HSv.A04(this, c41738Jmj.A02(this.A01)), getMeasuredHeight());
                canvas.drawRect(rectF, paint);
            }
        }
        int i5 = c41738Jmj.A00;
        if (i5 <= 0 || i5 > this.A00) {
            return;
        }
        int iA01 = c41738Jmj.A01();
        int i6 = 0;
        while (i6 < iA01) {
            boolean z = i6 == c41738Jmj.A01() - 1 && this.A03;
            int iA022 = 0;
            if (i6 >= 0) {
                int i7 = 0;
                while (true) {
                    iA022 += c41738Jmj.A02(i7);
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float fA042 = AbstractC36440HSv.A04(this, iA022);
            if (!z) {
                paint.setColor(C41601rw.A02.A01(getContext()));
                float f = this.A04;
                rectF.set((fA042 - getMeasuredHeight()) + f, 0.0f, fA042 + f, getMeasuredHeight());
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, paint);
            }
            i6++;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationClipsProgressBarView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ InspirationClipsProgressBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationClipsProgressBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
