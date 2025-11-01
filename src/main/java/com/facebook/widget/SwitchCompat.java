package com.facebook.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbCompoundButton;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.AbstractC125445vO;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C18O;
import p000X.C1BN;
import p000X.C37264Hm5;
import p000X.C41720JmQ;
import p000X.C42155Jya;
import p000X.InterfaceC90234Iy;

/* loaded from: classes8.dex */
public class SwitchCompat extends FbCompoundButton {
    public static final int[] A0U = {R.attr.state_checked};
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public ColorStateList A09;
    public Drawable A0A;
    public Drawable A0B;
    public TextPaint A0C;
    public TransformationMethod A0D;
    public Animation A0E;
    public CharSequence A0F;
    public CharSequence A0G;
    public float A0H;
    public float A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public Layout A0O;
    public Layout A0P;
    public boolean A0Q;
    public final Rect A0R;
    public final VelocityTracker A0S;
    public final C41720JmQ A0T;

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        Drawable drawable;
        Drawable drawable2;
        C42155Jya c42155Jya;
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i);
        this.A0S = VelocityTracker.obtain();
        this.A0R = AbstractC36435HSq.A0Y();
        TextPaint textPaint = new TextPaint(1);
        this.A0C = textPaint;
        textPaint.density = AbstractC36437HSs.A0X(this).density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2L, i, C01942._name_removed__res_0x7f1f071b);
        AbstractC93744aC.A17(context);
        C41720JmQ c41720JmQ = null;
        if (!typedArrayObtainStyledAttributes.hasValue(2) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0)) == 0) {
            drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        } else {
            c41720JmQ = new C41720JmQ(context);
            drawable = c41720JmQ.A00(resourceId2);
        }
        this.A0A = drawable;
        if (!typedArrayObtainStyledAttributes.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(11, 0)) == 0) {
            drawable2 = typedArrayObtainStyledAttributes.getDrawable(11);
        } else {
            c41720JmQ = c41720JmQ == null ? new C41720JmQ(context) : c41720JmQ;
            drawable2 = c41720JmQ.A00(resourceId);
        }
        this.A0B = drawable2;
        this.A0G = typedArrayObtainStyledAttributes.getText(0);
        this.A0F = typedArrayObtainStyledAttributes.getText(1);
        this.A0Q = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.A0N = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.A0K = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.A0L = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.A0T = c41720JmQ == null ? new C41720JmQ(context) : c41720JmQ;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2N, i, C01942._name_removed__res_0x7f1f071b);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        if (resourceId3 != 0) {
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId3, AbstractC43441vY.A2M);
            ColorStateList colorStateListA00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes3, 1);
            this.A09 = colorStateListA00 == null ? getTextColors() : colorStateListA00;
            int dimensionPixelSize = typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                TextPaint textPaint2 = this.A0C;
                if (f != textPaint2.getTextSize()) {
                    textPaint2.setTextSize(f);
                    requestLayout();
                }
            }
            if (typedArrayObtainStyledAttributes3.getBoolean(2, false)) {
                Context context2 = getContext();
                c42155Jya = new C42155Jya();
                c42155Jya.A00 = AbstractC165617oR.A0A(context2).locale;
            } else {
                c42155Jya = null;
            }
            this.A0D = c42155Jya;
            typedArrayObtainStyledAttributes3.recycle();
        }
        typedArrayObtainStyledAttributes2.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A08 = viewConfiguration.getScaledTouchSlop();
        this.A01 = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
        setClickable(true);
    }

    private int A00() {
        int i;
        float f = getLayoutDirection() == 1 ? 1.0f - this.A00 : this.A00;
        Drawable drawable = this.A0B;
        if (drawable != null) {
            Rect rect = this.A0R;
            drawable.getPadding(rect);
            i = ((this.A05 - this.A06) - rect.left) - rect.right;
        } else {
            i = 0;
        }
        return AbstractC36436HSr.A05(f, i);
    }

    private StaticLayout A01(CharSequence charSequence) {
        CharSequence transformation = charSequence;
        if (charSequence == null) {
            transformation = "";
        }
        TransformationMethod transformationMethod = this.A0D;
        if (transformationMethod != null) {
            transformation = transformationMethod.getTransformation(transformation, this);
        }
        return new StaticLayout(transformation, this.A0C, AbstractC36435HSq.A07(Layout.getDesiredWidth(transformation, r3)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    public void A02(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (this.A0E != null) {
            clearAnimation();
            this.A0E = null;
        }
        this.A00 = AbstractC36438HSt.A03(zIsChecked ? 1 : 0);
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect = this.A0R;
        int i = this.A03;
        int i2 = this.A04;
        int i3 = this.A0M;
        int i4 = this.A02;
        int iA00 = A00() + i;
        Drawable drawable = this.A0B;
        if (drawable != null) {
            drawable.getPadding(rect);
            iA00 += rect.left;
            this.A0B.setBounds(i, i2, i3, i4);
        }
        Drawable drawable2 = this.A0A;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i5 = iA00 - rect.left;
            int i6 = iA00 + this.A06 + rect.right;
            this.A0A.setBounds(i5, i2, i6, i4);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i5, i2, i6, i4);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.A0A;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.A0B;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.A0A;
        if (drawable != null) {
            drawable.setState(drawableState);
        }
        Drawable drawable2 = this.A0B;
        if (drawable2 != null) {
            drawable2.setState(drawableState);
        }
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (!zA1R) {
            return compoundPaddingLeft;
        }
        int i = compoundPaddingLeft + this.A05;
        return !TextUtils.isEmpty(getText()) ? i + this.A0L : i;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (zA1R) {
            return compoundPaddingRight;
        }
        int i = compoundPaddingRight + this.A05;
        return !TextUtils.isEmpty(getText()) ? i + this.A0L : i;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.A0A;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.A0B;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Animation animation = this.A0E;
        if (animation == null || !animation.hasStarted() || this.A0E.hasEnded()) {
            return;
        }
        clearAnimation();
        this.A0E = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0U);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.A0R;
        Drawable drawable = this.A0B;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.A04;
        int i2 = this.A02;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.A0A;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        int iSave = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = this.A00 > 0.5f ? this.A0P : this.A0O;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.A09;
            if (colorStateList != null) {
                this.A0C.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.A0C.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(SwitchCompat.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(SwitchCompat.class.getName());
        CharSequence charSequence = isChecked() ? this.A0G : this.A0F;
        new AccessibilityNodeInfoCompat(accessibilityNodeInfo).A0G(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(charSequence);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(text);
        sbA0k.append(' ');
        sbA0k.append(charSequence);
        accessibilityNodeInfo.setText(sbA0k);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iA0G;
        int paddingLeft;
        int i5;
        int paddingTop;
        int iA0F;
        super.onLayout(z, i, i2, i3, i4);
        if (this.A0A != null) {
            Rect rect = this.A0R;
            Drawable drawable = this.A0B;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
        }
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft();
            iA0G = this.A05 + paddingLeft;
        } else {
            iA0G = AbstractC36438HSt.A0G(this);
            paddingLeft = iA0G - this.A05;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int iA0B = AbstractC36436HSr.A0B(this, getPaddingTop() + getHeight()) / 2;
            i5 = this.A0J;
            paddingTop = iA0B - (i5 / 2);
        } else {
            if (gravity == 80) {
                iA0F = AbstractC36438HSt.A0F(this);
                paddingTop = iA0F - this.A0J;
                this.A03 = paddingLeft;
                this.A04 = paddingTop;
                this.A02 = iA0F;
                this.A0M = iA0G;
            }
            paddingTop = getPaddingTop();
            i5 = this.A0J;
        }
        iA0F = i5 + paddingTop;
        this.A03 = paddingLeft;
        this.A04 = paddingTop;
        this.A02 = iA0F;
        this.A0M = iA0G;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int iA06 = C0DX.A06(-2109127893);
        boolean z = this.A0Q;
        if (z) {
            if (this.A0P == null) {
                this.A0P = A01(this.A0G);
            }
            if (this.A0O == null) {
                this.A0O = A01(this.A0F);
            }
        }
        Rect rect = this.A0R;
        Drawable drawable = this.A0A;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.A0A.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.A0A.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (z) {
            Layout layout = this.A0P;
            C0OO.A00(layout);
            int width = layout.getWidth();
            Layout layout2 = this.A0O;
            C0OO.A00(layout2);
            iMax = Math.max(width, layout2.getWidth()) + (this.A0N * 2);
        } else {
            iMax = 0;
        }
        this.A06 = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.A0B;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.A0B.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i3 = rect.left;
        int iA0E = AbstractC36435HSq.A0E((this.A06 * 2) + i3, rect.right, this.A0K);
        int iMax2 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A05 = iA0E;
        this.A0J = iMax2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax2) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax2);
        }
        C0DX.A0C(-1366973374, iA06);
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.A0G : this.A0F;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        float f;
        int iA05 = C0DX.A05(-776708318);
        VelocityTracker velocityTracker = this.A0S;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i3 = this.A07;
                    if (i3 == 1) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float fA01 = AbstractC165607oQ.A01(x, this.A0H);
                        float f2 = this.A08;
                        if (fA01 > f2 || AbstractC165607oQ.A01(y, this.A0I) > f2) {
                            this.A07 = 2;
                            if (getParent() != null) {
                                AbstractC36436HSr.A1D(this, true);
                            }
                            this.A0H = x;
                            this.A0I = y;
                            i = -1633596936;
                            C0DX.A0B(i, iA05);
                            return true;
                        }
                    } else if (i3 == 2) {
                        float x2 = motionEvent.getX();
                        Drawable drawable = this.A0B;
                        if (drawable != null) {
                            Rect rect = this.A0R;
                            drawable.getPadding(rect);
                            i2 = ((this.A05 - this.A06) - rect.left) - rect.right;
                        } else {
                            i2 = 0;
                        }
                        float f3 = x2 - this.A0H;
                        if (i2 != 0) {
                            f = f3 / i2;
                        } else {
                            f = -1.0f;
                            if (f3 > 0.0f) {
                                f = 1.0f;
                            }
                        }
                        if (getLayoutDirection() == 1) {
                            f = -f;
                        }
                        float f4 = this.A00;
                        float f5 = f4 + f;
                        if (f5 < 0.0f) {
                            f5 = 0.0f;
                        } else if (f5 > 1.0f) {
                            f5 = 1.0f;
                        }
                        if (f5 != f4) {
                            this.A0H = x2;
                            this.A00 = f5;
                            invalidate();
                        }
                        i = -708793994;
                        C0DX.A0B(i, iA05);
                        return true;
                    }
                } else if (actionMasked == 3) {
                }
            }
            if (this.A07 == 2) {
                boolean zIsChecked = false;
                this.A07 = 0;
                if (motionEvent.getAction() == 1 && isEnabled()) {
                    velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    float xVelocity = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity) <= this.A01) {
                        zIsChecked = C18O.A1T((this.A00 > 0.5f ? 1 : (this.A00 == 0.5f ? 0 : -1)));
                    } else if (!AbstractC93754aD.A1T(getLayoutDirection(), 1) ? xVelocity > 0.0f : xVelocity < 0.0f) {
                        zIsChecked = true;
                    }
                } else {
                    zIsChecked = isChecked();
                }
                setChecked(zIsChecked);
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                super.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                super.onTouchEvent(motionEvent);
                i = -289943391;
                C0DX.A0B(i, iA05);
                return true;
            }
            this.A07 = 0;
            velocityTracker.clear();
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled()) {
                int iA00 = A00();
                Drawable drawable2 = this.A0A;
                Rect rect2 = this.A0R;
                drawable2.getPadding(rect2);
                int i4 = this.A04;
                int i5 = this.A08;
                int i6 = i4 - i5;
                int i7 = (this.A03 + iA00) - i5;
                int i8 = this.A06 + i7 + rect2.left + rect2.right + i5;
                int i9 = this.A02 + i5;
                if (x3 > i7 && x3 < i8 && y2 > i6 && y2 < i9) {
                    this.A07 = 1;
                    this.A0H = x3;
                    this.A0I = y2;
                }
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(1508222111, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (getWindowToken() != null) {
            float f = this.A00;
            C37264Hm5 c37264Hm5 = new C37264Hm5(this, f, AbstractC36438HSt.A03(zIsChecked ? 1 : 0) - f);
            this.A0E = c37264Hm5;
            c37264Hm5.setDuration(250L);
            startAnimation(this.A0E);
            return;
        }
        if (this.A0E != null) {
            clearAnimation();
            this.A0E = null;
        }
        this.A00 = AbstractC36438HSt.A03(zIsChecked ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A0A || drawable == this.A0B;
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040cec);
    }
}
