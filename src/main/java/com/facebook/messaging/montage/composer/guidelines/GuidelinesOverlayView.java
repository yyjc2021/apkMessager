package com.facebook.messaging.montage.composer.guidelines;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC061004r;
import p000X.AbstractC165647oU;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C03S;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36995Hgk;
import p000X.ECK;
import p000X.EnumC39927IxA;

/* loaded from: classes8.dex */
public final class GuidelinesOverlayView extends View {
    public List A00;
    public boolean A01;
    public final Set A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuidelinesOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = C17700kr.A00;
        EnumC39927IxA[] enumC39927IxAArrValues = EnumC39927IxA.values();
        C24750yX.A0G(enumC39927IxAArrValues, 0);
        LinkedHashSet linkedHashSet = new LinkedHashSet(C03S.A00(enumC39927IxAArrValues.length));
        AbstractC061004r.A0H(linkedHashSet, enumC39927IxAArrValues);
        this.A02 = linkedHashSet;
    }

    public final Float A00(EnumC39927IxA enumC39927IxA) {
        int height;
        float dimensionPixelSize;
        int iIntValue;
        int height2;
        switch (AbstractC22359AkK.A03(enumC39927IxA)) {
            case 0:
            case 2:
                Integer num = enumC39927IxA.marginRes;
                if (num == null) {
                    return null;
                }
                dimensionPixelSize = AbstractC36437HSs.A0S(this).getDimensionPixelSize(num.intValue());
                return Float.valueOf(dimensionPixelSize);
            case 1:
                Integer num2 = enumC39927IxA.marginRes;
                if (num2 == null) {
                    return null;
                }
                iIntValue = num2.intValue();
                height2 = getHeight();
                dimensionPixelSize = height2 - AbstractC36437HSs.A0S(this).getDimensionPixelSize(iIntValue);
                return Float.valueOf(dimensionPixelSize);
            case 3:
                Integer num3 = enumC39927IxA.marginRes;
                if (num3 == null) {
                    return null;
                }
                iIntValue = num3.intValue();
                height2 = getWidth();
                dimensionPixelSize = height2 - AbstractC36437HSs.A0S(this).getDimensionPixelSize(iIntValue);
                return Float.valueOf(dimensionPixelSize);
            case 4:
                height = getHeight();
                dimensionPixelSize = height / 2.0f;
                return Float.valueOf(dimensionPixelSize);
            case 5:
                height = getWidth();
                dimensionPixelSize = height / 2.0f;
                return Float.valueOf(dimensionPixelSize);
            default:
                throw C18N.A16();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        float dimensionPixelSize = AbstractC36437HSs.A0S(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
        for (C36995Hgk c36995Hgk : this.A00) {
            EnumC39927IxA enumC39927IxA = (EnumC39927IxA) c36995Hgk.A01;
            Float fA00 = A00(enumC39927IxA);
            if (fA00 != null) {
                float fFloatValue = fA00.floatValue();
                Paint paintA0U = AbstractC36435HSq.A0U();
                float f = c36995Hgk.A00;
                paintA0U.setColor(f == 1.0f ? -16711681 : -1);
                AbstractC36435HSq.A1P(255.0f, f, paintA0U);
                paintA0U.setStrokeWidth(dimensionPixelSize);
                Set set = this.A02;
                if (set.contains(enumC39927IxA) && f >= 1.0f) {
                    performHapticFeedback(1);
                    set.remove(enumC39927IxA);
                } else if (f < 1.0f) {
                    set.add(enumC39927IxA);
                }
                switch (enumC39927IxA.ordinal()) {
                    case 0:
                    case 1:
                    case 4:
                        canvas.drawLine(0.0f, fFloatValue, AbstractC36435HSq.A04(this), fFloatValue, paintA0U);
                        break;
                    case 2:
                    case 3:
                    case 5:
                        canvas.drawLine(fFloatValue, 0.0f, fFloatValue, AbstractC36435HSq.A05(this), paintA0U);
                        break;
                    default:
                        throw C18N.A16();
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidelinesOverlayView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ GuidelinesOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidelinesOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
