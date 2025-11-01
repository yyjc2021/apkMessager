package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.AbstractC1072351x;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass521;
import p000X.AnonymousClass523;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C1072451y;
import p000X.C18O;
import p000X.C37203HkL;
import p000X.C37425HqQ;
import p000X.C37428HqT;
import p000X.C37429HqU;
import p000X.C40873JVz;
import p000X.C42155Jya;
import p000X.C53770Qaj;
import p000X.HVC;
import p000X.JB1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class SwitchCompat extends CompoundButton {
    public static final Property A0i = new C37203HkL(0);
    public static final int[] A0j = {R.attr.state_checked};
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public ObjectAnimator A09;
    public ColorStateList A0A;
    public ColorStateList A0B;
    public ColorStateList A0C;
    public Drawable A0D;
    public Drawable A0E;
    public TransformationMethod A0F;
    public VelocityTracker A0G;
    public C40873JVz A0H;
    public CharSequence A0I;
    public CharSequence A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public float A0O;
    public float A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public PorterDuff.Mode A0V;
    public PorterDuff.Mode A0W;
    public Layout A0X;
    public Layout A0Y;
    public C37425HqQ A0Z;
    public CharSequence A0a;
    public CharSequence A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public final Rect A0f;
    public final TextPaint A0g;
    public final HVC A0h;

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        C42155Jya c42155Jya;
        super(context, attributeSet, i);
        this.A0B = null;
        this.A0V = null;
        this.A0L = false;
        this.A0c = false;
        this.A0C = null;
        this.A0W = null;
        this.A0M = false;
        this.A0d = false;
        this.A0G = VelocityTracker.obtain();
        this.A0K = true;
        this.A0f = AbstractC36435HSq.A0Y();
        Context context2 = getContext();
        AnonymousClass523.A03(context2, this);
        TextPaint textPaint = new TextPaint(1);
        this.A0g = textPaint;
        textPaint.density = AbstractC36437HSs.A0X(this).density;
        int[] iArr = AbstractC1072351x.A0M;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        C0AH.A07(context, typedArray, attributeSet, this, iArr, i, 0);
        Drawable drawableA01 = c1072451yA0b.A01(2);
        this.A0D = drawableA01;
        if (drawableA01 != null) {
            drawableA01.setCallback(this);
        }
        Drawable drawableA012 = c1072451yA0b.A01(11);
        this.A0E = drawableA012;
        if (drawableA012 != null) {
            drawableA012.setCallback(this);
        }
        A07(this, typedArray.getText(0));
        A06(this, typedArray.getText(1));
        this.A0N = typedArray.getBoolean(3, true);
        this.A0U = typedArray.getDimensionPixelSize(8, 0);
        this.A04 = typedArray.getDimensionPixelSize(5, 0);
        this.A0R = typedArray.getDimensionPixelSize(6, 0);
        this.A0e = typedArray.getBoolean(4, false);
        ColorStateList colorStateListA00 = c1072451yA0b.A00(9);
        if (colorStateListA00 != null) {
            this.A0B = colorStateListA00;
            this.A0L = true;
        }
        PorterDuff.Mode modeA00 = AnonymousClass521.A00(null, typedArray.getInt(10, -1));
        if (this.A0V != modeA00) {
            this.A0V = modeA00;
            this.A0c = true;
        }
        if (this.A0L || this.A0c) {
            A03(this);
        }
        ColorStateList colorStateListA002 = c1072451yA0b.A00(12);
        if (colorStateListA002 != null) {
            this.A0C = colorStateListA002;
            this.A0M = true;
        }
        PorterDuff.Mode modeA002 = AnonymousClass521.A00(null, typedArray.getInt(13, -1));
        if (this.A0W != modeA002) {
            this.A0W = modeA002;
            this.A0d = true;
        }
        if (this.A0M || this.A0d) {
            A04(this);
        }
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes(resourceId, AbstractC1072351x.A0N));
            ColorStateList colorStateListA003 = c1072451y.A00(3);
            this.A0A = colorStateListA003 == null ? getTextColors() : colorStateListA003;
            TypedArray typedArray2 = c1072451y.A02;
            int dimensionPixelSize = typedArray2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                TextPaint textPaint2 = this.A0g;
                if (f != textPaint2.getTextSize()) {
                    textPaint2.setTextSize(f);
                    requestLayout();
                }
            }
            int i2 = typedArray2.getInt(1, -1);
            int i3 = typedArray2.getInt(2, -1);
            Typeface typeface = i2 != 1 ? i2 != 2 ? i2 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            if (i3 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i3) : Typeface.create(typeface, i3);
                A02(typefaceDefaultFromStyle);
                int style = ((typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0) ^ (-1)) & i3;
                TextPaint textPaint3 = this.A0g;
                textPaint3.setFakeBoldText((style & 1) != 0);
                textPaint3.setTextSkewX((style & 2) != 0 ? -0.25f : 0.0f);
            } else {
                TextPaint textPaint4 = this.A0g;
                textPaint4.setFakeBoldText(false);
                textPaint4.setTextSkewX(0.0f);
                A02(typeface);
            }
            if (typedArray2.getBoolean(14, false)) {
                c42155Jya = new C42155Jya();
                c42155Jya.A00 = AbstractC165617oR.A0A(context2).locale;
            } else {
                c42155Jya = null;
            }
            this.A0F = c42155Jya;
            A07(this, this.A0J);
            A06(this, this.A0I);
            typedArray2.recycle();
        }
        HVC hvc = new HVC(this);
        this.A0h = hvc;
        hvc.A07(attributeSet, i);
        typedArray.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A08 = viewConfiguration.getScaledTouchSlop();
        this.A01 = viewConfiguration.getScaledMinimumFlingVelocity();
        C40873JVz c40873JVz = this.A0H;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A0H = c40873JVz;
        }
        c40873JVz.A00(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private int A00() {
        Drawable drawable = this.A0E;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.A0f;
        drawable.getPadding(rect);
        Drawable drawable2 = this.A0D;
        Rect rectA01 = drawable2 != null ? AnonymousClass521.A01(drawable2) : AnonymousClass521.A00;
        return ((((this.A0T - this.A06) - rect.left) - rect.right) - rectA01.left) - rectA01.right;
    }

    private StaticLayout A01(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.A0g, charSequence != null ? AbstractC36435HSq.A07(Layout.getDesiredWidth(charSequence, r3)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void A02(Typeface typeface) {
        TextPaint textPaint = this.A0g;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public static void A03(SwitchCompat switchCompat) {
        Drawable drawable = switchCompat.A0D;
        if (drawable != null) {
            if (switchCompat.A0L || switchCompat.A0c) {
                Drawable drawableMutate = drawable.mutate();
                switchCompat.A0D = drawableMutate;
                if (switchCompat.A0L) {
                    drawableMutate.setTintList(switchCompat.A0B);
                }
                if (switchCompat.A0c) {
                    switchCompat.A0D.setTintMode(switchCompat.A0V);
                }
                if (switchCompat.A0D.isStateful()) {
                    AbstractC36436HSr.A16(switchCompat.A0D, switchCompat);
                }
            }
        }
    }

    public static void A04(SwitchCompat switchCompat) {
        Drawable drawable = switchCompat.A0E;
        if (drawable != null) {
            if (switchCompat.A0M || switchCompat.A0d) {
                Drawable drawableMutate = drawable.mutate();
                switchCompat.A0E = drawableMutate;
                if (switchCompat.A0M) {
                    drawableMutate.setTintList(switchCompat.A0C);
                }
                if (switchCompat.A0d) {
                    switchCompat.A0E.setTintMode(switchCompat.A0W);
                }
                if (switchCompat.A0E.isStateful()) {
                    AbstractC36436HSr.A16(switchCompat.A0E, switchCompat);
                }
            }
        }
    }

    public static void A05(SwitchCompat switchCompat) {
        if (switchCompat.A0Z == null) {
            JB1 jb1 = switchCompat.A0H.A00.A00;
            if (!(jb1 instanceof C37428HqT ? ((C37428HqT) jb1).A00 : (C37429HqU) jb1).A02 || C53770Qaj.A09 == null) {
                return;
            }
            C53770Qaj c53770QajA00 = C53770Qaj.A00();
            int iA01 = c53770QajA00.A01();
            if (iA01 == 3 || iA01 == 0) {
                C37425HqQ c37425HqQ = new C37425HqQ();
                c37425HqQ.A00 = AbstractC93734aB.A1C(switchCompat);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switchCompat.A0Z = c37425HqQ;
                c53770QajA00.A03(c37425HqQ);
            }
        }
    }

    public static void A06(SwitchCompat switchCompat, CharSequence charSequence) {
        switchCompat.A0I = charSequence;
        C40873JVz c40873JVz = switchCompat.A0H;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(switchCompat);
            switchCompat.A0H = c40873JVz;
        }
        TransformationMethod transformationMethodA00 = c40873JVz.A00.A00.A00(switchCompat.A0F);
        if (transformationMethodA00 != null) {
            charSequence = transformationMethodA00.getTransformation(charSequence, switchCompat);
        }
        switchCompat.A0a = charSequence;
        switchCompat.A0X = null;
        if (switchCompat.A0N) {
            A05(switchCompat);
        }
    }

    public static void A07(SwitchCompat switchCompat, CharSequence charSequence) {
        switchCompat.A0J = charSequence;
        C40873JVz c40873JVz = switchCompat.A0H;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(switchCompat);
            switchCompat.A0H = c40873JVz;
        }
        TransformationMethod transformationMethodA00 = c40873JVz.A00.A00.A00(switchCompat.A0F);
        if (transformationMethodA00 != null) {
            charSequence = transformationMethodA00.getTransformation(charSequence, switchCompat);
        }
        switchCompat.A0b = charSequence;
        switchCompat.A0Y = null;
        if (switchCompat.A0N) {
            A05(switchCompat);
        }
    }

    public void A08(CharSequence charSequence) throws Resources.NotFoundException {
        A06(this, charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        CharSequence string = this.A0I;
        if (string == null) {
            string = getResources().getString(2132017727);
        }
        C0AH.A0G(this, string);
    }

    public void A09(CharSequence charSequence) throws Resources.NotFoundException {
        A07(this, charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        CharSequence string = this.A0J;
        if (string == null) {
            string = getResources().getString(2132017728);
        }
        C0AH.A0G(this, string);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect = this.A0f;
        int i = this.A03;
        int i2 = this.A05;
        int i3 = this.A0S;
        int i4 = this.A02;
        int iA05 = AbstractC36436HSr.A05(getLayoutDirection() == 1 ? 1.0f - this.A00 : this.A00, A00()) + i;
        Drawable drawable = this.A0D;
        Rect rectA01 = drawable != null ? AnonymousClass521.A01(drawable) : AnonymousClass521.A00;
        Drawable drawable2 = this.A0E;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i5 = rect.left;
            iA05 += i5;
            int i6 = rectA01.left;
            if (i6 > i5) {
                i += i6 - i5;
            }
            int i7 = rectA01.top;
            int i8 = rect.top;
            int i9 = i2;
            if (i7 > i8) {
                i9 = (i7 - i8) + i2;
            }
            int i10 = rectA01.right;
            int i11 = rect.right;
            if (i10 > i11) {
                i3 -= i10 - i11;
            }
            int i12 = rectA01.bottom;
            int i13 = rect.bottom;
            int i14 = i4;
            if (i12 > i13) {
                i14 = i4 - (i12 - i13);
            }
            this.A0E.setBounds(i, i9, i3, i14);
        }
        Drawable drawable3 = this.A0D;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = iA05 - rect.left;
            int i16 = iA05 + this.A06 + rect.right;
            this.A0D.setBounds(i15, i2, i16, i4);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i15, i2, i16, i4);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.A0D;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
        Drawable drawable2 = this.A0E;
        if (drawable2 != null) {
            drawable2.setHotspot(f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.A0D;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.A0E;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (!zA1R) {
            return compoundPaddingLeft;
        }
        int i = compoundPaddingLeft + this.A0T;
        return !TextUtils.isEmpty(getText()) ? i + this.A0R : i;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (zA1R) {
            return compoundPaddingRight;
        }
        int i = compoundPaddingRight + this.A0T;
        return !TextUtils.isEmpty(getText()) ? i + this.A0R : i;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.A0D;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.A0E;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.A09;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.A09.end();
        this.A09 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0j);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.A0f;
        Drawable drawable = this.A0E;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.A05;
        int i2 = this.A02;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.A0D;
        if (drawable != null) {
            if (!this.A0e || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectA01 = AnonymousClass521.A01(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectA01.left;
                rect.right -= rectA01.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = this.A00 > 0.5f ? this.A0Y : this.A0X;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.A0A;
            if (colorStateList != null) {
                this.A0g.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.A0g.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.A0J : this.A0I;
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
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iA0F;
        int iA0G;
        int paddingLeft;
        int i5;
        int paddingTop;
        int iA0F2;
        super.onLayout(z, i, i2, i3, i4);
        int iA0F3 = 0;
        if (this.A0D != null) {
            Rect rect = this.A0f;
            Drawable drawable = this.A0E;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectA01 = AnonymousClass521.A01(this.A0D);
            iA0F = AbstractC36435HSq.A0F(rectA01.left, rect.left, 0);
            iA0F3 = AbstractC36435HSq.A0F(rectA01.right, rect.right, 0);
        } else {
            iA0F = 0;
        }
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iA0F;
            iA0G = ((this.A0T + paddingLeft) - iA0F) - iA0F3;
        } else {
            iA0G = AbstractC36438HSt.A0G(this) - iA0F3;
            paddingLeft = (iA0G - this.A0T) + iA0F + iA0F3;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int iA0B = AbstractC36436HSr.A0B(this, getPaddingTop() + getHeight()) / 2;
            i5 = this.A0Q;
            paddingTop = iA0B - (i5 / 2);
        } else {
            if (gravity == 80) {
                iA0F2 = AbstractC36438HSt.A0F(this);
                paddingTop = iA0F2 - this.A0Q;
                this.A03 = paddingLeft;
                this.A05 = paddingTop;
                this.A02 = iA0F2;
                this.A0S = iA0G;
            }
            paddingTop = getPaddingTop();
            i5 = this.A0Q;
        }
        iA0F2 = i5 + paddingTop;
        this.A03 = paddingLeft;
        this.A05 = paddingTop;
        this.A02 = iA0F2;
        this.A0S = iA0G;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iA06 = C0DX.A06(1754638480);
        if (this.A0N) {
            if (this.A0Y == null) {
                this.A0Y = A01(this.A0b);
            }
            if (this.A0X == null) {
                this.A0X = A01(this.A0a);
            }
        }
        Rect rect = this.A0f;
        Drawable drawable = this.A0D;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.A0D.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.A0D.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.A06 = Math.max(this.A0N ? Math.max(this.A0Y.getWidth(), this.A0X.getWidth()) + (this.A0U * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.A0E;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.A0E.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.A0D;
        if (drawable3 != null) {
            Rect rectA01 = AnonymousClass521.A01(drawable3);
            iMax = Math.max(iMax, rectA01.left);
            iMax2 = Math.max(iMax2, rectA01.right);
        }
        int iA0E = this.A0K ? AbstractC36435HSq.A0E((this.A06 * 2) + iMax, iMax2, this.A04) : this.A04;
        int iMax3 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A0T = iA0E;
        this.A0Q = iMax3;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax3) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax3);
        }
        C0DX.A0C(1799498547, iA06);
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.A0J : this.A0I;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00b0  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int i;
        float f;
        int iA05 = C0DX.A05(1730099252);
        VelocityTracker velocityTracker = this.A0G;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i2 = this.A07;
                    if (i2 == 1) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        float fA01 = AbstractC165607oQ.A01(x, this.A0O);
                        float f2 = this.A08;
                        if (fA01 > f2 || AbstractC165607oQ.A01(y, this.A0P) > f2) {
                            this.A07 = 2;
                            AbstractC36436HSr.A1D(this, true);
                            this.A0O = x;
                            this.A0P = y;
                            i = 1767748952;
                            C0DX.A0B(i, iA05);
                            return true;
                        }
                    } else if (i2 == 2) {
                        float x2 = motionEvent.getX();
                        int iA00 = A00();
                        float f3 = x2 - this.A0O;
                        if (iA00 != 0) {
                            f = f3 / iA00;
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
                            this.A0O = x2;
                            this.A00 = f5;
                            invalidate();
                        }
                        i = -894055266;
                        C0DX.A0B(i, iA05);
                        return true;
                    }
                } else if (actionMasked == 3) {
                }
            }
            if (this.A07 == 2) {
                this.A07 = 0;
                boolean zA1T = true;
                if (motionEvent.getAction() == 1) {
                    boolean z = isEnabled();
                    boolean zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        float xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.A01) {
                            zA1T = C18O.A1T((this.A00 > 0.5f ? 1 : (this.A00 == 0.5f ? 0 : -1)));
                        } else if (!AbstractC93754aD.A1T(getLayoutDirection(), 1) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                            zA1T = false;
                        }
                    } else {
                        zA1T = zIsChecked;
                    }
                    if (zA1T != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(zA1T);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    i = 1603188502;
                }
                C0DX.A0B(i, iA05);
                return true;
            }
            this.A07 = 0;
            velocityTracker.clear();
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled() && this.A0D != null) {
                int iA052 = AbstractC36436HSr.A05(getLayoutDirection() == 1 ? 1.0f - this.A00 : this.A00, A00());
                Drawable drawable = this.A0D;
                Rect rect = this.A0f;
                drawable.getPadding(rect);
                int i3 = this.A05;
                int i4 = this.A08;
                int i5 = i3 - i4;
                int i6 = (this.A03 + iA052) - i4;
                int i7 = this.A06 + i6 + rect.left + rect.right + i4;
                int i8 = this.A02 + i4;
                if (x3 > i6 && x3 < i7 && y2 > i5 && y2 < i8) {
                    this.A07 = 1;
                    this.A0O = x3;
                    this.A0P = y2;
                }
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-934947634, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        C40873JVz c40873JVz = this.A0H;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A0H = c40873JVz;
        }
        c40873JVz.A00.A00.A01(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) throws Resources.NotFoundException {
        CharSequence string;
        Resources resources;
        int i;
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        int i2 = Build.VERSION.SDK_INT;
        if (zIsChecked) {
            if (i2 >= 30) {
                string = this.A0J;
                if (string == null) {
                    resources = getResources();
                    i = 2132017728;
                    string = resources.getString(i);
                }
                C0AH.A0G(this, string);
            }
        } else if (i2 >= 30) {
            string = this.A0I;
            if (string == null) {
                resources = getResources();
                i = 2132017727;
                string = resources.getString(i);
            }
            C0AH.A0G(this, string);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.A09;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.A00 = AbstractC36438HSt.A03(zIsChecked ? 1 : 0);
            invalidate();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) A0i, AbstractC36436HSr.A1a(AbstractC36438HSt.A03(zIsChecked ? 1 : 0), 1));
        this.A09 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.A09.setAutoCancel(true);
        C0ID.A00(this.A09);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        C40873JVz c40873JVz = this.A0H;
        if (c40873JVz == null) {
            c40873JVz = new C40873JVz(this);
            this.A0H = c40873JVz;
        }
        super.setFilters(c40873JVz.A00.A00.A03(inputFilterArr));
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() throws Resources.NotFoundException {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A0D || drawable == this.A0E;
    }

    public SwitchCompat(Context context) {
        this(context, null);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040cf4);
    }
}
