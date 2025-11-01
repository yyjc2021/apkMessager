package com.facebook.messaging.montage.viewer.progressindicator;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$color.C01872;
import com.google.common.base.Preconditions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC49292Ff;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RU;
import p000X.C113475Ty;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C36458HTw;
import p000X.C36512HWo;
import p000X.C36896Hf6;
import p000X.C39045IfH;
import p000X.C43462Kfr;
import p000X.C865641e;
import p000X.InterfaceC44296KuH;
import p000X.InterfaceC44297KuI;

/* loaded from: classes8.dex */
public final class MontageProgressIndicatorView extends View {
    public float A00;
    public long A01;
    public ValueAnimator A02;
    public InterfaceC44296KuH A03;
    public InterfaceC44297KuI A04;
    public boolean A05;
    public int A06;
    public int A07;
    public final C273418w A08;
    public final C113475Ty A09;
    public final int A0A;
    public final AnimatorListenerAdapter A0B;
    public final Paint A0C;
    public final Paint A0D;
    public final Paint A0E;
    public final boolean A0F;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false, false);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(MontageProgressIndicatorView montageProgressIndicatorView, long j) {
        montageProgressIndicatorView.A04();
        long j2 = montageProgressIndicatorView.A01;
        float f = j2 == 0 ? 0.0f : 1.0f - (j / j2);
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        AbstractC36436HSr.A1X(fArrA1Y, f, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        valueAnimatorOfFloat.setDuration(j);
        AbstractC36437HSs.A1B(valueAnimatorOfFloat);
        C36458HTw.A03(valueAnimatorOfFloat, montageProgressIndicatorView, 21);
        valueAnimatorOfFloat.addListener(montageProgressIndicatorView.A0B);
        C0ID.A00(valueAnimatorOfFloat);
        montageProgressIndicatorView.A02 = valueAnimatorOfFloat;
    }

    public final void A01() {
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void A02() {
        if (this.A02 != null) {
            A04();
        }
        this.A00 = 0.0f;
        invalidate();
    }

    public final void A03() {
        if (this.A01 < 0) {
            throw AnonymousClass001.A0P("setTotalDuration is not called yet");
        }
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator == null) {
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            // fill-array-data instruction
            fArrA1Y[0] = 0.0f;
            fArrA1Y[1] = 1.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
            valueAnimatorOfFloat.setDuration(this.A01);
            AbstractC36437HSs.A1B(valueAnimatorOfFloat);
            C36458HTw.A03(valueAnimatorOfFloat, this, 22);
            valueAnimatorOfFloat.addListener(this.A0B);
            this.A02 = valueAnimatorOfFloat;
        } else {
            if (valueAnimator.isStarted()) {
                return;
            }
            ValueAnimator valueAnimator2 = this.A02;
            if (valueAnimator2 != null) {
                valueAnimator2.setCurrentPlayTime((long) (this.A01 * this.A00));
            }
        }
        ValueAnimator valueAnimator3 = this.A02;
        if (valueAnimator3 != null) {
            C0ID.A00(valueAnimator3);
        }
    }

    public final void A04() {
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void A05(float f) {
        if (this.A02 != null) {
            A04();
        }
        if (this.A00 != f) {
            this.A00 = f;
            InterfaceC44296KuH interfaceC44296KuH = this.A03;
            if (interfaceC44296KuH != null) {
                long j = this.A01;
                interfaceC44296KuH.Ca9((long) (f * j), j);
            }
            invalidate();
        }
    }

    public final void A06(long j) {
        boolean zA1S = C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1)));
        C36512HWo c36512HWo = C36512HWo.A00;
        if (!zA1S) {
            Preconditions.checkArgument(zA1S, c36512HWo);
            throw C0RU.createAndThrow();
        }
        if (this.A02 != null) {
            A04();
        }
        this.A01 = j;
    }

    public final void A07(long j) {
        if (this.A01 < 0) {
            throw AnonymousClass001.A0P(AbstractC22351AkC.A00(367));
        }
        Preconditions.checkArgument(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))), C43462Kfr.A00);
        long j2 = this.A01;
        if (j > j2) {
            C18960nH.A0N("MontageProgressIndicatorView", "Attempted to start indicator at time (%d) greater than total duration (%d)", AbstractC93754aD.A1a(j, j2));
            j = this.A01;
        }
        A00(this, j);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Paint paint = this.A0E;
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        float fA04 = AbstractC36435HSq.A04(this);
        float f2 = fA04 / this.A06;
        float f3 = (((float) this.A09.A09.A00) * fA04) + strokeWidth;
        float f4 = 2.0f * strokeWidth;
        float f5 = this.A0A;
        float f6 = ((f3 + f2) - f4) - f5;
        Context context = getContext();
        AbstractC165637oT.A12(context);
        if (!AbstractC49292Ff.A00(context) || C18N.A1X(C1CO.A08(), 36323337286275211L)) {
            f = f3;
            f3 = f6;
        } else {
            f = f6;
        }
        float f7 = ((f3 - f) * this.A00) + f;
        int i = this.A06;
        for (int i2 = 0; i2 < i; i2++) {
            float f8 = strokeWidth + ((i2 / this.A06) * fA04);
            canvas.drawLine(f8, strokeWidth, ((f8 + f2) - f4) - f5, strokeWidth, paint);
        }
        if (this.A0F) {
            canvas.drawLine(f, strokeWidth, f3, strokeWidth, this.A0D);
        } else {
            int i3 = this.A07;
            for (int i4 = 0; i4 < i3; i4++) {
                AbstractC165637oT.A12(context);
                float f9 = strokeWidth + ((((!AbstractC49292Ff.A00(context) || C18N.A1X(C1CO.A08(), 36323337286275211L)) ? i4 : (this.A06 - i4) - 1) / this.A06) * fA04);
                canvas.drawLine(f9, strokeWidth, ((f9 + f2) - f4) - f5, strokeWidth, this.A0C);
            }
        }
        canvas.drawLine(f, strokeWidth, f7, strokeWidth, this.A0C);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1556248443);
        float f = i2;
        this.A0E.setStrokeWidth(f);
        this.A0D.setStrokeWidth(f);
        this.A0C.setStrokeWidth(f);
        C0DX.A0C(1866224299, iA06);
    }

    public final void setPosition(int i, int i2) {
        if (this.A07 == i && this.A06 == i2) {
            return;
        }
        if (i2 <= 0) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        if (i < 0 || i >= i2) {
            Preconditions.checkElementIndex(i, i2);
        }
        if (this.A02 != null) {
            A04();
        }
        this.A07 = i;
        this.A06 = i2;
        invalidate();
        this.A09.A07(i / i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context) {
        this(context, null, 0, false, false);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, z, false);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context, AttributeSet attributeSet, int i, boolean z, boolean z2) {
        int i2;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0F = z2;
        this.A08 = C273318u.A00(49282);
        Paint paintA0V = AbstractC36435HSq.A0V(5);
        this.A0C = paintA0V;
        C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(this.A08);
        c113475TyA0a.A09(C865641e.A01());
        c113475TyA0a.A05 = true;
        c113475TyA0a.A06(0.0d);
        c113475TyA0a.A02();
        c113475TyA0a.A0A(new C39045IfH(this, 2));
        this.A09 = c113475TyA0a;
        this.A0B = new C36896Hf6((Object) this, 13);
        AbstractC36435HSq.A1Q(paintA0V);
        paintA0V.setStrokeCap(Paint.Cap.ROUND);
        Paint paint = new Paint(paintA0V);
        this.A0D = paint;
        Paint paint2 = new Paint(paintA0V);
        this.A0E = paint2;
        AbstractC36436HSr.A0w(context, paint2, C01872._name_removed__res_0x7f180072);
        if (z) {
            paintA0V.setColor(-16777216);
            i2 = C01872._name_removed__res_0x7f180303;
        } else {
            paintA0V.setColor(-1);
            i2 = C01872._name_removed__res_0x7f1801fb;
        }
        AbstractC36436HSr.A0w(context, paint, i2);
        this.A0A = AbstractC36436HSr.A09(getResources());
    }

    public /* synthetic */ MontageProgressIndicatorView(Context context, AttributeSet attributeSet, int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, false);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context, boolean z, boolean z2) {
        this(context, null, 0, z, z2);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageProgressIndicatorView(Context context, boolean z) {
        this(context, null, 0, z, false);
        C24750yX.A0G(context, 1);
    }
}
