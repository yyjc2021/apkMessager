package com.facebook.messaging.montage.widget.threadmessage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.orca.R$color.C01872;
import com.facebook.user.tiles.UserTileView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C53472Zx;
import p000X.ECG;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class MontageRingUserTileView extends UserTileView {
    public int A00;
    public int A01;
    public boolean A02;
    public final int A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageRingUserTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = AbstractC36436HSr.A09(getResources());
        ((C53472Zx) ECG.A0t(super.A00)).A0C(true);
        this.A00 = context.getColor(C01872._name_removed__res_0x7f180003);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.user.tiles.UserTileView
    public void A02(Canvas canvas, Drawable drawable) {
        boolean zA0Q = C24750yX.A0Q(0, canvas, drawable);
        if (!this.A02) {
            super.A02(canvas, drawable);
            return;
        }
        if (super.A01) {
            C53472Zx c53472Zx = (C53472Zx) ECG.A0t(super.A00);
            int width = getWidth();
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            int i = this.A03 * 2;
            c53472Zx.A04.setBounds(i + paddingLeft, i + getPaddingTop(), width - (i + getPaddingRight()), height - (i + getPaddingBottom()));
            Drawable drawable2 = c53472Zx.A03;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, width, height);
            }
            super.A01 = false;
        }
        Rect rectA0J = AbstractC36436HSr.A0J((Drawable) ((C53472Zx) ECG.A0t(super.A00)).A0C);
        Paint paintA0V = AbstractC36435HSq.A0V(zA0Q ? 1 : 0);
        Paint.Style style = Paint.Style.FILL;
        paintA0V.setStyle(style);
        paintA0V.setColor(this.A01);
        canvas.drawCircle(rectA0J.centerX(), rectA0J.centerY(), AbstractC36435HSq.A0M(this), paintA0V);
        Paint paintA0V2 = AbstractC36435HSq.A0V(zA0Q ? 1 : 0);
        paintA0V2.setStyle(style);
        paintA0V2.setColor(this.A00);
        canvas.drawCircle(rectA0J.centerX(), rectA0J.centerY(), AbstractC36435HSq.A0M(this) - this.A03, paintA0V2);
        drawable.draw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int iA09 = AbstractC165627oS.A09(motionEvent, -666963760);
        if (motionEvent.getActionMasked() != 0) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 186758039;
        } else {
            if (this.A02) {
                C0DX.A0B(-1531422290, iA09);
                return true;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 750136001;
        }
        C0DX.A0B(i, iA09);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.A00 = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageRingUserTileView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageRingUserTileView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageRingUserTileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
