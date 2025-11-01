package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* renamed from: X.JWf */
/* loaded from: classes8.dex */
public final class C40877JWf {
    public ColorStateList A00;
    public CompoundButton A01;
    public boolean A02;
    public boolean A03;

    public static void A00(C40877JWf c40877JWf) {
        CompoundButton compoundButton = c40877JWf.A01;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable == null || !c40877JWf.A02) {
            return;
        }
        Drawable drawableMutate = buttonDrawable.mutate();
        if (c40877JWf.A02) {
            drawableMutate.setTintList(c40877JWf.A00);
        }
        AbstractC36438HSt.A16(drawableMutate, compoundButton);
        compoundButton.setButtonDrawable(drawableMutate);
    }

    public void A01(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = this.A01;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC1072351x.A0C;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        C0AH.A07(context, typedArray, attributeSet, compoundButton, iArr, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC36437HSs.A0U(context, resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC36437HSs.A0U(context, resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(c1072451yA0b.A00(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(AnonymousClass521.A00(null, typedArray.getInt(3, -1)));
            }
        } finally {
            typedArray.recycle();
        }
    }
}
