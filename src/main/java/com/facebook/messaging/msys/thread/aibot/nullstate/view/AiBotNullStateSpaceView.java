package com.facebook.messaging.msys.thread.aibot.nullstate.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C28168DOs;
import p000X.C6HL;
import p000X.D33;

/* loaded from: classes6.dex */
public final class AiBotNullStateSpaceView extends FrameLayout {
    public int A00;
    public final D33 A01;
    public final C28168DOs A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiBotNullStateSpaceView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-521743833);
        super.onAttachedToWindow();
        C6HL.A02(this.A02);
        C0DX.A0C(1981418460, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(386447223);
        super.onDetachedFromWindow();
        C6HL.A03(this.A02);
        C0DX.A0C(1112866603, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.A00);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiBotNullStateSpaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotNullStateSpaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Resources resources = getResources();
        C24750yX.A0C(resources);
        this.A01 = new D33(resources);
        this.A02 = new C28168DOs(this);
    }

    public /* synthetic */ AiBotNullStateSpaceView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
