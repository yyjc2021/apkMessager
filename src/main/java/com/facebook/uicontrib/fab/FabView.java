package com.facebook.uicontrib.fab;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$color.C01872;
import com.facebook.resources.p103ui.FbView;
import com.google.common.base.Preconditions;
import p000X.AbstractC125445vO;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36441HSw;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C37099HiW;
import p000X.C45801zo;
import p000X.C45811zp;
import p000X.EnumC40021Iyl;

/* loaded from: classes8.dex */
public class FabView extends FbView {
    public static final EnumC40021Iyl A04 = EnumC40021Iyl.BIG;
    public int A00;
    public C37099HiW A01;
    public Integer A02;
    public Integer A03;

    public FabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A01(attributeSet);
    }

    private void A00() {
        C37099HiW c37099HiW;
        int iIntValue;
        if (isPressed()) {
            Integer num = this.A03;
            C37099HiW c37099HiW2 = this.A01;
            Preconditions.checkNotNull(c37099HiW2);
            if (num != null) {
                c37099HiW2.A08.setColor(this.A03.intValue());
                return;
            } else {
                c37099HiW2.A08.setColor(this.A00);
                c37099HiW = this.A01;
                Preconditions.checkNotNull(c37099HiW);
                iIntValue = this.A02.intValue();
            }
        } else {
            C37099HiW c37099HiW3 = this.A01;
            Preconditions.checkNotNull(c37099HiW3);
            c37099HiW3.A08.setColor(this.A00);
            c37099HiW = this.A01;
            Preconditions.checkNotNull(c37099HiW);
            iIntValue = 255;
        }
        c37099HiW.setAlpha(iIntValue);
    }

    private void A01(AttributeSet attributeSet) {
        EnumC40021Iyl enumC40021Iyl;
        Integer numValueOf;
        this.A01 = (C37099HiW) AbstractC272018e.A05(114853);
        setClickable(true);
        Context context = getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0o, 0, 0);
        try {
            C37099HiW c37099HiW = this.A01;
            Preconditions.checkNotNull(c37099HiW);
            c37099HiW.A05 = typedArrayObtainStyledAttributes.getBoolean(6, true);
            C37099HiW.A01(c37099HiW);
            C37099HiW c37099HiW2 = this.A01;
            Preconditions.checkNotNull(c37099HiW2);
            int i = typedArrayObtainStyledAttributes.getInt(0, -1);
            EnumC40021Iyl[] enumC40021IylArrValues = EnumC40021Iyl.values();
            int length = enumC40021IylArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC40021Iyl = A04;
                    break;
                }
                enumC40021Iyl = enumC40021IylArrValues[i2];
                if (i == enumC40021Iyl.attrEnumValue) {
                    break;
                } else {
                    i2++;
                }
            }
            c37099HiW2.A02(enumC40021Iyl);
            ColorStateList colorStateListA00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 1);
            this.A00 = colorStateListA00 != null ? colorStateListA00.getDefaultColor() : context.getColor(C01872._name_removed__res_0x7f1801ae);
            A00();
            ColorStateList colorStateListA002 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 5);
            if (colorStateListA00 != null) {
                Preconditions.checkNotNull(colorStateListA002);
                numValueOf = Integer.valueOf(colorStateListA002.getDefaultColor());
            } else {
                numValueOf = null;
            }
            this.A03 = numValueOf;
            this.A02 = AbstractC36440HSv.A0c(typedArrayObtainStyledAttributes, 4, 200);
            ColorStateList colorStateListA003 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 3);
            if (colorStateListA003 != null) {
                C37099HiW c37099HiW3 = this.A01;
                Preconditions.checkNotNull(c37099HiW3);
                c37099HiW3.A04 = Integer.valueOf(colorStateListA003.getDefaultColor());
                Drawable drawable = c37099HiW3.A02;
                if (drawable != null) {
                    Drawable drawableMutate = drawable.mutate();
                    int iIntValue = c37099HiW3.A04.intValue();
                    C45811zp c45811zp = C45801zo.A03;
                    drawableMutate.setColorFilter(C45811zp.A00(iIntValue));
                }
            }
            C37099HiW c37099HiW4 = this.A01;
            Preconditions.checkNotNull(c37099HiW4);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            if (c37099HiW4.A01 != resourceId) {
                if (resourceId == 0) {
                    c37099HiW4.A02 = null;
                } else {
                    Drawable drawable2 = c37099HiW4.A07.getDrawable(resourceId);
                    c37099HiW4.A02 = drawable2;
                    if (drawable2 == null) {
                        throw AnonymousClass001.A0R("mGlyphDrawable is null!");
                    }
                    Drawable drawableMutate2 = drawable2.mutate();
                    Integer num = c37099HiW4.A04;
                    int iIntValue2 = num != null ? num.intValue() : -1;
                    C45811zp c45811zp2 = C45801zo.A03;
                    drawableMutate2.setColorFilter(C45811zp.A00(iIntValue2));
                    Drawable drawable3 = c37099HiW4.A02;
                    if (drawable3 != null) {
                        AbstractC36441HSw.A0O(drawable3, c37099HiW4, drawable3.getIntrinsicHeight());
                    }
                }
                c37099HiW4.A01 = resourceId;
            }
            typedArrayObtainStyledAttributes.recycle();
            C37099HiW c37099HiW5 = this.A01;
            Preconditions.checkNotNull(c37099HiW5);
            c37099HiW5.setCallback(this);
            AbstractC36435HSq.A1S(this);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        A00();
        invalidate();
    }

    public EnumC40021Iyl getSize() {
        C37099HiW c37099HiW = this.A01;
        Preconditions.checkNotNull(c37099HiW);
        return c37099HiW.A03;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C37099HiW c37099HiW = this.A01;
        Preconditions.checkNotNull(c37099HiW);
        c37099HiW.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C37099HiW c37099HiW = this.A01;
        Preconditions.checkNotNull(c37099HiW);
        int iA00 = c37099HiW.A03.A00(getResources());
        setMeasuredDimension(View.resolveSize(iA00, i), View.resolveSize(iA00, i2));
        C37099HiW c37099HiW2 = this.A01;
        Preconditions.checkNotNull(c37099HiW2);
        c37099HiW2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setSize(EnumC40021Iyl enumC40021Iyl) throws Resources.NotFoundException {
        C37099HiW c37099HiW = this.A01;
        Preconditions.checkNotNull(c37099HiW);
        c37099HiW.A02(enumC40021Iyl);
        requestLayout();
    }

    public FabView(Context context) {
        super(context);
        A01(null);
    }

    public FabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A01(attributeSet);
    }
}
