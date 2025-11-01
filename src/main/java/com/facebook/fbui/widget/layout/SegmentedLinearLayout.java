package com.facebook.fbui.widget.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC43441vY;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public class SegmentedLinearLayout extends CustomLinearLayout {
    public int A00;
    public int A01;
    public Drawable A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public final Rect A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A07 = AbstractC36435HSq.A0Y();
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A27);
        A0I(typedArrayA0H.getDrawable(0));
        this.A06 = typedArrayA0H.getInt(5, 0);
        int dimensionPixelSize = typedArrayA0H.getDimensionPixelSize(1, 0);
        this.A01 = typedArrayA0H.hasValue(3) ? typedArrayA0H.getDimensionPixelSize(3, 0) : dimensionPixelSize;
        this.A00 = typedArrayA0H.hasValue(2) ? typedArrayA0H.getDimensionPixelSize(2, 0) : dimensionPixelSize;
        this.A04 = typedArrayA0H.getDimensionPixelSize(4, 0);
        typedArrayA0H.recycle();
    }

    private final void A00(Canvas canvas, int i) {
        Rect rect;
        int iA0G;
        int iA0G2;
        int iA07;
        if (this.A05 > 0) {
            rect = this.A07;
            iA0G = AbstractC36435HSq.A0G(AbstractC36440HSv.A07(this, getWidth()), this.A05, getPaddingLeft());
            iA0G2 = getWidth();
            iA07 = (AbstractC36440HSv.A07(this, getWidth()) - this.A05) / 2;
        } else {
            boolean zA1O = AnonymousClass001.A1O(getLayoutDirection());
            rect = this.A07;
            int paddingLeft = getPaddingLeft();
            if (zA1O) {
                iA0G = paddingLeft + this.A01;
                iA0G2 = AbstractC36438HSt.A0G(this);
                iA07 = this.A00;
            } else {
                iA0G = paddingLeft + this.A00;
                iA0G2 = AbstractC36438HSt.A0G(this);
                iA07 = this.A01;
            }
        }
        rect.set(iA0G, i, iA0G2 - iA07, A0F() + i);
        Drawable drawable = this.A02;
        if (drawable != null) {
            if (!(drawable instanceof ColorDrawable)) {
                drawable.setBounds(rect);
                drawable.draw(canvas);
            } else {
                canvas.save();
                canvas.clipRect(rect);
                drawable.draw(canvas);
                canvas.restore();
            }
        }
    }

    private final void A01(Canvas canvas, int i) {
        int iA0G;
        int iA0F;
        int iA0F2;
        int iA05;
        int i2 = this.A03;
        Rect rect = this.A07;
        int paddingTop = getPaddingTop();
        if (i2 > 0) {
            iA0G = AbstractC36435HSq.A0G(AbstractC36439HSu.A05(this), this.A03, paddingTop);
            iA0F = A0F() + i;
            iA0F2 = AbstractC36438HSt.A0F(this);
            iA05 = (AbstractC36439HSu.A05(this) - this.A03) / 2;
        } else {
            iA0G = paddingTop + this.A01;
            iA0F = A0F() + i;
            iA0F2 = AbstractC36438HSt.A0F(this);
            iA05 = this.A00;
        }
        rect.set(i, iA0G, iA0F, iA0F2 - iA05);
        Drawable drawable = this.A02;
        if (drawable != null) {
            if (!(drawable instanceof ColorDrawable)) {
                drawable.setBounds(rect);
                drawable.draw(canvas);
            } else {
                canvas.save();
                canvas.clipRect(rect);
                drawable.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final int A0F() {
        int orientation = getOrientation();
        int i = this.A04;
        return orientation == 1 ? i <= 0 ? this.A03 : i : i <= 0 ? this.A05 : i;
    }

    public final void A0G(int i) {
        if (this.A04 != i) {
            this.A04 = i;
            requestLayout();
            invalidate();
        }
    }

    public final void A0H(int i) {
        if (this.A06 != i) {
            this.A06 = i;
            requestLayout();
            invalidate();
        }
    }

    public final void A0I(Drawable drawable) {
        if (this.A02 != drawable) {
            this.A02 = drawable;
            if (drawable != null) {
                this.A05 = drawable.getIntrinsicWidth();
                this.A03 = drawable.getIntrinsicHeight();
            } else {
                this.A03 = 0;
                this.A05 = 0;
            }
            setWillNotDraw(this.A02 == null);
            requestLayout();
            invalidate();
        }
    }

    public final boolean A0J(int i) {
        int i2;
        if (i == 0) {
            i2 = this.A06 & 1;
        } else {
            if (i != getChildCount()) {
                if ((this.A06 & 2) != 0) {
                    for (int i3 = i - 1; -1 < i3; i3--) {
                        if (AbstractC36437HSs.A0I(this, i3) == 8) {
                        }
                    }
                }
            }
            i2 = this.A06 & 4;
        }
        return i2 != 0;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC93754aD.A1K(view, layoutParams);
        if (!(layoutParams instanceof LinearLayout.LayoutParams)) {
            super.addView(view, i, layoutParams);
            return;
        }
        if (((LinearLayout.LayoutParams) layoutParams).weight > 0.0f) {
            if (getOrientation() == 0 && layoutParams.width == 0) {
                layoutParams.width = 1;
            } else if (getOrientation() == 1 && layoutParams.height == 0) {
                layoutParams.height = 1;
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1792174890);
        C24750yX.A0G(view, 0);
        if (this.A02 != null) {
            int iIndexOfChild = indexOfChild(view);
            int childCount = getChildCount();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) AbstractC36437HSs.A0Y(view);
            int iA0F = A0F();
            if (getOrientation() == 1) {
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
                if (A0J(iIndexOfChild)) {
                    marginLayoutParams.topMargin = iA0F;
                }
                if (iIndexOfChild == childCount - 1 && A0J(childCount)) {
                    marginLayoutParams.bottomMargin = iA0F;
                }
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                boolean zA1O = AnonymousClass001.A1O(getLayoutDirection());
                boolean zA0J = A0J(iIndexOfChild);
                if (zA1O) {
                    if (zA0J) {
                        marginLayoutParams.leftMargin = iA0F;
                    }
                    if (iIndexOfChild == childCount - 1 && A0J(childCount)) {
                        marginLayoutParams.rightMargin = iA0F;
                    }
                } else {
                    if (zA0J) {
                        marginLayoutParams.rightMargin = iA0F;
                    }
                    if (iIndexOfChild == childCount - 1 && A0J(childCount)) {
                        marginLayoutParams.leftMargin = iA0F;
                    }
                }
            }
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
        C0DX.A0C(1233859154, iA06);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (this.A02 != null) {
            int orientation = getOrientation();
            int childCount = getChildCount();
            if (orientation == 1) {
                for (int i = 0; i < childCount; i++) {
                    View viewA0L = AbstractC36436HSr.A0L(i, this);
                    if (viewA0L.getVisibility() != 8 && A0J(i)) {
                        A00(canvas, viewA0L.getTop() - ((ViewGroup.MarginLayoutParams) AbstractC36437HSs.A0Y(viewA0L)).topMargin);
                    }
                }
                if (A0J(childCount)) {
                    A00(canvas, AbstractC36436HSr.A0L(childCount - 1, this).getBottom());
                    return;
                }
                return;
            }
            boolean zA1O = AnonymousClass001.A1O(getLayoutDirection());
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewA0L2 = AbstractC36436HSr.A0L(i2, this);
                if (viewA0L2.getVisibility() != 8 && A0J(i2)) {
                    A01(canvas, zA1O ? viewA0L2.getLeft() - ((ViewGroup.MarginLayoutParams) AbstractC36437HSs.A0Y(viewA0L2)).leftMargin : viewA0L2.getRight());
                }
            }
            if (A0J(childCount)) {
                View viewA0L3 = AbstractC36436HSr.A0L(childCount - 1, this);
                A01(canvas, zA1O ? viewA0L3.getRight() : viewA0L3.getLeft());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentedLinearLayout(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SegmentedLinearLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
