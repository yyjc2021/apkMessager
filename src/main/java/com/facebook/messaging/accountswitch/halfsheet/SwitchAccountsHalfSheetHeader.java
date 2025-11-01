package com.facebook.messaging.accountswitch.halfsheet;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC50172Iv;
import p000X.AbstractC53852aZ;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes7.dex */
public final class SwitchAccountsHalfSheetHeader extends FbFrameLayout {
    public View A00;
    public MigColorScheme A01;
    public MigColorScheme A02;
    public FbFrameLayout A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchAccountsHalfSheetHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = AbstractC93754aD.A0Y(context);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e0784, this);
        MigColorScheme migColorScheme = this.A02;
        if (migColorScheme == null) {
            C24750yX.A0O("userSelectedScheme");
            throw C0RU.createAndThrow();
        }
        this.A01 = migColorScheme;
        this.A03 = (FbFrameLayout) findViewById(R.id._name_removed__res_0x7f0b09b9);
        this.A00 = findViewById(R.id._name_removed__res_0x7f0b09b8);
        A00(context, this);
    }

    public static final void A00(Context context, SwitchAccountsHalfSheetHeader switchAccountsHalfSheetHeader) {
        Resources resourcesA0F = C18N.A0F(context);
        MigColorScheme migColorScheme = switchAccountsHalfSheetHeader.A01;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float dimensionPixelSize = resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
        ShapeDrawable shapeDrawableA06 = AbstractC50172Iv.A06(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f, 0.0f, 0.0f}, AbstractC53852aZ.A00(migColorScheme, migColorScheme.AlR()));
        FbFrameLayout fbFrameLayout = switchAccountsHalfSheetHeader.A03;
        if (fbFrameLayout == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbFrameLayout.setBackground(shapeDrawableA06);
        Resources resourcesA0F2 = C18N.A0F(context);
        MigColorScheme migColorScheme2 = switchAccountsHalfSheetHeader.A01;
        if (migColorScheme2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ShapeDrawable shapeDrawableA05 = AbstractC50172Iv.A05(resourcesA0F2.getDimensionPixelSize(C01882._name_removed__res_0x7f190008), migColorScheme2.Aw9());
        View view = switchAccountsHalfSheetHeader.A00;
        if (view == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        view.setBackground(shapeDrawableA05);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchAccountsHalfSheetHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SwitchAccountsHalfSheetHeader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchAccountsHalfSheetHeader(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
