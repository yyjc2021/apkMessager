package com.facebook.payments.p2m.attachreceipt.p089ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93764aE;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C29977E3s;
import p000X.C38567IQi;
import p000X.ECK;
import p000X.EnumC39762IuV;
import p000X.EnumC39829Iva;
import p000X.SY2;

/* loaded from: classes8.dex */
public final class AttachReceiptCopyButtonView extends CustomFrameLayout {
    public View.OnClickListener A00;
    public LinearLayout A01;
    public LithoView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachReceiptCopyButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e0160);
        this.A01 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b05c9);
        this.A02 = (LithoView) requireViewById(R.id._name_removed__res_0x7f0b05c8);
        A0U(context, AbstractC93764aE.A08(context), false);
    }

    public final void A0U(Context context, FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        LithoView lithoView = this.A02;
        AbstractC165627oS.A1J(ComponentTree.A01(new C38567IQi(z ? SY2.A5C : SY2.A6T, null, EnumC39762IuV.A03, EnumC39829Iva.A06, C0RG.A00, C18N.A0t(context, z ? 2132020956 : 2132021057), new C29977E3s(this, 29), true), lithoView.A0A), lithoView, false);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A00 = onClickListener;
        super.setOnClickListener(onClickListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachReceiptCopyButtonView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ AttachReceiptCopyButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttachReceiptCopyButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
