package com.facebook.messaging.rtc.incall.impl.effect.overlay;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.scaledtextureview.ScaledTextureView;
import p000X.AbstractC175878It;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C8QT;
import p000X.InterfaceC22250AiV;

/* loaded from: classes5.dex */
public final class EffectOverlayView extends FbFrameLayout {
    public C8QT A00;
    public ScaledTextureView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectOverlayView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        this.A00 = (C8QT) AbstractC29061Hl.A06(AbstractC175878It.A01(this, "EffectOverlayView"), 66451);
        LayoutInflater.from(getContext()).inflate(C01932._name_removed__res_0x7f1e01bf, this);
        this.A01 = (ScaledTextureView) findViewById(R.id._name_removed__res_0x7f0b13a0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-658441985);
        super.onAttachedToWindow();
        C8QT c8qt = this.A00;
        if (c8qt == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(-540871261, iA06);
            throw illegalStateExceptionA0O;
        }
        InterfaceC22250AiV interfaceC22250AiV = c8qt.A01;
        if (interfaceC22250AiV != null) {
            interfaceC22250AiV.Cye(this.A01);
        }
        C0DX.A0C(1830116926, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1071929348);
        super.onDetachedFromWindow();
        C8QT c8qt = this.A00;
        if (c8qt == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(-1030496035, iA06);
            throw illegalStateExceptionA0O;
        }
        InterfaceC22250AiV interfaceC22250AiV = c8qt.A01;
        if (interfaceC22250AiV != null) {
            interfaceC22250AiV.Cye(null);
        }
        C0DX.A0C(-1625127180, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
