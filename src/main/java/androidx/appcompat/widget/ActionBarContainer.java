package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import p000X.AbstractC1072351x;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C37068Hi1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class ActionBarContainer extends FrameLayout {
    public Drawable A00;
    public Drawable A01;
    public Drawable A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public View A06;
    public View A07;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(context, attributeSet);
        C37068Hi1 c37068Hi1 = new C37068Hi1();
        c37068Hi1.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        setBackground(c37068Hi1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1072351x.A00);
        this.A00 = typedArrayObtainStyledAttributes.getDrawable(0);
        this.A02 = typedArrayObtainStyledAttributes.getDrawable(2);
        this.A05 = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id._name_removed__res_0x7f0b150b) {
            this.A03 = true;
            this.A01 = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.A03) {
            drawable = this.A00 == null ? this.A02 : drawable;
            setWillNotDraw(z);
        }
        drawable = this.A01;
        boolean z = drawable == null;
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A00;
        if (drawable != null) {
            AbstractC36438HSt.A16(drawable, this);
        }
        Drawable drawable2 = this.A02;
        if (drawable2 != null) {
            AbstractC36438HSt.A16(drawable2, this);
        }
        Drawable drawable3 = this.A01;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        AbstractC36436HSr.A16(drawable3, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.A02;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.A01;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-1241433528);
        super.onFinishInflate();
        this.A06 = findViewById(R.id._name_removed__res_0x7f0b004f);
        this.A07 = findViewById(R.id._name_removed__res_0x7f0b005e);
        C0DX.A0C(-38538374, iA06);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.A04 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z, i, i2, i3, i4);
        if (this.A03) {
            Drawable drawable = this.A01;
            if (drawable == null) {
                return;
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        } else {
            Drawable drawable2 = this.A00;
            if (drawable2 == null) {
                return;
            }
            if (this.A06.getVisibility() == 0) {
                left = this.A06.getLeft();
                top = this.A06.getTop();
                right = this.A06.getRight();
                view = this.A06;
            } else {
                View view2 = this.A07;
                if (view2 == null || view2.getVisibility() != 0) {
                    drawable2.setBounds(0, 0, 0, 0);
                } else {
                    left = this.A07.getLeft();
                    top = this.A07.getTop();
                    right = this.A07.getRight();
                    view = this.A07;
                }
            }
            drawable2.setBounds(left, top, right, view.getBottom());
        }
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (this.A06 == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.A05) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.A06 != null) {
            View.MeasureSpec.getMode(i2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(875077784);
        super.onTouchEvent(motionEvent);
        C0DX.A0B(1595383232, iA05);
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean zA1O = AnonymousClass001.A1O(i);
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setVisible(zA1O, false);
        }
        Drawable drawable2 = this.A02;
        if (drawable2 != null) {
            drawable2.setVisible(zA1O, false);
        }
        Drawable drawable3 = this.A01;
        if (drawable3 != null) {
            drawable3.setVisible(zA1O, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.A00 || this.A03) {
            return (drawable == this.A01 && this.A03) || super.verifyDrawable(drawable);
        }
        return true;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }
}
