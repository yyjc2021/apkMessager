package com.facebook.widget.tiles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.common.base.Preconditions;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C36492HVl;
import p000X.InterfaceC78183kB;

@Deprecated
/* loaded from: classes8.dex */
public class ThreadTileView extends View {
    public int A00;
    public Rect A01;
    public C36492HVl A02;

    public ThreadTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(attributeSet, i);
    }

    private void A00(AttributeSet attributeSet, int i) {
        Context context = getContext();
        this.A02 = (C36492HVl) AbstractC272018e.A07(context, 114758);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2V);
        this.A00 = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl != null) {
            c36492HVl.A07(context, attributeSet, i);
            c36492HVl = this.A02;
            if (c36492HVl != null) {
                c36492HVl.A06.setCallback(this);
                setForeground(null);
                return;
            }
        }
        Preconditions.checkNotNull(c36492HVl);
        throw C0RU.createAndThrow();
    }

    public void A01(InterfaceC78183kB interfaceC78183kB) {
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        c36492HVl.A0A = interfaceC78183kB;
        C36492HVl.A02(c36492HVl);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl != null) {
            AbstractC36436HSr.A16(c36492HVl.A06, this);
        } else {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl != null) {
            c36492HVl.A06.jumpToCurrentState();
        } else {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(535262951);
        super.onAttachedToWindow();
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        if (c36492HVl.A0D) {
            c36492HVl.A0D = false;
            c36492HVl.A0I.Cm1();
            C36492HVl.A02(c36492HVl);
        }
        C0DX.A0C(360067833, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(818005512);
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        if (!c36492HVl.A0D) {
            c36492HVl.A0D = true;
            for (int i = 0; i < c36492HVl.A0E.length; i++) {
                C36492HVl.A04(c36492HVl, i);
            }
            c36492HVl.A0I.DGl();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(-1335390307, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl != null) {
            c36492HVl.A06.draw(canvas);
        } else {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        super.onLayout(z, i, i2, i3, i4);
        Rect rectA0Y = this.A01;
        if (rectA0Y == null) {
            rectA0Y = AbstractC36435HSq.A0Y();
            this.A01 = rectA0Y;
        }
        C36492HVl c36492HVl = this.A02;
        Preconditions.checkNotNull(c36492HVl);
        int i8 = c36492HVl.A03;
        int width = getWidth();
        int height = getHeight();
        int iA0J = AbstractC36438HSt.A0J(this, width);
        int iA0I = AbstractC36438HSt.A0I(this, height);
        int i9 = this.A00;
        int i10 = i9 & 7;
        int i11 = 0;
        if (i10 != 1) {
            i6 = iA0J - i8;
            i5 = 0;
            if (i10 != 5) {
                i5 = i6;
                i6 = 0;
            }
        } else {
            i5 = (iA0J - i8) / 2;
            i6 = i5;
        }
        int i12 = i9 & 112;
        if (i12 != 16) {
            i7 = iA0I - i8;
            if (i12 == 80) {
                i11 = i7;
                i7 = 0;
            }
        } else {
            i11 = (iA0I - i8) / 2;
            i7 = i11;
        }
        rectA0Y.set(getPaddingLeft() + i6, getPaddingTop() + i11, width - (getPaddingRight() + i5), height - (getPaddingBottom() + i7));
        Rect rect = this.A01;
        C36492HVl c36492HVl2 = this.A02;
        Preconditions.checkNotNull(c36492HVl2);
        int width2 = getWidth();
        int height2 = getHeight();
        c36492HVl2.A06.setBounds(rect);
        Drawable drawable = c36492HVl2.A05;
        if (drawable != null) {
            drawable.setBounds(0, 0, width2, height2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        int i3 = c36492HVl.A03;
        setMeasuredDimension(View.resolveSize(i3, i), View.resolveSize(i3, i2));
    }

    public void setOpacity(int i) {
        C36492HVl c36492HVl = this.A02;
        Preconditions.checkNotNull(c36492HVl);
        c36492HVl.A06.setAlpha(i);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C36492HVl c36492HVl = this.A02;
        if (c36492HVl != null) {
            return drawable == c36492HVl.A06 || super.verifyDrawable(drawable);
        }
        Preconditions.checkNotNull(c36492HVl);
        throw C0RU.createAndThrow();
    }

    public ThreadTileView(Context context) {
        super(context);
        A00(null, 0);
    }

    public ThreadTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(attributeSet, 0);
    }
}
