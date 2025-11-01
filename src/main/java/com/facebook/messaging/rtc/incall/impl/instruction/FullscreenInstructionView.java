package com.facebook.messaging.rtc.incall.impl.instruction;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C186548qD;
import p000X.C189828wt;
import p000X.C21219ADa;
import p000X.C24750yX;
import p000X.C8r3;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public final class FullscreenInstructionView extends FbTextView implements InterfaceC21975AdY {
    public final AnimatorListenerAdapter A00;
    public final C0K4 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenInstructionView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A01 = C186548qD.A00(C0RG.A0C, this, 20);
        this.A00 = new C189828wt(this, 4);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C21219ADa c21219ADa = (C21219ADa) interfaceC21880Abz;
        C24750yX.A0G(c21219ADa, 0);
        if (!c21219ADa.A01) {
            if (getVisibility() != 8) {
                clearAnimation();
                AbstractC165627oS.A0I(this).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(this.A00);
                return;
            }
            return;
        }
        String str = c21219ADa.A00;
        C24750yX.A0C(str);
        setText(str);
        if (getVisibility() != 0) {
            setAlpha(0.0f);
            setVisibility(0);
            animate().alpha(1.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(null);
            announceForAccessibility(str);
        }
    }

    @Override // com.facebook.resources.p103ui.FbTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-103338568);
        super.onAttachedToWindow();
        ((C8r3) this.A01.getValue()).A0Z(this);
        C0DX.A0C(575503362, iA06);
    }

    @Override // com.facebook.resources.p103ui.FbTextView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(868246976);
        ((C8r3) this.A01.getValue()).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-556357302, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenInstructionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A01 = C186548qD.A00(C0RG.A0C, this, 20);
        this.A00 = new C189828wt(this, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenInstructionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A01 = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 20));
        this.A00 = new C189828wt(this, 4);
    }
}
