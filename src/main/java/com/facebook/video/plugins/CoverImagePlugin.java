package com.facebook.video.plugins;

import android.content.Context;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC07540Bh;
import p000X.C138306do;
import p000X.C186198pb;
import p000X.C24750yX;
import p000X.C6J9;
import p000X.HWW;
import p000X.InterfaceC44586Kz6;

/* loaded from: classes4.dex */
public class CoverImagePlugin extends HWW {
    public boolean A00;
    public final C186198pb A01;
    public final C138306do A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.6do] */
    public CoverImagePlugin(Context context, CallerContext callerContext, InterfaceC44586Kz6 interfaceC44586Kz6, int i) {
        super(context, callerContext, interfaceC44586Kz6);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(callerContext, 2);
        this.A02 = new Object() { // from class: X.6do
        };
        this.A01 = new C186198pb(this, 31);
        A0D(i);
        ((HWW) this).A00 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05dc);
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "CoverImagePlugin";
    }

    @Override // p000X.HWW, p000X.AbstractC36482HUz
    public void A0N() {
        A0h(this.A01);
        super.A0N();
    }

    @Override // p000X.HWW, p000X.AbstractC36482HUz
    public void A0O() {
        A0h(this.A01);
        super.A0O();
    }

    @Override // p000X.HWW, p000X.AbstractC36482HUz
    public void A0W(C6J9 c6j9) {
        super.A0W(c6j9);
    }

    @Override // p000X.HWW, p000X.AbstractC36482HUz
    public void A0X(C6J9 c6j9) {
        super.A0X(c6j9);
        A0g(this.A01);
    }

    @Override // p000X.HWW, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        super.A0d(c6j9, z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoverImagePlugin(Context context, CallerContext callerContext, InterfaceC44586Kz6 interfaceC44586Kz6) {
        this(context, callerContext, interfaceC44586Kz6, C01932._name_removed__res_0x7f1e0165);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(callerContext, 2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoverImagePlugin(Context context, CallerContext callerContext) {
        this(context, callerContext, null);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(callerContext, 2);
    }
}
