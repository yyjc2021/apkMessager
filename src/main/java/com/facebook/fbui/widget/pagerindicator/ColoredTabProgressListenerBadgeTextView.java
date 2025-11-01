package com.facebook.fbui.widget.pagerindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.facebook.fbui.widget.text.BadgeTextView;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.C24750yX;
import p000X.ECK;
import p000X.InterfaceC44230KtC;

@Deprecated(message = "UI Infra no longer maintains View based UI elements")
/* loaded from: classes8.dex */
public class ColoredTabProgressListenerBadgeTextView extends BadgeTextView implements InterfaceC44230KtC {
    public int A00;
    public int A01;
    public float A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColoredTabProgressListenerBadgeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0K, i, 0);
        this.A01 = typedArrayA0I.getColor(1, -5066062);
        this.A00 = typedArrayA0I.getColor(0, -10972929);
        typedArrayA0I.recycle();
    }

    @Override // p000X.InterfaceC44230KtC
    public void CZ8(float f) {
        float f2 = (f * 20.0f) / 20.0f;
        if (this.A02 != f2) {
            int i = this.A01;
            int i2 = this.A00;
            setTextColor(((Color.alpha(i) + ((int) ((Color.alpha(i2) - r1) * f2))) << 24) | ((Color.red(i) + ((int) ((Color.red(i2) - r7) * f2))) << 16) | ((Color.green(i) + ((int) ((Color.green(i2) - r6) * f2))) << 8) | (Color.blue(i) + ((int) ((Color.blue(i2) - r5) * f2))));
            this.A02 = f2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColoredTabProgressListenerBadgeTextView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ColoredTabProgressListenerBadgeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColoredTabProgressListenerBadgeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
