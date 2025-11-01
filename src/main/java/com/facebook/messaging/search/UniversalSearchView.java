package com.facebook.messaging.search;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class UniversalSearchView extends CustomLinearLayout {
    public LithoView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0E(C01932._name_removed__res_0x7f1e041a);
        this.A00 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c9d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            lithoView.clearFocus();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniversalSearchView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ UniversalSearchView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniversalSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
