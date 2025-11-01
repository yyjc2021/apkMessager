package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.customview.view.AbsSavedState;
import com.facebook.orca.R$style.C01942;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000X.AbstractC125985wO;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC41119JcU;
import p000X.AbstractC41120JcV;
import p000X.AbstractC41822JoF;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass524;
import p000X.C0DX;
import p000X.C125895wF;
import p000X.C157177Yq;
import p000X.C37285HmQ;
import p000X.C41891JrC;
import p000X.C42122Jvp;
import p000X.C5Z1;
import p000X.C5Z3;
import p000X.C5Z4;
import p000X.C5Z5;
import p000X.C5Z7;
import p000X.InterfaceC44147Krr;
import p000X.InterfaceC44364KvS;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class MaterialButton extends C37285HmQ implements Checkable, InterfaceC44364KvS {
    public static final int[] A0D = {R.attr.state_checkable};
    public static final int[] A0E = {R.attr.state_checked};
    public int A00;
    public Drawable A01;
    public InterfaceC44147Krr A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public ColorStateList A07;
    public PorterDuff.Mode A08;
    public boolean A09;
    public boolean A0A;
    public final C41891JrC A0B;
    public final LinkedHashSet A0C;

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(5);
        public boolean A00;

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00 ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(C5Z1.A00(context, attributeSet, i, C01942._name_removed__res_0x7f1f05eb), attributeSet, i);
        this.A0C = AbstractC165607oQ.A1B();
        this.A0A = false;
        this.A09 = false;
        Context context2 = getContext();
        TypedArray typedArrayA00 = C5Z4.A00(context2, attributeSet, C5Z3.A09, new int[0], i, C01942._name_removed__res_0x7f1f05eb);
        this.A04 = typedArrayA00.getDimensionPixelSize(12, 0);
        int i2 = typedArrayA00.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.A08 = AbstractC41119JcU.A01(mode, i2);
        this.A07 = AbstractC41822JoF.A00(context2, typedArrayA00, 14);
        this.A01 = AbstractC41822JoF.A01(context2, typedArrayA00, 10);
        this.A00 = typedArrayA00.getInteger(11, 1);
        this.A05 = typedArrayA00.getDimensionPixelSize(13, 0);
        C5Z5 c5z5 = new C5Z5(C5Z5.A02(context2, attributeSet, i, C01942._name_removed__res_0x7f1f05eb));
        C41891JrC c41891JrC = new C41891JrC();
        c41891JrC.A0I = false;
        c41891JrC.A0F = false;
        c41891JrC.A0H = false;
        c41891JrC.A0D = this;
        c41891JrC.A0E = c5z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c41891JrC;
        c41891JrC.A03 = typedArrayA00.getDimensionPixelOffset(1, 0);
        c41891JrC.A04 = typedArrayA00.getDimensionPixelOffset(2, 0);
        c41891JrC.A05 = typedArrayA00.getDimensionPixelOffset(3, 0);
        c41891JrC.A02 = typedArrayA00.getDimensionPixelOffset(4, 0);
        if (typedArrayA00.hasValue(8)) {
            int dimensionPixelSize = typedArrayA00.getDimensionPixelSize(8, -1);
            c41891JrC.A00 = dimensionPixelSize;
            C5Z7 c5z7 = new C5Z7(c41891JrC.A0E);
            c5z7.A00(dimensionPixelSize);
            c41891JrC.A03(new C5Z5(c5z7));
            c41891JrC.A0H = true;
        }
        c41891JrC.A06 = typedArrayA00.getDimensionPixelSize(20, 0);
        c41891JrC.A0A = AbstractC41119JcU.A01(mode, typedArrayA00.getInt(7, -1));
        MaterialButton materialButton = c41891JrC.A0D;
        Context context3 = materialButton.getContext();
        c41891JrC.A07 = AbstractC41822JoF.A00(context3, typedArrayA00, 6);
        c41891JrC.A09 = AbstractC41822JoF.A00(context3, typedArrayA00, 19);
        c41891JrC.A08 = AbstractC41822JoF.A00(context3, typedArrayA00, 16);
        c41891JrC.A0G = typedArrayA00.getBoolean(5, false);
        c41891JrC.A01 = typedArrayA00.getDimensionPixelSize(9, 0);
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        if (typedArrayA00.hasValue(0)) {
            c41891JrC.A0F = true;
            MaterialButton materialButton2 = c41891JrC.A0D;
            materialButton2.A03(c41891JrC.A07);
            materialButton2.A04(c41891JrC.A0A);
        } else {
            MaterialButton materialButton3 = c41891JrC.A0D;
            C125895wF c125895wF = new C125895wF(c41891JrC.A0E);
            MaterialButton materialButton4 = c41891JrC.A0D;
            c125895wF.A09(materialButton4.getContext());
            c125895wF.setTintList(c41891JrC.A07);
            PorterDuff.Mode mode2 = c41891JrC.A0A;
            if (mode2 != null) {
                c125895wF.setTintMode(mode2);
            }
            float f = c41891JrC.A06;
            ColorStateList colorStateList = c41891JrC.A09;
            c125895wF.A00.A04 = f;
            c125895wF.invalidateSelf();
            c125895wF.A0B(colorStateList);
            C125895wF c125895wF2 = new C125895wF(c41891JrC.A0E);
            c125895wF2.setTint(0);
            float f2 = c41891JrC.A06;
            int iA01 = c41891JrC.A0I ? AbstractC41120JcV.A01(materialButton4, com.facebook.orca.R.attr._name_removed__res_0x7f04024f) : 0;
            c125895wF2.A00.A04 = f2;
            c125895wF2.invalidateSelf();
            c125895wF2.A0B(ColorStateList.valueOf(iA01));
            C125895wF c125895wF3 = new C125895wF(c41891JrC.A0E);
            c41891JrC.A0B = c125895wF3;
            c125895wF3.setTint(-1);
            ColorStateList colorStateList2 = c41891JrC.A08;
            RippleDrawable rippleDrawable = new RippleDrawable(colorStateList2 == null ? ColorStateList.valueOf(0) : colorStateList2, new InsetDrawable((Drawable) AbstractC22358AkJ.A0F(c125895wF2, c125895wF), c41891JrC.A03, c41891JrC.A05, c41891JrC.A04, c41891JrC.A02), c41891JrC.A0B);
            c41891JrC.A0C = rippleDrawable;
            super.setBackgroundDrawable(rippleDrawable);
            C125895wF c125895wFA00 = C41891JrC.A00(c41891JrC, false);
            if (c125895wFA00 != null) {
                c125895wFA00.A08(c41891JrC.A01);
            }
        }
        materialButton.setPaddingRelative(paddingStart + c41891JrC.A03, paddingTop + c41891JrC.A05, paddingEnd + c41891JrC.A04, paddingBottom + c41891JrC.A02);
        typedArrayA00.recycle();
        setCompoundDrawablePadding(this.A04);
        A01(this.A01 != null);
    }

    private void A00(int i, int i2) {
        if (this.A01 == null || getLayout() == null) {
            return;
        }
        int i3 = this.A00;
        boolean z = true;
        if (i3 != 1 && i3 != 2) {
            z = false;
        }
        if (z || i3 == 3 || i3 == 4) {
            this.A06 = 0;
            if (i3 == 1 || i3 == 3) {
                this.A03 = 0;
            } else {
                int intrinsicWidth = this.A05;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.A01.getIntrinsicWidth();
                }
                TextPaint paint = getPaint();
                String string = getText().toString();
                if (getTransformationMethod() != null) {
                    string = getTransformationMethod().getTransformation(string, this).toString();
                }
                int iMin = (((((i - Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth())) - getPaddingEnd()) - intrinsicWidth) - this.A04) - getPaddingStart()) / 2;
                if (AbstractC93754aD.A1T(getLayoutDirection(), 1) != (i3 == 4)) {
                    iMin = -iMin;
                }
                if (this.A03 == iMin) {
                    return;
                } else {
                    this.A03 = iMin;
                }
            }
        } else {
            if (i3 != 16 && i3 != 32) {
                return;
            }
            this.A03 = 0;
            if (i3 == 16) {
                this.A06 = 0;
            } else {
                int intrinsicHeight = this.A05;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.A01.getIntrinsicHeight();
                }
                TextPaint paint2 = getPaint();
                String string2 = getText().toString();
                if (getTransformationMethod() != null) {
                    string2 = getTransformationMethod().getTransformation(string2, this).toString();
                }
                Rect rectA0Y = AbstractC36435HSq.A0Y();
                paint2.getTextBounds(string2, 0, string2.length(), rectA0Y);
                int iA0B = AbstractC36436HSr.A0B(this, (((i2 - Math.min(rectA0Y.height(), getLayout().getHeight())) - getPaddingTop()) - intrinsicHeight) - this.A04) / 2;
                if (this.A06 == iA0B) {
                    return;
                } else {
                    this.A06 = iA0B;
                }
            }
        }
        A01(false);
    }

    private void A01(boolean z) {
        Drawable drawable = this.A01;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.A01 = drawableMutate;
            drawableMutate.setTintList(this.A07);
            PorterDuff.Mode mode = this.A08;
            if (mode != null) {
                this.A01.setTintMode(mode);
            }
            int intrinsicWidth = this.A05;
            int intrinsicHeight = intrinsicWidth;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.A01.getIntrinsicWidth();
            }
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.A01.getIntrinsicHeight();
            }
            Drawable drawable2 = this.A01;
            int i = this.A03;
            int i2 = this.A06;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
        }
        if (!z) {
            Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
            Drawable drawable3 = compoundDrawablesRelative[0];
            Drawable drawable4 = compoundDrawablesRelative[1];
            Drawable drawable5 = compoundDrawablesRelative[2];
            int i3 = this.A00;
            if ((i3 != 1 && i3 != 2) || drawable3 == this.A01) {
                if (i3 == 3 || i3 == 4) {
                    if (drawable5 == this.A01) {
                        return;
                    }
                } else if ((i3 != 16 && i3 != 32) || drawable4 == this.A01) {
                    return;
                }
            }
        }
        int i4 = this.A00;
        boolean z2 = true;
        if (i4 != 1 && i4 != 2) {
            z2 = false;
        }
        if (z2) {
            setCompoundDrawablesRelative(this.A01, null, null, null);
            return;
        }
        if (i4 == 3 || i4 == 4) {
            setCompoundDrawablesRelative(null, null, this.A01, null);
        } else if (i4 == 16 || i4 == 32) {
            setCompoundDrawablesRelative(null, this.A01, null, null);
        }
    }

    public static boolean A02(MaterialButton materialButton) {
        C41891JrC c41891JrC = materialButton.A0B;
        return (c41891JrC == null || c41891JrC.A0F) ? false : true;
    }

    private void A03(ColorStateList colorStateList) {
        if (A02(this)) {
            C41891JrC c41891JrC = this.A0B;
            if (c41891JrC.A07 != colorStateList) {
                c41891JrC.A07 = colorStateList;
                if (C41891JrC.A00(c41891JrC, false) != null) {
                    C41891JrC.A00(c41891JrC, false).setTintList(c41891JrC.A07);
                    return;
                }
                return;
            }
            return;
        }
        AnonymousClass524 anonymousClass524 = super.A01;
        if (anonymousClass524 != null) {
            C157177Yq c157177Yq = anonymousClass524.A00;
            if (c157177Yq == null) {
                c157177Yq = new C157177Yq();
                anonymousClass524.A00 = c157177Yq;
            }
            c157177Yq.A00 = colorStateList;
            c157177Yq.A02 = true;
            anonymousClass524.A00();
        }
    }

    private void A04(PorterDuff.Mode mode) {
        if (A02(this)) {
            C41891JrC c41891JrC = this.A0B;
            if (c41891JrC.A0A != mode) {
                c41891JrC.A0A = mode;
                if (C41891JrC.A00(c41891JrC, false) == null || c41891JrC.A0A == null) {
                    return;
                }
                C41891JrC.A00(c41891JrC, false).setTintMode(c41891JrC.A0A);
                return;
            }
            return;
        }
        AnonymousClass524 anonymousClass524 = super.A01;
        if (anonymousClass524 != null) {
            C157177Yq c157177Yq = anonymousClass524.A00;
            if (c157177Yq == null) {
                c157177Yq = new C157177Yq();
                anonymousClass524.A00 = c157177Yq;
            }
            c157177Yq.A01 = mode;
            c157177Yq.A03 = true;
            anonymousClass524.A00();
        }
    }

    @Override // p000X.InterfaceC44364KvS
    public void D4a(C5Z5 c5z5) {
        if (!A02(this)) {
            throw AnonymousClass001.A0P("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.A0B.A03(c5z5);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        C157177Yq c157177Yq;
        if (A02(this)) {
            return this.A0B.A07;
        }
        AnonymousClass524 anonymousClass524 = super.A01;
        if (anonymousClass524 == null || (c157177Yq = anonymousClass524.A00) == null) {
            return null;
        }
        return c157177Yq.A00;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        C157177Yq c157177Yq;
        if (A02(this)) {
            return this.A0B.A0A;
        }
        AnonymousClass524 anonymousClass524 = super.A01;
        if (anonymousClass524 == null || (c157177Yq = anonymousClass524.A00) == null) {
            return null;
        }
        return c157177Yq.A01;
    }

    public int getCornerRadius() {
        if (A02(this)) {
            return this.A0B.A00;
        }
        return 0;
    }

    public int getStrokeWidth() {
        if (A02(this)) {
            return this.A0B.A06;
        }
        return 0;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.A0A;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(704643737);
        super.onAttachedToWindow();
        if (A02(this)) {
            AbstractC125985wO.A00(this, C41891JrC.A00(this.A0B, false));
        }
        C0DX.A0C(247432062, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        C41891JrC c41891JrC = this.A0B;
        if (c41891JrC != null && c41891JrC.A0G) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0D);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0E);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p000X.C37285HmQ, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        C41891JrC c41891JrC = this.A0B;
        accessibilityEvent.setClassName(((c41891JrC == null || !c41891JrC.A0G) ? Button.class : CompoundButton.class).getName());
        accessibilityEvent.setChecked(isChecked());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    @Override // p000X.C37285HmQ, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C41891JrC c41891JrC = this.A0B;
        accessibilityNodeInfo.setClassName(((c41891JrC == null || !c41891JrC.A0G) ? Button.class : CompoundButton.class).getName());
        if (c41891JrC != null) {
            z = c41891JrC.A0G;
        }
        accessibilityNodeInfo.setCheckable(z);
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        setChecked(savedState.A00);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A00 = this.A0A;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1760404247);
        super.onSizeChanged(i, i2, i3, i4);
        A00(i, i2);
        C0DX.A0C(-964784038, iA06);
    }

    @Override // p000X.C37285HmQ, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        A00(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!A02(this)) {
            super.setBackgroundColor(i);
            return;
        }
        C41891JrC c41891JrC = this.A0B;
        if (C41891JrC.A00(c41891JrC, false) != null) {
            C41891JrC.A00(c41891JrC, false).setTint(i);
        }
    }

    @Override // p000X.C37285HmQ, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!A02(this)) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        C41891JrC c41891JrC = this.A0B;
        c41891JrC.A0F = true;
        MaterialButton materialButton = c41891JrC.A0D;
        materialButton.A03(c41891JrC.A07);
        materialButton.A04(c41891JrC.A0A);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p000X.C37285HmQ, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AbstractC36437HSs.A0U(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        A03(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        A04(mode);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        C41891JrC c41891JrC = this.A0B;
        if (c41891JrC == null || !c41891JrC.A0G || !isEnabled() || this.A0A == z) {
            return;
        }
        this.A0A = z;
        refreshDrawableState();
        if (this.A09) {
            return;
        }
        this.A09 = true;
        Iterator it = this.A0C.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NullPointerException("this$0");
        }
        this.A09 = false;
    }

    public void setCornerRadius(int i) {
        if (A02(this)) {
            C41891JrC c41891JrC = this.A0B;
            if (c41891JrC.A0H && c41891JrC.A00 == i) {
                return;
            }
            c41891JrC.A00 = i;
            c41891JrC.A0H = true;
            C5Z7 c5z7 = new C5Z7(c41891JrC.A0E);
            c5z7.A00(i);
            c41891JrC.A03(new C5Z5(c5z7));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (A02(this)) {
            C41891JrC.A00(this.A0B, false).A08(f);
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (0 != 0) {
            throw new NullPointerException("this$0");
        }
        super.setPressed(z);
    }

    public void setStrokeWidth(int i) {
        if (A02(this)) {
            C41891JrC c41891JrC = this.A0B;
            if (c41891JrC.A06 != i) {
                c41891JrC.A06 = i;
                C41891JrC.A02(c41891JrC);
            }
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.A0A);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f0409a5);
    }
}
