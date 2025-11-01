package com.facebook.widget.framerateprogressbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC47518Mjg;
import p000X.AnonymousClass001;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1Vd;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27851Bg;
import p000X.C47856MpR;
import p000X.O9A;

/* loaded from: classes9.dex */
public final class FrameRateProgressBar extends ProgressBar {
    public long A00;
    public boolean A01;
    public final C47856MpR A02;
    public final C27851Bg A03;
    public final Runnable A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameRateProgressBar(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public static final void A00(FrameRateProgressBar frameRateProgressBar) {
        super.postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public void postInvalidateOnAnimation() {
        if (!this.A01) {
            super.postInvalidateOnAnimation();
            return;
        }
        Runnable runnable = this.A04;
        removeCallbacks(runnable);
        postDelayed(runnable, this.A00);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameRateProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = (C47856MpR) C272118f.A01(132862);
        C27851Bg c27851Bg = (C27851Bg) C272118f.A01(131228);
        this.A03 = c27851Bg;
        this.A00 = 150L;
        this.A04 = new O9A(this);
        if (c27851Bg != null) {
            if (c27851Bg.A08() == 1) {
                C47856MpR c47856MpR = this.A02;
                if (c47856MpR != null) {
                    if (c47856MpR.A00 == -1) {
                        C1BN.A09();
                        c47856MpR.A00 = C1Vd.A00(AbstractC47518Mjg.A00, C1CO.A08(), 60);
                    }
                    int i2 = c47856MpR.A00;
                    if (i2 != 60 && i2 > 0) {
                        this.A01 = true;
                        this.A00 = 1000 / i2;
                        return;
                    }
                    return;
                }
                throw AnonymousClass001.A0O();
            }
            return;
        }
        throw AnonymousClass001.A0O();
    }

    public /* synthetic */ FrameRateProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameRateProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
