package com.facebook.wearable.mediastream.layouts;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165617oR;
import p000X.AbstractC36434HSp;
import p000X.AbstractC43441vY;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.ECI;

/* loaded from: classes10.dex */
public final class SupToggle extends RelativeLayout {
    public int A00;
    public int A01;
    public int A02;
    public ImageView A03;
    public ImageView A04;
    public boolean A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final View A09;
    public final View A0A;
    public final View A0B;
    public final View A0C;
    public final RelativeLayout A0D;
    public final TextView A0E;
    public final StatusIndicator A0F;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SupToggle(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupToggle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0774, this);
        C24750yX.A0C(viewInflate);
        this.A0C = viewInflate;
        this.A0D = (RelativeLayout) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b15ee);
        View viewRequireViewById = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b15ed);
        C24750yX.A0C(viewRequireViewById);
        this.A0A = viewRequireViewById;
        View viewRequireViewById2 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b15e9);
        C24750yX.A0C(viewRequireViewById2);
        ImageView imageView = (ImageView) viewRequireViewById2;
        imageView.setImageResource(C01892.glasses_icon);
        this.A04 = imageView;
        this.A03 = (ImageView) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b15e8);
        StatusIndicator statusIndicator = (StatusIndicator) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b15ea);
        this.A0F = statusIndicator;
        View viewRequireViewById3 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0967);
        C24750yX.A0C(viewRequireViewById3);
        this.A09 = viewRequireViewById3;
        this.A05 = true;
        this.A06 = context.getColor(C01872._name_removed__res_0x7f1800f3);
        this.A01 = context.getColor(C01872._name_removed__res_0x7f1800f3);
        this.A00 = viewInflate.getContext().getColor(C01872._name_removed__res_0x7f1802f5);
        View viewRequireViewById4 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b09e5);
        C24750yX.A0C(viewRequireViewById4);
        this.A0B = viewRequireViewById4;
        this.A0E = ECI.A0C(viewRequireViewById4, R.id._name_removed__res_0x7f0b09e7);
        Resources resources = getResources();
        this.A02 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
        this.A07 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000f);
        this.A08 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.disableTransitionType(1);
        layoutTransition.setInterpolator(1, new AccelerateDecelerateInterpolator());
        layoutTransition.setDuration(150L);
        layoutTransition.setAnimateParentHierarchy(false);
        setLayoutTransition(layoutTransition);
        Drawable background = viewRequireViewById.getBackground();
        String strA00 = AbstractC36434HSp.A00(1);
        C24750yX.A0K(background, strA00);
        this.A02 = background.getIntrinsicHeight();
        statusIndicator.A08 = viewInflate;
        statusIndicator.A0B = (ImageView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b1548);
        statusIndicator.A0A = (ImageView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b1547);
        ImageView imageView2 = (ImageView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b1546);
        statusIndicator.A09 = imageView2;
        if (imageView2 == null) {
            C24750yX.A0O("statusIndicatorCollapsedOutline");
            throw C0RU.createAndThrow();
        }
        Drawable drawable = imageView2.getDrawable();
        C24750yX.A0K(drawable, strA00);
        statusIndicator.A07 = (GradientDrawable) drawable;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2K);
        try {
            this.A05 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.A01 = typedArrayObtainStyledAttributes.getColor(2, this.A01);
            this.A00 = typedArrayObtainStyledAttributes.getColor(1, this.A00);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SupToggle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SupToggle(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
