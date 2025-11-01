package com.facebook.messaging.montage.viewer.seensheet;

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

/* loaded from: classes7.dex */
public final class MontageViewerSeenFacePileView extends CustomLinearLayout {
    public final LithoView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerSeenFacePileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0E(C01932._name_removed__res_0x7f1e04e9);
        this.A00 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1414);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSeenFacePileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerSeenFacePileView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSeenFacePileView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
