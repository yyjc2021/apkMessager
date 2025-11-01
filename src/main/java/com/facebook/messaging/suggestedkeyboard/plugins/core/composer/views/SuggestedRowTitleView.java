package com.facebook.messaging.suggestedkeyboard.plugins.core.composer.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class SuggestedRowTitleView extends FbTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedRowTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        setTextSize(16.0f);
        Resources resources = getResources();
        setPadding((int) resources.getDimension(C01882._name_removed__res_0x7f19000e), (int) resources.getDimension(C01882._name_removed__res_0x7f19000d), (int) resources.getDimension(C01882._name_removed__res_0x7f19000e), (int) resources.getDimension(C01882._name_removed__res_0x7f19000d));
    }

    public /* synthetic */ SuggestedRowTitleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SuggestedRowTitleView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SuggestedRowTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
