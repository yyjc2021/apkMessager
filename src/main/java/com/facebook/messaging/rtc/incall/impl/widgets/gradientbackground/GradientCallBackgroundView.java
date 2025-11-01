package com.facebook.messaging.rtc.incall.impl.widgets.gradientbackground;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C187098rB;
import p000X.C24750yX;
import p000X.C8r3;
import p000X.C91S;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public class GradientCallBackgroundView extends View implements InterfaceC21975AdY {
    public final C0K4 A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientCallBackgroundView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C91S c91s = (C91S) interfaceC21880Abz;
        C24750yX.A0G(c91s, 0);
        setBackground(AbstractC165637oT.A0D(this, c91s.A00));
    }

    @Override // android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1077310792);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A00);
        C0DX.A0C(594739493, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1476615290);
        C8r3.A0R(this.A00);
        super.onDetachedFromWindow();
        C0DX.A0C(-692682192, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientCallBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = C187098rB.A01(this, 2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientCallBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ GradientCallBackgroundView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
