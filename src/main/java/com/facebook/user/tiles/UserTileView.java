package com.facebook.user.tiles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Preconditions;
import p000X.AbstractC121705oC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C271918d;
import p000X.C2I4;
import p000X.C53472Zx;
import p000X.C53512a1;
import p000X.C53612aB;
import p000X.C53622aC;
import p000X.C53872ab;
import p000X.ECG;
import p000X.EnumC22631Aot;
import p000X.EnumC51172Oe;
import p000X.EnumC53562a6;
import p000X.J0V;

/* loaded from: classes8.dex */
public class UserTileView extends View {
    public C0M4 A00;
    public boolean A01;

    public UserTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(attributeSet, i);
    }

    private void A00(AttributeSet attributeSet, int i) {
        Context context = getContext();
        this.A00 = AbstractC22352AkD.A0J(context, 16802);
        C53872ab c53872ab = new C53872ab(context, attributeSet, i);
        c53872ab.A02 = EnumC53562a6.TWO_LETTER;
        int i2 = EnumC22631Aot.TERTIARY.colorInt;
        Paint paint = c53872ab.A07;
        paint.setColor(i2);
        paint.setTypeface(C2I4.A02.A00(context));
        C53872ab.A00(c53872ab);
        C53472Zx c53472Zx = (C53472Zx) ECG.A0t(this.A00);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A07, i, 0);
        C53622aC c53622aCA00 = AbstractC121705oC.A00(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        c53622aCA00.A00(EnumC51172Oe.A0c, C01892.m4_sms_badge_10);
        c53472Zx.A0A(context, attributeSet, new C53612aB(c53622aCA00), c53872ab, i);
        ((C53472Zx) ECG.A0t(this.A00)).A04.setCallback(this);
        setForeground(null);
    }

    public void A01(int i) {
        ((C53472Zx) ECG.A0t(this.A00)).A06(i);
    }

    public void A02(Canvas canvas, Drawable drawable) {
        if (this.A01) {
            C0M4 c0m4 = this.A00;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            C53472Zx c53472Zx = (C53472Zx) c0m4.get();
            int width = getWidth();
            int height = getHeight();
            c53472Zx.A04.setBounds(getPaddingLeft(), getPaddingTop(), width - getPaddingRight(), height - getPaddingBottom());
            Drawable drawable2 = c53472Zx.A03;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, width, height);
            }
            this.A01 = false;
        }
        drawable.draw(canvas);
    }

    public void A03(C53512a1 c53512a1) {
        C0M4 c0m4 = this.A00;
        if (c0m4 != null) {
            ((C53472Zx) c0m4.get()).A0B(c53512a1);
        } else {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0M4 c0m4 = this.A00;
        if (c0m4 != null) {
            AbstractC36436HSr.A16(((C53472Zx) c0m4.get()).A04, this);
        } else {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        C0M4 c0m4 = this.A00;
        if (c0m4 != null) {
            ((C53472Zx) c0m4.get()).A04.jumpToCurrentState();
        } else {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1191906781);
        super.onAttachedToWindow();
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
        ((C53472Zx) c0m4.get()).A04();
        C0DX.A0C(-2047012735, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-968442284);
        ((C53472Zx) ECG.A0t(this.A00)).A05();
        super.onDetachedFromWindow();
        C0DX.A0C(-2096068858, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C0M4 c0m4 = this.A00;
        if (c0m4 != null) {
            A02(canvas, ((C53472Zx) c0m4.get()).A04);
        } else {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A01 = true;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C0M4 c0m4 = this.A00;
        if (c0m4 != null) {
            if (c0m4.get() != null) {
                c0m4 = this.A00;
                if (c0m4 != null) {
                    if (drawable == ((C53472Zx) c0m4.get()).A04) {
                        return true;
                    }
                }
            }
            return super.verifyDrawable(drawable);
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    public UserTileView(Context context) {
        super(context);
        A00(null, 0);
    }

    public UserTileView(Context context, boolean z, C53612aB c53612aB, int i, Drawable drawable, boolean z2, float f, int i2, C53872ab c53872ab) {
        super(context);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 16802);
        this.A00 = c271918dA0J;
        ((C53472Zx) c271918dA0J.get()).A09(getContext(), null, drawable, c53612aB, c53872ab, f, i2, i, z, z2);
        ((C53472Zx) ECG.A0t(this.A00)).A04.setCallback(this);
    }

    public UserTileView(Context context, J0V j0v) {
        super(context);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 16802);
        this.A00 = c271918dA0J;
        c271918dA0J.get();
        throw AnonymousClass001.A0R("asCircle");
    }

    public UserTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(attributeSet, 0);
    }
}
