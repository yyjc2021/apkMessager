package com.facebookpay.widget.button;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C40984JaE;
import p000X.C95914eP;
import p000X.EnumC39953Ixa;
import p000X.JG4;
import p000X.JG5;
import p000X.JG6;

/* loaded from: classes8.dex */
public final class FBPayButton extends Button {
    public EnumC39953Ixa A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FBPayButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, EnumC39953Ixa.A02);
        C24750yX.A0G(context, 1);
    }

    public final void A00(EnumC39953Ixa enumC39953Ixa) {
        C24750yX.A0G(enumC39953Ixa, 0);
        this.A00 = enumC39953Ixa;
        int i = enumC39953Ixa.widgetStyleType;
        Context context = getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C95914eP.A04().A02(i), AbstractC43441vY.A0n);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        setGravity(typedArrayObtainStyledAttributes.getInt(0, 0));
        typedArrayObtainStyledAttributes.recycle();
        EnumC39953Ixa enumC39953Ixa2 = this.A00;
        C24750yX.A0G(enumC39953Ixa2, 1);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(C95914eP.A04().A02(enumC39953Ixa2.widgetStyleType), AbstractC43441vY.A0j);
        C24750yX.A0C(typedArrayObtainStyledAttributes2);
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {-16842910};
        C40984JaE c40984JaEA04 = C95914eP.A04();
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(1);
        if (drawable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr, c40984JaEA04.A05(context, drawable, C95914eP.A04().A01(enumC39953Ixa2.backgroundColor)));
        int[] iArr2 = {R.attr.state_pressed};
        C40984JaE c40984JaEA042 = C95914eP.A04();
        Drawable drawable2 = typedArrayObtainStyledAttributes2.getDrawable(1);
        if (drawable2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr2, c40984JaEA042.A05(context, drawable2, C95914eP.A04().A01(enumC39953Ixa2.pressedBackgroundColor)));
        int[] iArr3 = {-16842919};
        C40984JaE c40984JaEA043 = C95914eP.A04();
        Drawable drawable3 = typedArrayObtainStyledAttributes2.getDrawable(1);
        if (drawable3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr3, c40984JaEA043.A05(context, drawable3, C95914eP.A04().A01(enumC39953Ixa2.backgroundColor)));
        int[] iArr4 = {R.attr.state_focused};
        C40984JaE c40984JaEA044 = C95914eP.A04();
        Drawable drawable4 = typedArrayObtainStyledAttributes2.getDrawable(1);
        if (drawable4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr4, c40984JaEA044.A05(context, drawable4, C95914eP.A04().A01(enumC39953Ixa2.pressedBackgroundColor)));
        int[] iArr5 = {-16842908};
        C40984JaE c40984JaEA045 = C95914eP.A04();
        Drawable drawable5 = typedArrayObtainStyledAttributes2.getDrawable(1);
        if (drawable5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        stateListDrawable.addState(iArr5, c40984JaEA045.A05(context, drawable5, C95914eP.A04().A01(enumC39953Ixa2.backgroundColor)));
        setBackground(stateListDrawable);
        typedArrayObtainStyledAttributes2.recycle();
        JG5.A00(this, this.A00.textStyle);
        EnumC39953Ixa enumC39953Ixa3 = this.A00;
        setTextColor(AbstractC36438HSt.A0O(new int[][]{AbstractC36435HSq.A1a(R.attr.state_enabled), AbstractC36435HSq.A1a(-16842910)}, C95914eP.A04().A01(enumC39953Ixa3.enabledTextColor), C95914eP.A04().A01(enumC39953Ixa3.disabledTextColor)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FBPayButton(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FBPayButton(Context context, AttributeSet attributeSet, int i, EnumC39953Ixa enumC39953Ixa) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        AbstractC22360AkL.A1N(context, enumC39953Ixa);
        this.A00 = enumC39953Ixa;
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        JG4.A00(this, C0RG.A01, null);
        JG6.A00(this, C95914eP.A04().A02(this.A00.widgetStyleType));
        A00(this.A00);
        setFocusable(true);
    }

    public /* synthetic */ FBPayButton(Context context, AttributeSet attributeSet, int i, EnumC39953Ixa enumC39953Ixa, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i, (i2 & 8) != 0 ? EnumC39953Ixa.A02 : enumC39953Ixa);
    }
}
