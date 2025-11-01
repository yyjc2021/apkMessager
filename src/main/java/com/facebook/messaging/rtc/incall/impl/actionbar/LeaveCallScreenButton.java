package com.facebook.messaging.rtc.incall.impl.actionbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC49292Ff;
import p000X.AbstractC49542Gf;
import p000X.AbstractC50172Iv;
import p000X.AnonymousClass016;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C186648qN;
import p000X.C190018xF;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C45761zk;
import p000X.C8r3;
import p000X.C8r4;
import p000X.EnumC34131dQ;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22314Ajb;

/* loaded from: classes5.dex */
public final class LeaveCallScreenButton extends GlyphButton implements InterfaceC22314Ajb {
    public final C273418w A00;
    public final C273418w A01;
    public final C0K4 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveCallScreenButton(Context context) {
        super(context, null);
        C24750yX.A0G(context, 1);
        this.A02 = AnonymousClass016.A01(new C186648qN(this, 46));
        this.A01 = AbstractC165607oQ.A0M();
        this.A00 = C273318u.A01(getContext(), 66204);
        A02(-1);
        setOnClickListener(C8r4.A00(this, 26));
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        int i;
        C45761zk c45761zkA0D;
        EnumC34131dQ enumC34131dQ;
        C190018xF c190018xF = (C190018xF) interfaceC21880Abz;
        C24750yX.A0G(c190018xF, 0);
        int i2 = c190018xF.A00;
        if (i2 == 0) {
            setVisibility(8);
            return;
        }
        if (i2 != 1) {
            i = 2132031990;
            if (i2 == 2) {
                i = 2132032166;
                c45761zkA0D = AbstractC165617oR.A0D(this.A01);
                enumC34131dQ = EnumC34131dQ.A1r;
            }
            C0M4 c0m4 = this.A00.A00;
            Drawable drawableA0A = c45761zkA0D.A0A(enumC34131dQ, ((MigColorScheme) c0m4.get()).BOc());
            setVisibility(0);
            AbstractC165607oQ.A1E(getContext(), this, i);
            setImageDrawable(drawableA0A);
            setBackground(AbstractC50172Iv.A03(C0DE.A02(r1, R.attr._name_removed__res_0x7f0407ee, 0) / 2.0f, 0, ((MigColorScheme) c0m4.get()).B7N()));
            AbstractC49542Gf.A03(this);
        }
        i = 2132032446;
        boolean zA00 = AbstractC49292Ff.A00(getContext());
        c45761zkA0D = AbstractC165617oR.A0D(this.A01);
        enumC34131dQ = zA00 ? EnumC34131dQ.A0i : EnumC34131dQ.A0h;
        C0M4 c0m42 = this.A00.A00;
        Drawable drawableA0A2 = c45761zkA0D.A0A(enumC34131dQ, ((MigColorScheme) c0m42.get()).BOc());
        setVisibility(0);
        AbstractC165607oQ.A1E(getContext(), this, i);
        setImageDrawable(drawableA0A2);
        setBackground(AbstractC50172Iv.A03(C0DE.A02(r1, R.attr._name_removed__res_0x7f0407ee, 0) / 2.0f, 0, ((MigColorScheme) c0m42.get()).B7N()));
        AbstractC49542Gf.A03(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(2066057537);
        super.onAttachedToWindow();
        ((C8r3) this.A02.getValue()).A0Z(this);
        C0DX.A0C(-417831827, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2083717908);
        C8r3.A0R(this.A02);
        super.onDetachedFromWindow();
        C0DX.A0C(1123322343, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveCallScreenButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = AnonymousClass016.A01(new C186648qN(this, 46));
        this.A01 = C273518x.A00(16710);
        this.A00 = C273318u.A01(getContext(), 66204);
        A02(-1);
        setOnClickListener(new C8r4(this, 26));
    }
}
