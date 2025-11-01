package com.facebook.messaging.caa.common.p032ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01892;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36990Hge;
import p000X.C24750yX;
import p000X.EnumC41571rt;

/* loaded from: classes8.dex */
public final class MaaMessengerBrandingBackgroundDrawable extends AbstractC36990Hge {
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaaMessengerBrandingBackgroundDrawable(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.context = context;
    }

    @Override // p000X.AbstractC36990Hge
    public Drawable getBrandingDrawable() {
        return AbstractC22352AkD.A06(AbstractC22353AkE.A03(this.context, EnumC41571rt.A01));
    }

    @Override // p000X.AbstractC36990Hge
    public Drawable getIconDrawable() {
        return this.context.getDrawable(C01892.messenger_logo_white);
    }
}
