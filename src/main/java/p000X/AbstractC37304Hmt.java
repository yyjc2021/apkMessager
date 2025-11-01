package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.orca.R;

/* renamed from: X.Hmt */
/* loaded from: classes8.dex */
public abstract class AbstractC37304Hmt extends FrameLayout {
    public static final View.OnTouchListener A07 = new K0Y(3);
    public int A00;
    public ColorStateList A01;
    public InterfaceC44365KvT A02;
    public InterfaceC44151Krv A03;
    public PorterDuff.Mode A04;
    public final float A05;
    public final float A06;

    public AbstractC37304Hmt(Context context, AttributeSet attributeSet) {
        super(C5Z1.A00(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C5Z3.A0L);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        }
        this.A00 = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.A06 = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(AbstractC41822JoF.A00(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(AbstractC41119JcU.A01(PorterDuff.Mode.SRC_IN, typedArrayObtainStyledAttributes.getInt(5, -1)));
        this.A05 = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(A07);
        setFocusable(true);
        if (getBackground() == null) {
            float fA01 = AbstractC36436HSr.A01(getResources());
            GradientDrawable gradientDrawableA0Q = AbstractC36438HSt.A0Q();
            gradientDrawableA0Q.setCornerRadius(fA01);
            gradientDrawableA0Q.setColor(AbstractC135836Yl.A00(this.A06, AbstractC41120JcV.A01(this, R.attr._name_removed__res_0x7f04024f), AbstractC41120JcV.A01(this, R.attr._name_removed__res_0x7f040246)));
            ColorStateList colorStateList = this.A01;
            if (colorStateList != null) {
                gradientDrawableA0Q.setTintList(colorStateList);
            }
            setBackground(gradientDrawableA0Q);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1997438247);
        super.onAttachedToWindow();
        InterfaceC44365KvT interfaceC44365KvT = this.A02;
        if (interfaceC44365KvT != null) {
            interfaceC44365KvT.CeA();
        }
        requestApplyInsets();
        C0DX.A0C(-2104590064, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        boolean z;
        C40195J4j c40195J4j;
        int iA06 = C0DX.A06(-422997081);
        super.onDetachedFromWindow();
        InterfaceC44365KvT interfaceC44365KvT = this.A02;
        if (interfaceC44365KvT != null) {
            C42713KIl c42713KIl = (C42713KIl) interfaceC44365KvT;
            AbstractC41920Jrl abstractC41920Jrl = c42713KIl.A00;
            C42012Jtl c42012JtlA00 = C42012Jtl.A00();
            InterfaceC44153Krx interfaceC44153Krx = abstractC41920Jrl.A0E;
            synchronized (c42012JtlA00.A03) {
                z = C42012Jtl.A03(interfaceC44153Krx, c42012JtlA00) || !((c40195J4j = c42012JtlA00.A01) == null || interfaceC44153Krx == null || c40195J4j.A01.get() != interfaceC44153Krx);
            }
            if (z) {
                AbstractC41920Jrl.A0H.post(new RunnableC42981KTh(c42713KIl));
            }
        }
        C0DX.A0C(1299515988, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC44151Krv interfaceC44151Krv = this.A03;
        if (interfaceC44151Krv != null) {
            AbstractC41920Jrl abstractC41920Jrl = ((C42714KIm) interfaceC44151Krv).A00;
            abstractC41920Jrl.A0C.A03 = null;
            AbstractC41920Jrl.A02(abstractC41920Jrl);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.A01 != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.A01);
            drawable.setTintMode(this.A04);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.A01 = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintList(colorStateList);
            drawableMutate.setTintMode(this.A04);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.A04 = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintMode(mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : A07);
        super.setOnClickListener(onClickListener);
    }
}
