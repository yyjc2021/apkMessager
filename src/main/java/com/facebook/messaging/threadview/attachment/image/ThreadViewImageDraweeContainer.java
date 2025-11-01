package com.facebook.messaging.threadview.attachment.image;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes7.dex */
public final class ThreadViewImageDraweeContainer extends CustomFrameLayout {
    public ImageView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadViewImageDraweeContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e04f5);
        this.A00 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b16cd);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewImageDraweeContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ThreadViewImageDraweeContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThreadViewImageDraweeContainer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
