package com.facebook.messaging.rtc.incall.impl.expression.effectbar;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC175878It;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C176158Ke;
import p000X.C186688qS;
import p000X.C189868wy;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C8r3;
import p000X.C9NF;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public final class EffectBarView extends LithoView implements InterfaceC21975AdY {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C0K4 A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectBarView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C189868wy c189868wy = (C189868wy) interfaceC21880Abz;
        C24750yX.A0G(c189868wy, 0);
        if (!c189868wy.A02) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        FbUserSession fbUserSession = this.A00;
        C176158Ke c176158Ke = (C176158Ke) this.A02.getValue();
        boolean z = c189868wy.A01;
        A10(new C9NF(fbUserSession, c176158Ke, AbstractC165627oS.A0o(this.A01), c189868wy.A00, z));
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1339067827);
        super.onAttachedToWindow();
        ((C8r3) this.A02.getValue()).A0Z(this);
        C0DX.A0C(-368682910, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2027251023);
        C8r3.A0R(this.A02);
        super.onDetachedFromWindow();
        C0DX.A0C(1533634104, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A00 = AbstractC175878It.A01(this, "EffectBarView");
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C186688qS(38, context, this));
        this.A01 = C273318u.A01(context, 66204);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ EffectBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
