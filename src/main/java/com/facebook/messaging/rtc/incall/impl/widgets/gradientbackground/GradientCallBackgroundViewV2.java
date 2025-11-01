package com.facebook.messaging.rtc.incall.impl.widgets.gradientbackground;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C8r3;
import p000X.C90W;
import p000X.C91S;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public final class GradientCallBackgroundViewV2 extends View implements InterfaceC21975AdY {
    public final C0K4 A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientCallBackgroundViewV2(Context context) {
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
        int iA06 = C0DX.A06(-1552245624);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A00);
        C0DX.A0C(-22593524, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(439412569);
        C8r3.A0R(this.A00);
        super.onDetachedFromWindow();
        C0DX.A0C(1591981138, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientCallBackgroundViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = AnonymousClass016.A00(C0RG.A0C, new C90W(35, context, this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientCallBackgroundViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ GradientCallBackgroundViewV2(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
