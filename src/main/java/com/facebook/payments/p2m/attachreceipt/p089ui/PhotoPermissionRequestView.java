package com.facebook.payments.p2m.attachreceipt.p089ui;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class PhotoPermissionRequestView extends CustomFrameLayout {
    public final LithoView A00;
    public final LithoView A01;
    public final BetterTextView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPermissionRequestView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e0640);
        this.A01 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1105);
        BetterTextView betterTextViewA0P = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b110b);
        this.A02 = betterTextViewA0P;
        if (betterTextViewA0P != null) {
            AbstractC22355AkG.A16(betterTextViewA0P, AbstractC93754aD.A0Y(context));
        }
        this.A00 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1107);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPermissionRequestView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ PhotoPermissionRequestView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPermissionRequestView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
