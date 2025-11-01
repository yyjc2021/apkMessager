package com.facebook.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.systrace.Systrace;
import p000X.AbstractC10760Rg;
import p000X.AbstractC34521e6;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C74553bN;

/* loaded from: classes2.dex */
public class CustomLinearLayout extends FbLinearLayout {
    public int A00;
    public Drawable A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    public CustomLinearLayout(Context context) {
        super(context);
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = true;
        this.A06 = true;
    }

    private void A00(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0S, i, 0);
            this.A04 = AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 0);
            typedArrayObtainStyledAttributes.recycle();
            String str = this.A04;
            if (str != null) {
                this.A03 = AbstractC10760Rg.A0Z(str, ".onMeasure");
                this.A02 = AbstractC10760Rg.A0Z(str, ".onLayout");
            }
        }
    }

    public void A0E(int i) {
        Systrace.A0F(32L);
        this.A00 = i;
        String strA00 = this.A04;
        if (strA00 == null) {
            strA00 = AbstractC34521e6.A00(getClass());
        }
        Context context = getContext();
        if (context == null || context.getResources() == null) {
            C02M.A07("%s.setContentView", strA00, 1504134084);
        } else {
            C02M.A04(strA00, context.getResources().getResourceName(i), "%s.setContentView(%s)", 1369981503);
        }
        try {
            try {
                LayoutInflater.from(context).inflate(i, this);
                C02M.A00(-794293868);
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A00);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A00);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            C02M.A00(1363444684);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (RuntimeException | StackOverflowError e) {
            C74553bN.A01(this, e, this.A00);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        if (this.A06) {
            super.dispatchRestoreInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        if (this.A06) {
            super.dispatchSaveInstanceState(sparseArray);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.A01;
        if (drawable != null) {
            if (this.A05) {
                this.A05 = false;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            }
            this.A01.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A01;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.A01.setState(getDrawableState());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        String str = this.A02;
        if (str != null) {
            C02M.A05(str, 1897558862);
        }
        try {
            try {
                super.onLayout(z, i, i2, i3, i4);
                if (str != null) {
                    C02M.A00(-1135152635);
                }
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A00);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A00);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (str != null) {
                C02M.A00(-1357054523);
            }
            throw th;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        String str = this.A03;
        if (str != null) {
            C02M.A05(str, -148907672);
        }
        try {
            try {
                super.onMeasure(i, i2);
                if (str != null) {
                    C02M.A00(-441725254);
                }
            } catch (RuntimeException e) {
                C74553bN.A01(this, e, this.A00);
                throw C0RU.createAndThrow();
            } catch (StackOverflowError e2) {
                C74553bN.A01(this, e2, this.A00);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (str != null) {
                C02M.A00(420976946);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1915595218);
        super.onSizeChanged(i, i2, i3, i4);
        this.A05 = true;
        C0DX.A0C(454517865, iA06);
    }

    @Override // android.view.View
    public void restoreHierarchyState(SparseArray sparseArray) {
        try {
            super.dispatchRestoreInstanceState(sparseArray);
        } catch (RuntimeException e) {
            C74553bN.A01(this, e, this.A00);
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.view.View
    public void saveHierarchyState(SparseArray sparseArray) {
        super.dispatchSaveInstanceState(sparseArray);
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.A01;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.A01);
            }
            this.A01 = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
            } else {
                setWillNotDraw(true);
            }
            this.A05 = true;
            invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        Drawable drawable = this.A01;
        if (drawable != null) {
            drawable.setVisible(AnonymousClass001.A1O(i), false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A01;
    }

    public CustomLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = true;
        this.A06 = true;
        A00(context, attributeSet, 0);
    }

    public CustomLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = true;
        this.A06 = true;
        A00(context, attributeSet, i);
    }
}
